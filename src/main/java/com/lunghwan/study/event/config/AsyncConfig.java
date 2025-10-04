package com.lunghwan.study.event.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.ThreadPoolExecutor;

@Configuration
@EnableAsync
public class AsyncConfig {

    @Bean(name = "passwordHistoryExecutor")
    public ThreadPoolTaskExecutor passwordHistoryExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(4);             // 기본 스레드 개수
        executor.setMaxPoolSize(16);             // 최대 스레드 개수
        executor.setQueueCapacity(1000);         // 대기열 크기
        executor.setKeepAliveSeconds(60);
        executor.setThreadNamePrefix("password-history-");
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        executor.initialize();
        return executor;
    }
}
