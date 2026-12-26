package com.resilience4j.config;

import java.time.Duration;

import io.github.resilience4j.bulkhead.Bulkhead;
import io.github.resilience4j.bulkhead.BulkheadConfig;

public class BulkheadExample {

	public static void main(String[] args) {
		
		BulkheadConfig config = BulkheadConfig.custom().maxConcurrentCalls(10).maxWaitDuration(Duration.ZERO).build();
		Bulkhead bulkhead = Bulkhead.of("coreBanking",config);
		System.out.println(" Bulkhead created successfully ");
		System.out.println(" Available Permission : "+ bulkhead.getMetrics().getAvailableConcurrentCalls());

	}

}
