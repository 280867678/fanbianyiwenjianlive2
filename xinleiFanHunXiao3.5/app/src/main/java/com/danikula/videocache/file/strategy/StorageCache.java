package com.danikula.videocache.file.strategy;

import java.io.File;

/* loaded from: classes7.dex */
public class StorageCache {
    private File mCacheDir;
    private String mUrl;

    public void calTotalCacheSize() {
    }

    public void checkIsCurrentVideo() {
    }

    public void deleteAllCache() {
    }

    public void deleteForSize(long j) {
    }

    public void deleteSingleTs() {
    }

    public StorageCache(File file, String str) {
        this.mCacheDir = file;
        this.mUrl = str;
    }

    private void queryLocalCacheVideos() {
        File file = this.mCacheDir;
        if (file != null && file.listFiles() == null) {
        }
    }

    public long cacheTotalSize() {
        File[] listFiles;
        File file = this.mCacheDir;
        if (!(file == null || (listFiles = file.listFiles()) == null)) {
            int i = 0;
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    i = (int) (i + calVideoSize(new File(file2.getAbsolutePath())));
                }
            }
            return i;
        }
        return 0;
    }

    private long calVideoSize(File file) {
        long j = 0;
        if (file != null && file.exists()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return 0L;
            }
            for (File file2 : listFiles) {
                if (file2 != null && file2.exists() && file2.isFile()) {
                    j += file2.length();
                }
            }
        }
        return j;
    }
}
