/**
 * 
 */
package com.devspace.taskmgmt.entity;

import java.util.Date;

import jakarta.persistence.Entity;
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
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Task extends BaseModal {

	private String title;
	private String description;
	private String priority;
	private String status;
	private Date dueDate;
	private Double estimatedHours;
	private String assignee;
	private String tags;
}
