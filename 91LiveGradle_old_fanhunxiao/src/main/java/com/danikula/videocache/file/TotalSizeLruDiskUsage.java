package com.danikula.videocache.file;

public class TotalSizeLruDiskUsage extends LruDiskUsage {
    public TotalSizeLruDiskUsage(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("Max size must be positive number!");
        }
    }
}
