package com.fpd.file_processing_dashboard.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fpd.file_processing_dashboard.entity.FileJob;

public interface FileJobRepository extends JpaRepository<FileJob, Long> {

}
