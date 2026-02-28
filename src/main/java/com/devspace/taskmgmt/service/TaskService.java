/**
 * 
 */
package com.devspace.taskmgmt.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.devspace.taskmgmt.dto.TaskReqDto;
import com.devspace.taskmgmt.entity.Task;
import com.devspace.taskmgmt.repository.TaskRepository;

import lombok.AllArgsConstructor;

/**
 * 
 */
@Service
@AllArgsConstructor
public class TaskService {

	private final TaskRepository repo;
	private final KafkaService kafkaService;

	public void createTask(final TaskReqDto reqDto) {
		repo.save(from(reqDto));
		kafkaService.pushlishData(reqDto.toString());
	}

	private Task from(final TaskReqDto req) {
		return Task.builder().assignee(req.getAssignee()).description(req.getDescription()).dueDate(req.getDueDate())
				.estimatedHours(req.getEstimatedHours()).priority(req.getPriority()).status(req.getStatus())
				.tags(req.getTags()).title(req.getTitle()).build();
	}

	public ResponseEntity<List<Task>> getAllTasks() {
		List<Task> result = repo.findAll();
		return ResponseEntity.ok(result);
	}

	public Page<Task> getSortedTaskData() {
		Sort sortBy = Sort.by("assignee").descending();
		Pageable pageable = PageRequest.of(3, 4, sortBy);
		return repo.findAll(pageable);
	}
}
