package com.minidropbox.dropbox.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class FileChunk {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String chunkId;
    private Integer chunkNumber;
    private Long chunkSize;
    private String chunkPath;
    
    @ManyToOne
    @JoinColumn(name = "file_id")
    private FileMetadata file;
}
