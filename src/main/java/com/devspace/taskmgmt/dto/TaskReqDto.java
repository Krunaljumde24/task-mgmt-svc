/**
 * 
 */
package com.devspace.taskmgmt.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskReqDto {

	private String title;
	private String description;
	private String priority;
	private String status;
	private Date dueDate;
	private Double estimatedHours;
	private String assignee;
	private String tags;

}
