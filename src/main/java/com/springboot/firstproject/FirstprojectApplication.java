package com.springboot.firstproject;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication

public class FirstprojectApplication {

	public static void main(String[] args) {
		SpringApplication.run(FirstprojectApplication.class, args);
	}

	@Bean//IoC//באופן זה ה
	//bean//יודע לזמן את הפונקציה ולשמור אצלו את המופע שהוחזר בתור
	//כך שנוכל אחר כך להזריק את המופע לפי הצורך
	public ModelMapper getMapper()
	{
		return new ModelMapper();
	}


}
