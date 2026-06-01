package com.example.demoStep3;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;
import java.sql.Connection;

@SpringBootApplication
public class DemoStep3Application {

	public static void main(String[] args) {
		SpringApplication.run(DemoStep3Application.class, args);
	}

	@Bean
	public ApplicationRunner runner(DataSource dataSource) {
		return args -> {

			// DB 연결
			Connection connection = dataSource.getConnection();

			// 연결 성공 확인
			System.out.println("DB 연결 성공!");

			// DB 정보 출력
			System.out.println(connection.getMetaData().getURL());
			System.out.println(connection.getMetaData().getUserName());

			// 연결 종료
			connection.close();
		};
	}
}