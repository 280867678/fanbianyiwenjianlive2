package d.b.a.q.p.a0;

import android.util.Log;
import d.b.a.o.a;
import d.b.a.q.h;
import d.b.a.q.p.a0.a;
import java.io.File;
import java.io.IOException;

/* compiled from: DiskLruCacheWrapper.java */
/* loaded from: classes.dex */
public class e implements a {

    /* renamed from: f  reason: collision with root package name */
    private static final String f6503f = "DiskLruCacheWrapper";

    /* renamed from: g  reason: collision with root package name */
    private static final int f6504g = 1;

    /* renamed from: h  reason: collision with root package name */
    private static final int f6505h = 1;

    /* renamed from: i  reason: collision with root package name */
    private static e f6506i;

    /* renamed from: b  reason: collision with root package name */
    private final File f6508b;

    /* renamed from: c  reason: collision with root package name */
    private final long f6509c;

    /* renamed from: e  reason: collision with root package name */
    private a f6511e;

    /* renamed from: d  reason: collision with root package name */
    private final c f6510d = new c();

    /* renamed from: a  reason: collision with root package name */
    private final m f6507a = new m();

    @Deprecated
    protected e(File file, long j2) {
        this.f6508b = file;
        this.f6509c = j2;
    }

    public static a a(File file, long j2) {
        return new e(file, j2);
    }

    @Deprecated
    public static synchronized a b(File file, long j2) {
        e eVar;
        synchronized (e.class) {
            if (f6506i == null) {
                f6506i = new e(file, j2);
            }
            eVar = f6506i;
        }
        return eVar;
    }

    @Override // d.b.a.q.p.a0.a
    public synchronized void clear() {
        try {
            a().delete();
        } catch (IOException e2) {
            if (Log.isLoggable(f6503f, 5)) {
                Log.w(f6503f, "Unable to clear disk cache or disk cache cleared externally", e2);
            }
        }
        b();
    }

    private synchronized a a() throws IOException {
        if (this.f6511e == null) {
            this.f6511e = a.a(this.f6508b, 1, 1, this.f6509c);
        }
        return this.f6511e;
    }

    @Override // d.b.a.q.p.a0.a
    public void b(h hVar) {
        try {
            a().g(this.f6507a.a(hVar));
        } catch (IOException e2) {
            if (Log.isLoggable(f6503f, 5)) {
                Log.w(f6503f, "Unable to delete from disk cache", e2);
            }
        }
    }

    @Override // d.b.a.q.p.a0.a
    public File a(h hVar) {
        String a2 = this.f6507a.a(hVar);
        if (Log.isLoggable(f6503f, 2)) {
            Log.v(f6503f, "Get: Obtained: " + a2 + " for for Key: " + hVar);
        }
        try {
            a.e f2 = a().f(a2);
            if (f2 != null) {
                return f2.a(0);
            }
            return null;
        } catch (IOException e2) {
            if (!Log.isLoggable(f6503f, 5)) {
                return null;
            }
            Log.w(f6503f, "Unable to get from disk cache", e2);
            return null;
        }
    }

    private synchronized void b() {
        this.f6511e = null;
    }

    /* JADX WARN: Finally extract failed */
    @Override // d.b.a.q.p.a0.a
    public void a(h hVar, a.b bVar) {
        d.b.a.o.a a2;
        String a3 = this.f6507a.a(hVar);
        this.f6510d.a(a3);
        try {
            if (Log.isLoggable(f6503f, 2)) {
                Log.v(f6503f, "Put: Obtained: " + a3 + " for for Key: " + hVar);
            }
            try {
                a2 = a();
            } catch (IOException e2) {
                if (Log.isLoggable(f6503f, 5)) {
                    Log.w(f6503f, "Unable to put to disk cache", e2);
                }
            }
            if (a2.f(a3) == null) {
                a.c e3 = a2.e(a3);
                if (e3 != null) {
                    try {
                        if (bVar.a(e3.a(0))) {
                            e3.c();
                        }
                        e3.b();
                    } catch (Throwable th) {
                        e3.b();
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("Had two simultaneous puts for: " + a3);
                }
            }
        } finally {
            this.f6510d.b(a3);
        }
    }
}
