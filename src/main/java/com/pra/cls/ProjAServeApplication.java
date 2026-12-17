package com.pra.cls;

import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



@SpringBootApplication
public class ProjAServeApplication implements CommandLineRunner{
	private static final org.slf4j.Logger logger = LoggerFactory.getLogger(ProjAServeApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(ProjAServeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		logger.info("Spring is up and running");
		
	}

}
