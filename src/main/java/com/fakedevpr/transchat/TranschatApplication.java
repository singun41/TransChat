package com.fakedevpr.transchat;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableAsync
@EnableScheduling
@SpringBootApplication
public class TranschatApplication {

  public static void main(String[] args) {
    SpringApplication.run(TranschatApplication.class, args);
  }

}
