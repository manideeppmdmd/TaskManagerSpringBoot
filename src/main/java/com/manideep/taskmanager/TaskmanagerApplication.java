package com.manideep.taskmanager;

import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvEntry;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class TaskmanagerApplication {

  public static void main(String[] args) {
    Dotenv dotEnv = Dotenv.configure().load();

    dotEnv
      .entries()
      .forEach((DotenvEntry entry) ->
        System.setProperty(entry.getKey(), entry.getValue())
      );

    SpringApplication.run(TaskmanagerApplication.class, args);
  }
}
