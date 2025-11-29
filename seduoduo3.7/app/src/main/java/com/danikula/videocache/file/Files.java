package com.danikula.videocache.file;

import com.danikula.videocache.HttpProxyCacheDebuger;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public class Files {

    /* loaded from: classes.dex */
    private static final class LastModifiedComparator implements Comparator<File> {
        public LastModifiedComparator() {
        }

        /* renamed from: a */
        public int compare(File file, File file2) {
            return m31673a(file.lastModified(), file2.lastModified());
        }

        /* renamed from: a */
        public final int m31673a(long j, long j2) {
            return Long.compare(j, j2);
        }
    }

    /* renamed from: a */
    public static List<File> m31678a(File file) {
        LinkedList linkedList = new LinkedList();
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return linkedList;
        }
        List<File> asList = Arrays.asList(listFiles);
        Collections.sort(asList, new LastModifiedComparator());
        return asList;
    }

    /* renamed from: b */
    public static void m31677b(File file) throws IOException {
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IOException("File " + file + " is not directory!");
            }
        } else if (!file.mkdirs()) {
            throw new IOException(String.format("Directory %s can't be created", file.getAbsolutePath()));
        }
    }

    /* renamed from: c */
    public static void m31676c(File file) throws IOException {
        long length = file.length();
        if (length == 0) {
            m31675d(file);
            return;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
        long j = length - 1;
        randomAccessFile.seek(j);
        byte readByte = randomAccessFile.readByte();
        randomAccessFile.seek(j);
        randomAccessFile.write(readByte);
        randomAccessFile.close();
    }

    /* renamed from: d */
    public static void m31675d(File file) throws IOException {
        if (!file.delete() || !file.createNewFile()) {
            throw new IOException("Error recreate zero-size file " + file);
        }
    }

    /* renamed from: e */
    public static void m31674e(File file) throws IOException {
        if (file.exists()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (!file.setLastModified(currentTimeMillis)) {
                m31676c(file);
                if (file.lastModified() < currentTimeMillis) {
                    HttpProxyCacheDebuger.m31769c("Last modified date {} is not set for file {}", new Date(file.lastModified()).toString() + "\n" + file.getAbsolutePath());
                }
            }
        }
    }
}
