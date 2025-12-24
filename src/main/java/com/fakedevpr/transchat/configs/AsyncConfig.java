package com.fakedevpr.transchat.configs;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.AsyncConfigurer;

@Configuration
public class AsyncConfig implements AsyncConfigurer {
  @Bean
  Executor virtualThreadExecutor() {
    return Executors.newVirtualThreadPerTaskExecutor();
  }

  @Override
  public Executor getAsyncExecutor() {
    // @Async 어노테이션이 사용할 기본 Executor를 가상 스레드로 설정
    return virtualThreadExecutor();
  }
}
