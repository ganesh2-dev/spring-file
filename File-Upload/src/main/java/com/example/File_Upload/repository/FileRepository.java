package com.example.File_Upload.repository;

import com.example.File_Upload.model.FileUpload;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FileRepository extends JpaRepository<FileUpload,Long> {

    //Specific File View
    Optional<FileUpload> findByFileName(String fileName);
}
