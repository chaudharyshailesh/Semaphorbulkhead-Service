package com.resilience4j.config;

import java.time.Duration;

import io.github.resilience4j.bulkhead.BulkheadConfig;

public class SemaphoreBuilkheadConfig {
	
	BulkheadConfig  config1 = BulkheadConfig.custom().maxConcurrentCalls(10).maxWaitDuration(Duration.ZERO).build();
			
		

}
