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
    }

    public void demoWorkerThread()
    {
        while (!Thread.currentThread().isInterrupted()) {
            //Do something
        }

        Console.writeLine("\nWorker thread ends!");
    }
}

