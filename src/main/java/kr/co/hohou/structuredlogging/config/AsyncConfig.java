package kr.co.hohou.structuredlogging.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

@Configuration
@EnableAsync
public class AsyncConfig {

    private static final Logger log = LoggerFactory.getLogger(AsyncConfig.class);

    @Bean(name = "taskExecutor")
    public Executor taskExecutor() {
        log.atInfo()
            .setMessage("Configuring async task executor")
            .addKeyValue("component", "AsyncConfig")
            .log();

        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(2);
        executor.setMaxPoolSize(5);
        executor.setQueueCapacity(100);
        executor.setThreadNamePrefix("Async-");
        executor.setRejectedExecutionHandler((r, executor1) -> {
            log.atWarn()
                .setMessage("Async task rejected")
                .addKeyValue("component", "AsyncConfig")
                .addKeyValue("reason", "thread_pool_exhausted")
                .log();
        });
        executor.initialize();

        log.atInfo()
            .setMessage("Async task executor configured successfully")
            .addKeyValue("component", "AsyncConfig")
            .addKeyValue("corePoolSize", 2)
            .addKeyValue("maxPoolSize", 5)
            .addKeyValue("queueCapacity", 100)
            .log();

        return executor;
    }
}