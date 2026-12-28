package org.csystem.app.runner;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.csystem.util.string.StringUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ExecutorService;
import java.util.random.RandomGenerator;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

import static java.nio.file.StandardOpenOption.APPEND;
import static java.nio.file.StandardOpenOption.CREATE;

@Component
@Slf4j
@RequiredArgsConstructor
public class TextGeneratorRunner implements ApplicationRunner {
    private final ApplicationContext m_applicationContext;
    private final ExecutorService m_cachedThreadPool;
    private final LocalDateTime m_localDateTime;
    private final DateTimeFormatter m_dateTimeFormatter;

    @Value("${files.basepath:txt}")
    private String m_basePath;

    @Value("${files.count:1}")
    private int m_fileCount;

    @Value("${texts.count:100}")
    private long m_textCount;

    @Value("${texts.min:1}")
    private int m_min;

    @Value("${texts.max:5}")
    private int m_max;

    private void writeTextCallback(BufferedWriter bw, String text)
    {
        try {
            bw.write(text);
            bw.newLine();
        }
        catch (IOException e) {
            log.error("IO Error occurred while writing text:{}", e.getMessage());
        }
    }

    private Long textGeneratorExecutorCallback(int i) throws IOException
    {
        var path = Path.of("files/%s-%d".formatted(m_basePath, i));

        try (var bw = Files.newBufferedWriter(path, CREATE, APPEND)) {
            var random = m_applicationContext.getBean(RandomGenerator.class);

            LongStream.range(0, m_textCount)
                    .forEach(ign -> writeTextCallback(bw, StringUtil.randomTextTR(random, random.nextInt(m_min, m_max + 1))));
        }
        catch (IOException e) {
            log.error("IO Error occurred:{}", e.getMessage());
        }
        catch (Exception e) {
            log.error("Error occurred:{}", e.getMessage());
        }

        return Files.size(path);
    }

    @Override
    public void run(ApplicationArguments args) throws Exception
    {
        System.out.printf("Date-Time:%s%n", m_dateTimeFormatter.format(m_localDateTime));
        System.out.printf("Base Path: %s\n", m_basePath);
        System.out.printf("File Count: %d\n", m_fileCount);
        System.out.printf("Text Count: %d\n", m_textCount);
        System.out.printf("Min: %d\n", m_min);
        System.out.printf("Max: %d\n", m_max);
        Files.createDirectories(Path.of("files"));

        IntStream.range(0, m_fileCount)
                .forEach(i -> m_cachedThreadPool.submit(() -> textGeneratorExecutorCallback(i)));

        m_cachedThreadPool.shutdown();
    }

    //java -jar IoC-DI-1.0.0.jar --files.basepath=dat --files.count=20 --texts.count=2000000
}
