package com.minidropbox.dropbox.controller;

import com.minidropbox.dropbox.model.FileMetadata;
import com.minidropbox.dropbox.model.User;
import com.minidropbox.dropbox.payload.response.MessageResponse;
import com.minidropbox.dropbox.service.FileService;
import com.minidropbox.dropbox.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/files")
public class FileController {
    @Autowired
    private FileService fileService;
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/upload")
    public ResponseEntity<MessageResponse> uploadFile(
            @RequestParam("file") MultipartFile file,
            Authentication authentication) {
        User user = userService.getCurrentUser(authentication);
        FileMetadata metadata = fileService.storeFile(file, user);
        
        return ResponseEntity.ok()
                .body(new MessageResponse("File uploaded successfully! ID: " + metadata.getId()));
    }
    
    @GetMapping
    public ResponseEntity<List<FileMetadata>> listFiles(Authentication authentication) {
        User user = userService.getCurrentUser(authentication);
        List<FileMetadata> files = fileService.listUserFiles(user);
        return ResponseEntity.ok(files);
    }
    
    @GetMapping("/download/{fileId}")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable Long fileId,
            Authentication authentication) throws Exception {
        User user = userService.getCurrentUser(authentication);
        FileMetadata file = fileService.getFile(fileId, user);
        
        byte[] fileContent = fileService.retrieveFile(file);
        ByteArrayResource resource = new ByteArrayResource(fileContent);
        
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(file.getFileType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, 
                        "attachment; filename=\"" + file.getFileName() + "\"")
                .body(resource);
    }
    
    @PostMapping("/share")
    public ResponseEntity<MessageResponse> shareFile(
            @RequestParam Long fileId,
            @RequestParam String username,
            Authentication authentication) {
        User owner = userService.getCurrentUser(authentication);
        fileService.shareFileWithUser(fileId, username, owner);
        
        return ResponseEntity.ok()
                .body(new MessageResponse("File shared successfully with " + username));
    }
    
    @DeleteMapping("/{fileId}")
    public ResponseEntity<MessageResponse> deleteFile(
            @PathVariable Long fileId,
            Authentication authentication) {
        User user = userService.getCurrentUser(authentication);
        fileService.deleteFile(fileId, user);
        
        return ResponseEntity.ok()
                .body(new MessageResponse("File deleted successfully!"));
    }
}