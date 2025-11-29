package org.xutils.common.util;

import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.xutils.C21620x;

/* loaded from: classes.dex */
public final class ProcessLock implements Closeable {

    /* renamed from: f */
    private static final String f66852f = "process_lock";

    /* renamed from: g */
    private static final DoubleKeyValueMap<String, Integer, ProcessLock> f66853g = new DoubleKeyValueMap<>();

    /* renamed from: h */
    private static final DecimalFormat f66854h = new DecimalFormat("0.##################");

    /* renamed from: a */
    private final String f66855a;

    /* renamed from: b */
    private final FileLock f66856b;

    /* renamed from: c */
    private final File f66857c;

    /* renamed from: d */
    private final Closeable f66858d;

    /* renamed from: e */
    private final boolean f66859e;

    static {
        IOUtil.deleteFileOrDir(C21620x.app().getDir(f66852f, 0));
    }

    private ProcessLock(String str, File file, FileLock fileLock, Closeable closeable, boolean z) {
        this.f66855a = str;
        this.f66856b = fileLock;
        this.f66857c = file;
        this.f66858d = closeable;
        this.f66859e = z;
    }

    public static ProcessLock tryLock(String str, boolean z) {
        return m963a(str, m964a(str), z);
    }

    public static ProcessLock tryLock(String str, boolean z, long j) throws InterruptedException {
        long currentTimeMillis = System.currentTimeMillis() + j;
        String a = m964a(str);
        ProcessLock processLock = null;
        while (System.currentTimeMillis() < currentTimeMillis && (processLock = m963a(str, a, z)) == null) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException e) {
                throw e;
            } catch (Throwable unused) {
            }
        }
        return processLock;
    }

    public boolean isValid() {
        return m961a(this.f66856b);
    }

    public void release() {
        m962a(this.f66855a, this.f66856b, this.f66857c, this.f66858d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        release();
    }

    /* renamed from: a */
    private static boolean m961a(FileLock fileLock) {
        return fileLock != null && fileLock.isValid();
    }

    /* renamed from: a */
    private static void m962a(String str, FileLock fileLock, File file, Closeable closeable) {
        synchronized (f66853g) {
            if (fileLock != null) {
                f66853g.remove(str, Integer.valueOf(fileLock.hashCode()));
                ConcurrentHashMap<Integer, ProcessLock> concurrentHashMap = f66853g.get(str);
                if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                    IOUtil.deleteFileOrDir(file);
                }
                if (fileLock.channel().isOpen()) {
                    fileLock.release();
                }
                IOUtil.closeQuietly(fileLock.channel());
            }
            IOUtil.closeQuietly(closeable);
        }
    }

    /* renamed from: a */
    private static String m964a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "0";
        }
        double d = 0.0d;
        byte[] bytes = str.getBytes();
        for (int i = 0; i < str.length(); i++) {
            double d2 = bytes[i];
            Double.isNaN(d2);
            d = ((d * 255.0d) + d2) * 0.005d;
        }
        return f66854h.format(d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static ProcessLock m963a(String str, String str2, boolean z) {
        Throwable th;
        FileInputStream fileInputStream;
        FileChannel fileChannel;
        synchronized (f66853g) {
            ConcurrentHashMap<Integer, ProcessLock> concurrentHashMap = f66853g.get(str);
            if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                Iterator<Map.Entry<Integer, ProcessLock>> it2 = concurrentHashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    ProcessLock value = it2.next().getValue();
                    if (value == null) {
                        it2.remove();
                    } else if (!value.isValid()) {
                        it2.remove();
                    } else if (z) {
                        return null;
                    } else {
                        if (value.f66859e) {
                            return null;
                        }
                    }
                }
            }
            try {
                File file = new File(C21620x.app().getDir(f66852f, 0), str2);
                if (file.exists() || file.createNewFile()) {
                    if (z) {
                        FileOutputStream fileOutputStream = new FileOutputStream(file, false);
                        fileChannel = fileOutputStream.getChannel();
                        fileInputStream = fileOutputStream;
                    } else {
                        FileInputStream fileInputStream2 = new FileInputStream(file);
                        fileChannel = fileInputStream2.getChannel();
                        fileInputStream = fileInputStream2;
                    }
                    try {
                        if (fileChannel != null) {
                            FileLock tryLock = fileChannel.tryLock(0L, Long.MAX_VALUE, !z);
                            if (m961a(tryLock)) {
                                ProcessLock processLock = new ProcessLock(str, file, tryLock, fileInputStream, z);
                                f66853g.put(str, Integer.valueOf(tryLock.hashCode()), processLock);
                                return processLock;
                            }
                            m962a(str, tryLock, file, fileInputStream);
                        } else {
                            throw new IOException("can not get file channel:" + file.getAbsolutePath());
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        LogUtil.m976d("tryLock: " + str + ", " + th.getMessage());
                        IOUtil.closeQuietly(fileInputStream);
                        IOUtil.closeQuietly(fileChannel);
                        return null;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
                fileChannel = null;
            }
            return null;
        }
    }

    public String toString() {
        return this.f66855a + ": " + this.f66857c.getName();
    }

    protected void finalize() throws Throwable {
        super.finalize();
        release();
    }
}
