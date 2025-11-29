package p063c.p254o.p255a.p260f;

import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import p063c.p254o.p255a.p259e.C3192e;

/* renamed from: c.o.a.f.e */
/* loaded from: classes.dex */
public class C3200e {

    /* renamed from: a */
    private static File f13230a;

    /* renamed from: b */
    private static FileChannel f13231b;

    /* renamed from: c */
    private static FileLock f13232c;

    /* renamed from: d */
    private static File f13233d;

    /* renamed from: e */
    private static FileChannel f13234e;

    /* renamed from: f */
    private static FileLock f13235f;

    /* renamed from: a */
    public static synchronized boolean m14833a() {
        synchronized (C3200e.class) {
            C3205h.m14817i();
            if (f13233d == null) {
                f13233d = new File(C3192e.m14858i());
            }
            if (!f13233d.exists()) {
                try {
                    f13233d.createNewFile();
                } catch (Exception unused) {
                    return false;
                }
            }
            if (f13234e == null) {
                try {
                    f13234e = new RandomAccessFile(f13233d, "rw").getChannel();
                } catch (Exception unused2) {
                    return false;
                }
            }
            try {
                FileLock tryLock = f13234e.tryLock();
                if (tryLock != null) {
                    f13235f = tryLock;
                    return true;
                }
            } catch (Throwable unused3) {
            }
            return false;
        }
    }

    /* renamed from: b */
    public static synchronized void m14832b() {
        synchronized (C3200e.class) {
            C3205h.m14817i();
            if (f13230a == null) {
                f13230a = new File(C3192e.m14860g());
            }
            if (!f13230a.exists()) {
                try {
                    f13230a.createNewFile();
                } catch (Exception unused) {
                    return;
                }
            }
            if (f13231b == null) {
                try {
                    f13231b = new RandomAccessFile(f13230a, "rw").getChannel();
                } catch (Exception unused2) {
                    return;
                }
            }
            try {
                f13232c = f13231b.lock();
            } catch (Throwable unused3) {
            }
        }
    }

    /* renamed from: c */
    public static synchronized void m14831c() {
        synchronized (C3200e.class) {
            C3205h.m14817i();
            FileLock fileLock = f13232c;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (Exception unused) {
                } catch (Throwable th) {
                    f13232c = null;
                    throw th;
                }
                f13232c = null;
            }
            FileChannel fileChannel = f13231b;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    f13231b = null;
                    throw th2;
                }
                f13231b = null;
            }
        }
    }

    /* renamed from: d */
    public static synchronized void m14830d() {
        synchronized (C3200e.class) {
            C3205h.m14817i();
            FileLock fileLock = f13235f;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (Exception unused) {
                } catch (Throwable th) {
                    f13235f = null;
                    throw th;
                }
                f13235f = null;
            }
            FileChannel fileChannel = f13234e;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    f13234e = null;
                    throw th2;
                }
                f13234e = null;
            }
        }
    }
}
