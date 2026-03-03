package com.javaInnovation.cucumber.cucumberClient.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GsonConfig {
  public static Gson GSON =
      new GsonBuilder()
          //                    .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
          //                    .registerTypeAdapter(LocalTime.class, new LocalTimeAdapter())
          //                    .registerTypeAdapter(Instant.class, new InstantAdapter())
          //                    .registerTypeAdapter(LocalDateTime.class, new
          // LocalDateTimeAdapter())
          .setPrettyPrinting()
          .create();

  @Bean
  public Gson gson() {
    return GSON;
  }
}
