package p063c.p258p.p259a.p264f;

import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import p063c.p258p.p259a.p263e.C3221e;

/* renamed from: c.p.a.f.e */
/* loaded from: classes.dex */
public class C3229e {

    /* renamed from: a */
    private static File f13285a;

    /* renamed from: b */
    private static FileChannel f13286b;

    /* renamed from: c */
    private static FileLock f13287c;

    /* renamed from: d */
    private static File f13288d;

    /* renamed from: e */
    private static FileChannel f13289e;

    /* renamed from: f */
    private static FileLock f13290f;

    /* renamed from: a */
    public static synchronized boolean m15820a() {
        synchronized (C3229e.class) {
            C3234h.m15804i();
            if (f13288d == null) {
                f13288d = new File(C3221e.m15845i());
            }
            if (!f13288d.exists()) {
                try {
                    f13288d.createNewFile();
                } catch (Exception unused) {
                    return false;
                }
            }
            if (f13289e == null) {
                try {
                    f13289e = new RandomAccessFile(f13288d, "rw").getChannel();
                } catch (Exception unused2) {
                    return false;
                }
            }
            try {
                FileLock tryLock = f13289e.tryLock();
                if (tryLock != null) {
                    f13290f = tryLock;
                    return true;
                }
            } catch (Throwable unused3) {
            }
            return false;
        }
    }

    /* renamed from: b */
    public static synchronized void m15819b() {
        synchronized (C3229e.class) {
            C3234h.m15804i();
            if (f13285a == null) {
                f13285a = new File(C3221e.m15847g());
            }
            if (!f13285a.exists()) {
                try {
                    f13285a.createNewFile();
                } catch (Exception unused) {
                    return;
                }
            }
            if (f13286b == null) {
                try {
                    f13286b = new RandomAccessFile(f13285a, "rw").getChannel();
                } catch (Exception unused2) {
                    return;
                }
            }
            try {
                f13287c = f13286b.lock();
            } catch (Throwable unused3) {
            }
        }
    }

    /* renamed from: c */
    public static synchronized void m15818c() {
        synchronized (C3229e.class) {
            C3234h.m15804i();
            FileLock fileLock = f13287c;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (Exception unused) {
                } catch (Throwable th) {
                    f13287c = null;
                    throw th;
                }
                f13287c = null;
            }
            FileChannel fileChannel = f13286b;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    f13286b = null;
                    throw th2;
                }
                f13286b = null;
            }
        }
    }

    /* renamed from: d */
    public static synchronized void m15817d() {
        synchronized (C3229e.class) {
            C3234h.m15804i();
            FileLock fileLock = f13290f;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (Exception unused) {
                } catch (Throwable th) {
                    f13290f = null;
                    throw th;
                }
                f13290f = null;
            }
            FileChannel fileChannel = f13289e;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    f13289e = null;
                    throw th2;
                }
                f13289e = null;
            }
        }
    }
}
