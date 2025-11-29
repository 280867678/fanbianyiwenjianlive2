package com.bumptech.glide.load.engine.p147b;

import android.util.Log;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.engine.p147b.DiskCache;
import com.bumptech.glide.p138a.DiskLruCache;
import java.io.File;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.engine.b.e */
/* loaded from: classes.dex */
public class DiskLruCacheWrapper implements DiskCache {

    /* renamed from: a */
    private static final String f13500a = "DiskLruCacheWrapper";

    /* renamed from: b */
    private static final int f13501b = 1;

    /* renamed from: c */
    private static final int f13502c = 1;

    /* renamed from: d */
    private static DiskLruCacheWrapper f13503d;

    /* renamed from: f */
    private final File f13505f;

    /* renamed from: g */
    private final long f13506g;

    /* renamed from: i */
    private DiskLruCache f13508i;

    /* renamed from: h */
    private final DiskCacheWriteLocker f13507h = new DiskCacheWriteLocker();

    /* renamed from: e */
    private final C2156m f13504e = new C2156m();

    @Deprecated
    /* renamed from: a */
    public static synchronized DiskCache m28154a(File file, long j) {
        DiskLruCacheWrapper eVar;
        synchronized (DiskLruCacheWrapper.class) {
            if (f13503d == null) {
                f13503d = new DiskLruCacheWrapper(file, j);
            }
            eVar = f13503d;
        }
        return eVar;
    }

    /* renamed from: b */
    public static DiskCache m28151b(File file, long j) {
        return new DiskLruCacheWrapper(file, j);
    }

    @Deprecated
    protected DiskLruCacheWrapper(File file, long j) {
        this.f13505f = file;
        this.f13506g = j;
    }

    /* renamed from: b */
    private synchronized DiskLruCache m28153b() throws IOException {
        if (this.f13508i == null) {
            this.f13508i = DiskLruCache.m28728a(this.f13505f, 1, 1, this.f13506g);
        }
        return this.f13508i;
    }

    @Override // com.bumptech.glide.load.engine.p147b.DiskCache
    /* renamed from: a */
    public File mo28156a(AbstractC2119c cVar) {
        String a = this.f13504e.m28121a(cVar);
        if (Log.isLoggable(f13500a, 2)) {
            Log.v(f13500a, "Get: Obtained: " + a + " for for Key: " + cVar);
        }
        try {
            DiskLruCache.C2023d a2 = m28153b().m28724a(a);
            if (a2 != null) {
                return a2.m28676a(0);
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable(f13500a, 5)) {
                return null;
            }
            Log.w(f13500a, "Unable to get from disk cache", e);
            return null;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.bumptech.glide.load.engine.p147b.DiskCache
    /* renamed from: a */
    public void mo28155a(AbstractC2119c cVar, DiskCache.AbstractC2142b bVar) {
        DiskLruCache b;
        String a = this.f13504e.m28121a(cVar);
        this.f13507h.m28162a(a);
        try {
            if (Log.isLoggable(f13500a, 2)) {
                Log.v(f13500a, "Put: Obtained: " + a + " for for Key: " + cVar);
            }
            try {
                b = m28153b();
            } catch (IOException e) {
                if (Log.isLoggable(f13500a, 5)) {
                    Log.w(f13500a, "Unable to put to disk cache", e);
                }
            }
            if (b.m28724a(a) == null) {
                DiskLruCache.C2021b b2 = b.m28718b(a);
                if (b2 != null) {
                    try {
                        if (bVar.mo28075a(b2.m28695b(0))) {
                            b2.m28700a();
                        }
                        b2.m28693c();
                    } catch (Throwable th) {
                        b2.m28693c();
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("Had two simultaneous puts for: " + a);
                }
            }
        } finally {
            this.f13507h.m28161b(a);
        }
    }

    @Override // com.bumptech.glide.load.engine.p147b.DiskCache
    /* renamed from: b */
    public void mo28152b(AbstractC2119c cVar) {
        try {
            m28153b().m28715c(this.f13504e.m28121a(cVar));
        } catch (IOException e) {
            if (Log.isLoggable(f13500a, 5)) {
                Log.w(f13500a, "Unable to delete from disk cache", e);
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.p147b.DiskCache
    /* renamed from: a */
    public synchronized void mo28157a() {
        try {
            m28153b().m28709f();
        } catch (IOException e) {
            if (Log.isLoggable(f13500a, 5)) {
                Log.w(f13500a, "Unable to clear disk cache or disk cache cleared externally", e);
            }
        }
        m28150c();
    }

    /* renamed from: c */
    private synchronized void m28150c() {
        this.f13508i = null;
    }
}
