package com.javaInnovation.cucumber.cucumberClient.cucumber.config;

// Your Main Class
import com.javaInnovation.cucumber.cucumberClient.CucumberClientApplication;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

@CucumberContextConfiguration
@SpringBootTest(
    classes = CucumberClientApplication.class,
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CucumberSpringConfiguration {}
