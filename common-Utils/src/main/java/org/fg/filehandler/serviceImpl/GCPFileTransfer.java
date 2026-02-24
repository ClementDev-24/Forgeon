package org.fg.filehandler.serviceImpl;

import org.fg.filehandler.service.CloudFileTransfer;

import java.nio.file.Path;
import java.util.List;

public class GCPFileTransfer implements CloudFileTransfer<Integer> {
    @Override
    public boolean moveFolder(Path source, Path target) {
        return false;
    }

    @Override
    public boolean moveFile(Path source, Path target) {
        return false;
    }

    @Override
    public boolean copyFile(Path source, Path target) {
        return false;
    }

    @Override
    public boolean copyFolder(Path source, Path target) {
        return false;
    }

    @Override
    public boolean createFolder(Path source) {
        return false;
    }

    @Override
    public boolean deleteFile(Path source) {
        return false;
    }

    @Override
    public boolean deleteFolder(Path source) {
        return false;
    }

    @Override
    public boolean renameFile(Path source, Path target) {
        return false;
    }

    @Override
    public boolean renameFolder(Path source, Path target) {
        return false;
    }

    @Override
    public long getFileSize(Path source) {
        return 0;
    }

    @Override
    public long getFolderSize(Path source) {
        return 0;
    }

    @Override
    public List<Path> listFiles(Path source) {
        return List.of();
    }

    @Override
    public List<Path> listFolders(Path source) {
        return List.of();
    }

    @Override
    public Integer getCloudConnection() {
        return null;
    }
}
