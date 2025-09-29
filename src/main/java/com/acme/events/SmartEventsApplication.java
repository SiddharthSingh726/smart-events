package com.acme.events;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class SmartEventsApplication {
  public static void main(String[] args) {
    SpringApplication.run(SmartEventsApplication.class, args);
  }
}
