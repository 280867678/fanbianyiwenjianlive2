package com.gg.ssp.net.x.a.b;

import android.text.TextUtils;
import com.gg.ssp.net.x.a;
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

/* compiled from: ProcessLock */
public final class i implements Closeable {
    private static final b<String, Integer, i> f = new b<>();
    private static final DecimalFormat g = new DecimalFormat("0.##################");
    private final String a;
    private final FileLock b;
    private final File c;
    private final Closeable d;
    private final boolean e;

    static {
        d.a(a.b().getDir("process_lock", 0));
    }

    private i(String str, File file, FileLock fileLock, Closeable closeable, boolean z) {
        this.a = str;
        this.b = fileLock;
        this.c = file;
        this.d = closeable;
        this.e = z;
    }

    public static i a(String str, boolean z) {
        return a(str, a(str), z);
    }

    public static i a(String str, boolean z, long j) {
        long currentTimeMillis = System.currentTimeMillis() + j;
        String a2 = a(str);
        i iVar = null;
        while (System.currentTimeMillis() < currentTimeMillis && (iVar = a(str, a2, z)) == null) {
            try {
                Thread.sleep(1);
            } catch (InterruptedException e2) {
                throw e2;
            } catch (Throwable unused) {
            }
        }
        return iVar;
    }

    public boolean a() {
        return a(this.b);
    }

    public void b() {
        a(this.a, this.b, this.c, this.d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b();
    }

    private static boolean a(FileLock fileLock) {
        return fileLock != null && fileLock.isValid();
    }

    private static void a(String str, FileLock fileLock, File file, Closeable closeable) {
        FileChannel channel;
        synchronized (f) {
            if (fileLock != null) {
                try {
                    f.a(str, Integer.valueOf(fileLock.hashCode()));
                    ConcurrentHashMap<Integer, i> a2 = f.a(str);
                    if (a2 == null || a2.isEmpty()) {
                        d.a(file);
                    }
                    if (fileLock.channel().isOpen()) {
                        fileLock.release();
                    }
                    channel = fileLock.channel();
                } catch (Throwable th) {
                    d.a(fileLock.channel());
                    throw th;
                }
                d.a(channel);
            }
            d.a(closeable);
        }
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "0";
        }
        double d2 = 0.0d;
        byte[] bytes = str.getBytes();
        for (int i = 0; i < str.length(); i++) {
            double d3 = (double) bytes[i];
            Double.isNaN(d3);
            d2 = ((d2 * 255.0d) + d3) * 0.005d;
        }
        return g.format(d2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r13v7, resolved type: java.io.FileOutputStream */
    /* JADX WARN: Multi-variable type inference failed */
    private static i a(String str, String str2, boolean z) {
        Throwable th;
        FileInputStream fileInputStream;
        FileChannel fileChannel;
        FileInputStream fileInputStream2;
        synchronized (f) {
            ConcurrentHashMap<Integer, i> a2 = f.a(str);
            if (a2 != null && !a2.isEmpty()) {
                Iterator<Map.Entry<Integer, i>> it2 = a2.entrySet().iterator();
                while (it2.hasNext()) {
                    i value = it2.next().getValue();
                    if (value == null) {
                        it2.remove();
                    } else if (!value.a()) {
                        it2.remove();
                    } else if (z) {
                        return null;
                    } else {
                        if (value.e) {
                            return null;
                        }
                    }
                }
            }
            try {
                File file = new File(a.b().getDir("process_lock", 0), str2);
                if (file.exists() || file.createNewFile()) {
                    if (z) {
                        FileOutputStream fileOutputStream = new FileOutputStream(file, false);
                        fileChannel = fileOutputStream.getChannel();
                        fileInputStream2 = fileOutputStream;
                    } else {
                        FileInputStream fileInputStream3 = new FileInputStream(file);
                        fileChannel = fileInputStream3.getChannel();
                        fileInputStream2 = fileInputStream3;
                    }
                    if (fileChannel != null) {
                        try {
                            FileLock tryLock = fileChannel.tryLock(0, Long.MAX_VALUE, !z);
                            if (a(tryLock)) {
                                i iVar = new i(str, file, tryLock, fileInputStream2, z);
                                f.a(str, Integer.valueOf(tryLock.hashCode()), iVar);
                                return iVar;
                            }
                            a(str, tryLock, file, fileInputStream2);
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream2;
                            f.a("tryLock: " + str + ", " + th.getMessage());
                            d.a((Closeable) fileInputStream);
                            d.a(fileChannel);
                            return null;
                        }
                    } else {
                        throw new IOException("can not get file channel:" + file.getAbsolutePath());
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
                fileChannel = null;
                f.a("tryLock: " + str + ", " + th.getMessage());
                d.a((Closeable) fileInputStream);
                d.a(fileChannel);
                return null;
            }
            return null;
        }
    }

    public String toString() {
        return this.a + ": " + this.c.getName();
    }

    /* access modifiers changed from: protected */
    @Override // java.lang.Object
    public void finalize() {
        super.finalize();
        b();
    }
}
