package com.danikula.videocache.p150c;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import org.slf4j.AbstractC21529c;
import org.slf4j.C21530d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.danikula.videocache.c.e */
/* loaded from: classes2.dex */
public class C4429e {

    /* renamed from: a */
    private static final AbstractC21529c f12945a = C21530d.m1120a("Files");

    C4429e() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m55818a(File file) throws IOException {
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IOException("File " + file + " is not directory!");
            }
        } else if (!file.mkdirs()) {
            throw new IOException(String.format("Directory %s can't be created", file.getAbsolutePath()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static List<File> m55817b(File file) {
        LinkedList linkedList = new LinkedList();
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return linkedList;
        }
        List<File> asList = Arrays.asList(listFiles);
        Collections.sort(asList, new C4431a());
        return asList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m55816c(File file) throws IOException {
        if (file.exists()) {
            file.setLastModified(System.currentTimeMillis());
        }
    }

    /* renamed from: d */
    static void m55815d(File file) throws IOException {
        long length = file.length();
        if (length == 0) {
            m55814e(file);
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

    /* renamed from: e */
    private static void m55814e(File file) throws IOException {
        if (!file.delete() || !file.createNewFile()) {
            throw new IOException("Error recreate zero-size file " + file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.danikula.videocache.c.e$a */
    /* loaded from: classes2.dex */
    public static final class C4431a implements Comparator<File> {
        /* renamed from: a */
        private int m55813a(long j, long j2) {
            if (j < j2) {
                return -1;
            }
            return j == j2 ? 0 : 1;
        }

        private C4431a() {
        }

        /* renamed from: a */
        public int compare(File file, File file2) {
            return m55813a(file.lastModified(), file2.lastModified());
        }
    }
}
