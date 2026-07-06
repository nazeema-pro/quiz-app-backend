package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

  //  SpringApplication.run(DemoApplication.class, args)

 //   This is what actually starts the web server. When you run this,
    //   Spring Boot boots up, starts listening on port 8080, and waits for requests.

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
