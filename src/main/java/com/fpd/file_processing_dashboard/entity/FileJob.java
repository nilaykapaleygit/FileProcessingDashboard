package com.fpd.file_processing_dashboard.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="file_jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileJob {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String fileName;

	@Enumerated(EnumType.STRING)
	private JobStatus status;

	private Integer totalRecords;

	private Integer processedRecords;

	private LocalDateTime uploadedAt;

	private LocalDateTime completedAt;
}
