package com.minidropbox.dropbox.repoLayer;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.minidropbox.dropbox.model.FileChunk;
import com.minidropbox.dropbox.model.FileMetadata;

public interface FileChunkRepository extends JpaRepository<FileChunk, Long> {
    List<FileChunk> findByFile(FileMetadata file);
}