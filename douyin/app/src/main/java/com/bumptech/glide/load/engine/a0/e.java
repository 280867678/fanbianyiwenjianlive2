package com.bumptech.glide.load.engine.a0;

import android.util.Log;
import com.bumptech.glide.k.a;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.a0.a;
import java.io.File;
import java.io.IOException;

/* compiled from: DiskLruCacheWrapper.java */
/* loaded from: classes.dex */
public class e implements a {
    private static final String f = "DiskLruCacheWrapper";
    private static final int g = 1;
    private static final int h = 1;
    private static e i;

    /* renamed from: b  reason: collision with root package name */
    private final File f3754b;

    /* renamed from: c  reason: collision with root package name */
    private final long f3755c;
    private a e;

    /* renamed from: d  reason: collision with root package name */
    private final c f3756d = new c();

    /* renamed from: a  reason: collision with root package name */
    private final m f3753a = new m();

    @Deprecated
    protected e(File file, long j) {
        this.f3754b = file;
        this.f3755c = j;
    }

    public static a a(File file, long j) {
        return new e(file, j);
    }

    @Deprecated
    public static synchronized a b(File file, long j) {
        e eVar;
        synchronized (e.class) {
            if (i == null) {
                i = new e(file, j);
            }
            eVar = i;
        }
        return eVar;
    }

    @Override // com.bumptech.glide.load.engine.a0.a
    public synchronized void clear() {
        try {
            a().Q();
        } catch (IOException e) {
            if (Log.isLoggable(f, 5)) {
                Log.w(f, "Unable to clear disk cache or disk cache cleared externally", e);
            }
        }
        b();
    }

    private synchronized a a() throws IOException {
        if (this.e == null) {
            this.e = a.a(this.f3754b, 1, 1, this.f3755c);
        }
        return this.e;
    }

    @Override // com.bumptech.glide.load.engine.a0.a
    public void b(c cVar) {
        try {
            a().g(this.f3753a.a(cVar));
        } catch (IOException e) {
            if (Log.isLoggable(f, 5)) {
                Log.w(f, "Unable to delete from disk cache", e);
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.a0.a
    public File a(c cVar) {
        String a2 = this.f3753a.a(cVar);
        if (Log.isLoggable(f, 2)) {
            Log.v(f, "Get: Obtained: " + a2 + " for for Key: " + cVar);
        }
        try {
            a.e f2 = a().f(a2);
            if (f2 != null) {
                return f2.a(0);
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable(f, 5)) {
                return null;
            }
            Log.w(f, "Unable to get from disk cache", e);
            return null;
        }
    }

    private synchronized void b() {
        this.e = null;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.bumptech.glide.load.engine.a0.a
    public void a(c cVar, a.b bVar) {
        com.bumptech.glide.k.a a2;
        String a3 = this.f3753a.a(cVar);
        this.f3756d.a(a3);
        try {
            if (Log.isLoggable(f, 2)) {
                Log.v(f, "Put: Obtained: " + a3 + " for for Key: " + cVar);
            }
            try {
                a2 = a();
            } catch (IOException e) {
                if (Log.isLoggable(f, 5)) {
                    Log.w(f, "Unable to put to disk cache", e);
                }
            }
            if (a2.f(a3) == null) {
                a.c e2 = a2.e(a3);
                if (e2 != null) {
                    try {
                        if (bVar.a(e2.a(0))) {
                            e2.c();
                        }
                        e2.b();
                    } catch (Throwable th) {
                        e2.b();
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("Had two simultaneous puts for: " + a3);
                }
            }
        } finally {
            this.f3756d.b(a3);
        }
    }
}
