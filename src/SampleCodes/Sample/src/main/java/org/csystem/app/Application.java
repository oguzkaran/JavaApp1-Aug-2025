package org.csystem.app;

import com.karandev.io.util.console.Console;
import lombok.extern.slf4j.Slf4j;
import org.csystem.util.string.StringUtil;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.*;
import java.util.random.RandomGenerator;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

import static com.karandev.io.util.console.CommandLineArgs.checkLengthEquals;

@Slf4j
class Application {
    private static class FutureInfo {
        final TextGenerator textGenerator;
        final Future<Optional<TextGenerator.FileInfo>> future;

        public FutureInfo(TextGenerator textGenerator, Future<Optional<TextGenerator.FileInfo>> future)
        {
            this.textGenerator = textGenerator;
            this.future = future;
        }
    }

    private static void createThreadCallback(ExecutorService threadPool, int i, String pathBase, long count, int min, int max, List<FutureInfo> threads)
    {
        var tg = new TextGenerator("%s-%d".formatted(pathBase, i + 1), new Random(), count, min, max);
        var future = threadPool.submit(tg);

        threads.add(new FutureInfo(tg, future));
    }

    private static void getFutureCallback(FutureInfo futureInfo, long duration)
    {
        try {
            var fileInfoOpt = futureInfo.future.get(duration, TimeUnit.MILLISECONDS);

            fileInfoOpt.ifPresentOrElse(fi -> Console.writeLine("Size of %s:%d", fi.path, fi.size),
                    () -> Console.writeLine("Exception occurred in current thread!"));
        }
        catch (TimeoutException ignore) {
            Console.writeLine("Text generation for %s not completed yet", futureInfo.textGenerator.getPath());
        }
        catch (InterruptedException | ExecutionException ignore) {

        }
    }

    public static void run(String[] args)
    {
        try {
            checkLengthEquals(args.length, 6, "Wrong number of arguments");
            var numberOfFiles = Integer.parseInt(args[1]);
            var count = Long.parseLong(args[2]);
            var min = Integer.parseInt(args[3]);
            var max = Integer.parseInt(args[4]);
            var duration = Long.parseLong(args[5]);
            var futures = new ArrayList<FutureInfo>();
            var executorService = Executors.newFixedThreadPool(numberOfFiles * 2);

            IntStream.range(0, numberOfFiles)
                    .forEach(i -> createThreadCallback(executorService, i, args[0], count, min, max, futures));

            futures.forEach(fi -> executorService.execute(() -> getFutureCallback(fi, duration)));
            executorService.shutdown();
        }
        catch (NumberFormatException ignore) {
            Console.Error.writeLine("Invalid values!...");
        }
        catch (UncheckedIOException e) {
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());
        }
        catch (Exception e) {
            Console.Error.writeLine("Error occurred :%s", e.getMessage());
        }
    }
}

class TextGenerator implements Callable<Optional<TextGenerator.FileInfo>> {
    private final Path m_path;
    private final RandomGenerator m_randomGenerator;
    private final long m_count;
    private final int m_min;
    private final int m_max;

    public static class FileInfo {
        public Path path;
        public long size;

        public FileInfo(Path path, long size)
        {
            this.path = path;
            this.size = size;
        }
    }

    private void generateCallback(BufferedWriter bw)
    {
        try {
            bw.write("%s\r\n".formatted(StringUtil.randomTextTR(m_randomGenerator, m_randomGenerator.nextInt(m_min, m_max + 1))));
        }
        catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public TextGenerator(String path, RandomGenerator randomGenerator, long count, int min, int max)
    {
        m_path = Path.of(path);
        m_randomGenerator = randomGenerator;
        m_count = count;
        m_min = min;
        m_max = max;
    }

    public Path getPath()
    {
        return m_path;
    }

    @Override
    public Optional<FileInfo> call()
    {
        Optional<TextGenerator.FileInfo> fileInfoOpt;

        try (var bw = Files.newBufferedWriter(m_path, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            LongStream.rangeClosed(0, m_count)
                    .forEach(i -> generateCallback(bw));

            fileInfoOpt = Optional.of(new FileInfo(m_path, Files.size(m_path)));
        }
        catch (IOException e) {
            fileInfoOpt = Optional.empty();
            Console.Error.writeLine("IO Error occurred :%s", e.getMessage());
        }

        return fileInfoOpt;
    }
}