package com.sleep_project.SleepApplication;

import org.springframework.boot.SpringApplication;

public class TestSleepApplication {

	public static void main(String[] args) {
		SpringApplication.from(SleepApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
