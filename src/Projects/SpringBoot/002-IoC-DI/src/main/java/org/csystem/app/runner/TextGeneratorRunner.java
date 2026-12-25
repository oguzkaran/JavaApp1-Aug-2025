package org.csystem.app.runner;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ExecutorService;

@Component
public class TextGeneratorRunner implements ApplicationRunner {
    private final ExecutorService m_cachedThreadPool;
    private final LocalDateTime m_localDateTime;
    private final DateTimeFormatter m_dateTimeFormatter;

    @Value("${files.basename:txt}")
    private String m_baseName;

    @Value("${files.count:1}")
    private int m_fileCount;

    @Value("${texts.count:100}")
    private long m_textCount;

    @Value("${texts.min:1}")
    private int m_min;

    @Value("${texts.max:5}")
    private int m_max;

    public TextGeneratorRunner(ExecutorService cachedThreadPool, LocalDateTime localDateTime, DateTimeFormatter dateTimeFormatter)
    {
        m_cachedThreadPool = cachedThreadPool;
        m_localDateTime = localDateTime;
        m_dateTimeFormatter = dateTimeFormatter;
    }

    @Override
    public void run(ApplicationArguments args)
    {
        System.out.printf("Date-Time:%s%n", m_dateTimeFormatter.format(m_localDateTime));
        System.out.printf("Base Name: %s\n", m_baseName);
        System.out.printf("File Count: %d\n", m_fileCount);
        System.out.printf("Text Count: %d\n", m_textCount);
        System.out.printf("Min: %d\n", m_min);
        System.out.printf("Max: %d\n", m_max);
    }
}
