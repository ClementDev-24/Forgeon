package org.fg.filehandler.service;

import java.nio.file.Path;
import java.util.List;

public interface FileTransfer {

    boolean moveFolder(Path source, Path target);

    boolean moveFile(Path source, Path target);

    boolean copyFile(Path source, Path target);

    boolean copyFolder(Path source, Path target);

    boolean createFolder(Path source);

    boolean deleteFile(Path source);

    boolean deleteFolder(Path source);

    boolean renameFile(Path source, Path target);

    boolean renameFolder(Path source, Path target);

    long getFileSize(Path source);

    long getFolderSize(Path source);

    List<Path> listFiles(Path source);

    List<Path> listFolders(Path source);
}
