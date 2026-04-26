package com.vipul.redis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;

@SpringBootApplication
public class RedisBasicsApplication {

	public static void main(String[] args) {
		SpringApplication.run(RedisBasicsApplication.class, args);
	}

    public record Expense (BigDecimal electricityBill, BigDecimal broadbandBill,BigDecimal grocery,BigDecimal dineout) {}
}
