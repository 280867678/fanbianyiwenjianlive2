package com.danikula.videocache.file;

import java.io.File;

/* loaded from: classes7.dex */
public class TotalSizeLruDiskUsage extends LruDiskUsage {
    private final long maxSize;

    private void t() {
    }

    public TotalSizeLruDiskUsage(long j) {
        if (j > 0) {
            this.maxSize = j;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    @Override // com.danikula.videocache.file.LruDiskUsage
    protected boolean accept(File file, long j, int i) {
        return j <= this.maxSize;
    }
}
