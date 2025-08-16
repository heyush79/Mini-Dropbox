package com.minidropbox.dropbox.service;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Autowired;
import com.minidropbox.dropbox.repoLayer.FileMetadataRepository;
import com.minidropbox.dropbox.repoLayer.FileChunkRepository;
import com.minidropbox.dropbox.model.FileMetadata;
import com.minidropbox.dropbox.model.FileChunk;
import com.minidropbox.dropbox.model.User;
import java.util.List;
@Service


public class FileService {
    @Autowired
    private FileMetadataRepository fileMetadataRepository;

    @Autowired
    private FileChunkRepository fileChunkRepository;

    public List<FileMetadata> getFilesByUser(User user) {
        return fileMetadataRepository.findByOwner(user);
    }

    public List<FileMetadata> getSharedFiles(User user) {
        return fileMetadataRepository.findBySharedWithUsersContains(user);
    }

    public List<FileMetadata> getPublicFiles() {
        return fileMetadataRepository.findByIsPublicTrue();
    }

    public List<FileChunk> getFileChunks(FileMetadata file) {
        return fileChunkRepository.findByFile(file);
    }
    public FileMetadata getFileById(Long fileId) {
        return fileMetadataRepository.findById(fileId)
                .orElseThrow(() -> new RuntimeException("File not found with ID: " + fileId));
    }
    public FileMetadata storeFile(FileMetadata fileMetadata) {
        return fileMetadataRepository.save(fileMetadata);
    }
    public void deleteFile(FileMetadata fileMetadata) {
        fileMetadataRepository.delete(fileMetadata);
    }

    public FileMetadata storeFile(MultipartFile file, User user) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'storeFile'");
    }

    public List<FileMetadata> listUserFiles(User user) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listUserFiles'");
    }

    public FileMetadata getFile(Long fileId, User user) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getFile'");
    }

    public byte[] retrieveFile(FileMetadata file) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'retrieveFile'");
    }

    public void shareFileWithUser(Long fileId, String username, User owner) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'shareFileWithUser'");
    }

    public void deleteFile(Long fileId, User user) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteFile'");
    }

    
}
