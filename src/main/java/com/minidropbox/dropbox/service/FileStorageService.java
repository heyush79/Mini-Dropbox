package com.minidropbox.dropbox.service;

import com.minidropbox.dropbox.model.FileChunk;
import com.minidropbox.dropbox.model.FileMetadata;
import com.minidropbox.dropbox.model.User;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class FileStorageService {
    @Value("${app.file-storage.base-dir}")
    private String baseDir;
    
    @Value("${app.file-storage.chunk-size}")
    private int chunkSize;
    
    public FileMetadata storeFile(MultipartFile file, User owner) throws IOException {
        // Create base directory if not exists
        Path rootPath = Paths.get(baseDir);
        if (!Files.exists(rootPath)) {
            Files.createDirectories(rootPath);
        }
        
        // Generate unique file ID
        String fileId = UUID.randomUUID().toString();
        String originalFilename = file.getOriginalFilename();
        String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String storedFilename = fileId + fileExtension;
        
        // Split file into chunks
        byte[] fileBytes = file.getBytes();
        int chunkCount = (int) Math.ceil((double) fileBytes.length / chunkSize);
        
        List<FileChunk> chunks = new ArrayList<>();
        for (int i = 0; i < chunkCount; i++) {
            int start = i * chunkSize;
            int end = Math.min(start + chunkSize, fileBytes.length);
            byte[] chunkBytes = new byte[end - start];
            System.arraycopy(fileBytes, start, chunkBytes, 0, end - start);
            
            String chunkId = UUID.randomUUID().toString();
            String chunkFilename = fileId + "_" + i + fileExtension;
            Path chunkPath = rootPath.resolve(chunkFilename);
            Files.write(chunkPath, chunkBytes);
            
            FileChunk chunk = new FileChunk();
            chunk.setChunkId(chunkId);
            chunk.setChunkNumber(i);
            chunk.setChunkSize((long) chunkBytes.length);
            chunk.setChunkPath(chunkPath.toString());
            chunks.add(chunk);
        }
        
        // Create file metadata
        FileMetadata metadata = new FileMetadata();
        metadata.setFileName(originalFilename);
        metadata.setFileType(file.getContentType());
        metadata.setFileSize(file.getSize());
        metadata.setFilePath(rootPath.resolve(storedFilename).toString());
        metadata.setUploadDate(LocalDateTime.now());
        metadata.setOwner(owner);
        metadata.setPublic(false);
        metadata.setChunks(chunks);
        
        return metadata;
    }
    
    public byte[] retrieveFile(FileMetadata metadata) throws IOException {
        List<FileChunk> chunks = metadata.getChunks();
        byte[] fileBytes = new byte[metadata.getFileSize().intValue()];
        
        int position = 0;
        for (FileChunk chunk : chunks) {
            byte[] chunkBytes = Files.readAllBytes(Paths.get(chunk.getChunkPath()));
            System.arraycopy(chunkBytes, 0, fileBytes, position, chunkBytes.length);
            position += chunkBytes.length;
        }
        
        return fileBytes;
    }
    
    public void deleteFile(FileMetadata metadata) throws IOException {
        // Delete all chunks
        for (FileChunk chunk : metadata.getChunks()) {
            Files.deleteIfExists(Paths.get(chunk.getChunkPath()));
        }
        
        // Delete metadata
        // Note: The actual file is just chunks, no complete file is stored
    }
}