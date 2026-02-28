/**
 * 
 */
package com.devspace.taskmgmt.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devspace.taskmgmt.dto.TaskReqDto;
import com.devspace.taskmgmt.entity.Task;
import com.devspace.taskmgmt.service.TaskService;

/**
 * 
 */
@RestController
@RequestMapping(value = "/api/task")
@CrossOrigin(origins = "*")
public class TaskController {

	private final TaskService service;

	public TaskController(TaskService service) {
		super();
		this.service = service;
	}

	@GetMapping("")
	public ResponseEntity<List<Task>> getAllTasks() {
		return service.getAllTasks();
	}

	@PostMapping("")
	public void createTask(@RequestBody final TaskReqDto reqDto) {
		service.createTask(reqDto);
	}

	@GetMapping("/sorted-data")
	public Page<Task> getSortedTaskData() {
		return service.getSortedTaskData();
	}

}
