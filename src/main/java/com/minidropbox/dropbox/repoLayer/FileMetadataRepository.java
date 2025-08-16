package com.minidropbox.dropbox.repoLayer;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.minidropbox.dropbox.model.FileMetadata;
import com.minidropbox.dropbox.model.User;

public interface FileMetadataRepository extends JpaRepository<FileMetadata, Long> {
    List<FileMetadata> findByOwner(User owner);
    List<FileMetadata> findBySharedWithUsersContains(User user);
    List<FileMetadata> findByIsPublicTrue();
}
