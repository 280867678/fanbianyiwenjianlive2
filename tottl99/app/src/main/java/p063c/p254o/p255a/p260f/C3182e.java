package p063c.p254o.p255a.p260f;

import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import p063c.p254o.p255a.p259e.C3174e;

/* renamed from: c.o.a.f.e */
/* loaded from: classes.dex */
public class C3182e {

    /* renamed from: a */
    private static File f13224a;

    /* renamed from: b */
    private static FileChannel f13225b;

    /* renamed from: c */
    private static FileLock f13226c;

    /* renamed from: d */
    private static File f13227d;

    /* renamed from: e */
    private static FileChannel f13228e;

    /* renamed from: f */
    private static FileLock f13229f;

    /* renamed from: a */
    public static synchronized boolean m14947a() {
        synchronized (C3182e.class) {
            C3187h.m14963i();
            if (f13227d == null) {
                f13227d = new File(C3174e.m14922i());
            }
            if (!f13227d.exists()) {
                try {
                    f13227d.createNewFile();
                } catch (Exception unused) {
                    return false;
                }
            }
            if (f13228e == null) {
                try {
                    f13228e = new RandomAccessFile(f13227d, "rw").getChannel();
                } catch (Exception unused2) {
                    return false;
                }
            }
            try {
                FileLock tryLock = f13228e.tryLock();
                if (tryLock != null) {
                    f13229f = tryLock;
                    return true;
                }
            } catch (Throwable unused3) {
            }
            return false;
        }
    }

    /* renamed from: b */
    public static synchronized void m14948b() {
        synchronized (C3182e.class) {
            C3187h.m14963i();
            if (f13224a == null) {
                f13224a = new File(C3174e.m14920g());
            }
            if (!f13224a.exists()) {
                try {
                    f13224a.createNewFile();
                } catch (Exception unused) {
                    return;
                }
            }
            if (f13225b == null) {
                try {
                    f13225b = new RandomAccessFile(f13224a, "rw").getChannel();
                } catch (Exception unused2) {
                    return;
                }
            }
            try {
                f13226c = f13225b.lock();
            } catch (Throwable unused3) {
            }
        }
    }

    /* renamed from: c */
    public static synchronized void m14949c() {
        synchronized (C3182e.class) {
            C3187h.m14963i();
            FileLock fileLock = f13226c;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (Exception unused) {
                } catch (Throwable th) {
                    f13226c = null;
                    throw th;
                }
                f13226c = null;
            }
            FileChannel fileChannel = f13225b;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    f13225b = null;
                    throw th2;
                }
                f13225b = null;
            }
        }
    }

    /* renamed from: d */
    public static synchronized void m14950d() {
        synchronized (C3182e.class) {
            C3187h.m14963i();
            FileLock fileLock = f13229f;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (Exception unused) {
                } catch (Throwable th) {
                    f13229f = null;
                    throw th;
                }
                f13229f = null;
            }
            FileChannel fileChannel = f13228e;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    f13228e = null;
                    throw th2;
                }
                f13228e = null;
            }
        }
    }
}
