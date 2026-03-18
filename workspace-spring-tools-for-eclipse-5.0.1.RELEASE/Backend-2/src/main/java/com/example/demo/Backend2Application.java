package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Backend2Application {
	@PostMapping("/contato")
	public String criarContato() {
		return "Sucess";
	}
	@DeleteMapping("/contato")
	public String delete() {
		return "Sucess";
	}
	@GetMapping("/contato")
	public String get() {
		return "Sucess";
	}
	@PutMapping("/contato")
	public String Put() {
		return "Sucess";
	}
	public static void main(String[] args) {
		SpringApplication.run(Backend2Application.class, args);
	}

}