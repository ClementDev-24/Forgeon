package org.fg.filehandler.service;

public interface CloudFileTransfer <T extends Comparable<T>> extends FileTransfer {
    T getCloudConnection();
}
