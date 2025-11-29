package p067e.p157g.p158a.p159r;

import com.tencent.qcloud.core.util.IOUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import p067e.p157g.p158a.HttpProxyCacheDebuger;

/* renamed from: e.g.a.r.d */
/* loaded from: classes.dex */
public class Files {

    /* compiled from: Files.java */
    /* renamed from: e.g.a.r.d$b */
    /* loaded from: classes.dex */
    public static final class C4346b implements Comparator<File> {
        public C4346b() {
        }

        /* renamed from: a */
        public final int m8865a(long j, long j2) {
            if (j < j2) {
                return -1;
            }
            return j == j2 ? 0 : 1;
        }

        /* renamed from: a */
        public int compare(File file, File file2) {
            return m8865a(file.lastModified(), file2.lastModified());
        }
    }

    /* renamed from: a */
    public static List<File> m8870a(File file) {
        LinkedList linkedList = new LinkedList();
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return linkedList;
        }
        List<File> asList = Arrays.asList(listFiles);
        Collections.sort(asList, new C4346b());
        return asList;
    }

    /* renamed from: b */
    public static void m8869b(File file) throws IOException {
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IOException("File " + file + " is not directory!");
            }
        } else if (!file.mkdirs()) {
            throw new IOException(String.format("Directory %s can't be created", file.getAbsolutePath()));
        }
    }

    /* renamed from: c */
    public static void m8868c(File file) throws IOException {
        long length = file.length();
        if (length == 0) {
            m8867d(file);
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
    public static void m8867d(File file) throws IOException {
        if (!file.delete() || !file.createNewFile()) {
            throw new IOException("Error recreate zero-size file " + file);
        }
    }

    /* renamed from: e */
    public static void m8866e(File file) throws IOException {
        if (file.exists()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (!file.setLastModified(currentTimeMillis)) {
                m8868c(file);
                if (file.lastModified() < currentTimeMillis) {
                    HttpProxyCacheDebuger.m8955c("Last modified date {} is not set for file {}", new Date(file.lastModified()).toString() + IOUtils.LINE_SEPARATOR_UNIX + file.getAbsolutePath());
                }
            }
        }
    }
}
