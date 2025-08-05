package com.akhilesh;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class SpringJenkinsApplication {
 public static Logger log= LoggerFactory.getLogger(SpringJenkinsApplication.class);
 @PostConstruct
 public void init() {
	 log.info("Application is start");
 }
	public static void main(String[] args) {
		log.info("Application is executed");
		SpringApplication.run(SpringJenkinsApplication.class, args);
	}

}
