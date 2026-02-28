/**
 *
 */
package com.devspace.taskmgmt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

/**
 * 
 */
@Service
public class KafkaService {

	@Autowired
	private KafkaTemplate<Integer, String> kafkaTemplate;

	public void pushlishData(String taskData) {
		kafkaTemplate.send("test-topic", 1, taskData);
	}
}
