package org.csystem.app;

import com.karandev.io.util.console.Console;
import lombok.extern.slf4j.Slf4j;

@Slf4j
class Application {
    public static void run(String[] args)
    {
        var worker = new DemoWorker();
        var workerThread = new Thread(worker::demoWorkerThread);

        workerThread.start();
        new Thread(() -> worker.demoStopperThread(workerThread)).start();
    }
}

class DemoWorker {
    public void demoStopperThread(Thread workerThread)
    {
        Console.readLine();
        workerThread.interrupt();
        Console.readLine();
        workerThread.interrupt();
    }

    public void demoWorkerThread()
    {
        long sum = 0;

        try {
            while (!Thread.currentThread().isInterrupted()) {
                ++sum;
                Thread.sleep(5);
            }
        }
        catch (InterruptedException ignore) {
            Console.writeLine("\nWorker thread ends-1!sum:%d", sum);
        }

        while (!Thread.interrupted())
            ++sum;

        Console.writeLine("\nWorker thread ends-2!sum:%d", sum);
    }
}