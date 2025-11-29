package com.bumptech.glide.load.engine.p140b;

import android.util.Log;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.p140b.DiskCache;
import com.bumptech.glide.p131a.DiskLruCache;
import java.io.File;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.engine.b.e */
/* loaded from: classes.dex */
public class DiskLruCacheWrapper implements DiskCache {

    /* renamed from: a */
    private static final String f11756a = "DiskLruCacheWrapper";

    /* renamed from: b */
    private static final int f11757b = 1;

    /* renamed from: c */
    private static final int f11758c = 1;

    /* renamed from: d */
    private static DiskLruCacheWrapper f11759d;

    /* renamed from: f */
    private final File f11761f;

    /* renamed from: g */
    private final long f11762g;

    /* renamed from: i */
    private DiskLruCache f11764i;

    /* renamed from: h */
    private final DiskCacheWriteLocker f11763h = new DiskCacheWriteLocker();

    /* renamed from: e */
    private final C1871m f11760e = new C1871m();

    @Deprecated
    /* renamed from: a */
    public static synchronized DiskCache m25021a(File file, long j) {
        DiskLruCacheWrapper eVar;
        synchronized (DiskLruCacheWrapper.class) {
            if (f11759d == null) {
                f11759d = new DiskLruCacheWrapper(file, j);
            }
            eVar = f11759d;
        }
        return eVar;
    }

    /* renamed from: b */
    public static DiskCache m25018b(File file, long j) {
        return new DiskLruCacheWrapper(file, j);
    }

    @Deprecated
    protected DiskLruCacheWrapper(File file, long j) {
        this.f11761f = file;
        this.f11762g = j;
    }

    /* renamed from: b */
    private synchronized DiskLruCache m25020b() throws IOException {
        if (this.f11764i == null) {
            this.f11764i = DiskLruCache.m25595a(this.f11761f, 1, 1, this.f11762g);
        }
        return this.f11764i;
    }

    @Override // com.bumptech.glide.load.engine.p140b.DiskCache
    /* renamed from: a */
    public File mo25023a(Key cVar) {
        String a = this.f11760e.m24988a(cVar);
        if (Log.isLoggable(f11756a, 2)) {
            Log.v(f11756a, "Get: Obtained: " + a + " for for Key: " + cVar);
        }
        try {
            DiskLruCache.C1739d a2 = m25020b().m25591a(a);
            if (a2 != null) {
                return a2.m25543a(0);
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable(f11756a, 5)) {
                return null;
            }
            Log.w(f11756a, "Unable to get from disk cache", e);
            return null;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.bumptech.glide.load.engine.p140b.DiskCache
    /* renamed from: a */
    public void mo25022a(Key cVar, DiskCache.AbstractC1857b bVar) {
        DiskLruCache b;
        String a = this.f11760e.m24988a(cVar);
        this.f11763h.m25029a(a);
        try {
            if (Log.isLoggable(f11756a, 2)) {
                Log.v(f11756a, "Put: Obtained: " + a + " for for Key: " + cVar);
            }
            try {
                b = m25020b();
            } catch (IOException e) {
                if (Log.isLoggable(f11756a, 5)) {
                    Log.w(f11756a, "Unable to put to disk cache", e);
                }
            }
            if (b.m25591a(a) == null) {
                DiskLruCache.C1737b b2 = b.m25585b(a);
                if (b2 != null) {
                    try {
                        if (bVar.mo24942a(b2.m25562b(0))) {
                            b2.m25567a();
                        }
                        b2.m25560c();
                    } catch (Throwable th) {
                        b2.m25560c();
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("Had two simultaneous puts for: " + a);
                }
            }
        } finally {
            this.f11763h.m25028b(a);
        }
    }

    @Override // com.bumptech.glide.load.engine.p140b.DiskCache
    /* renamed from: b */
    public void mo25019b(Key cVar) {
        try {
            m25020b().m25582c(this.f11760e.m24988a(cVar));
        } catch (IOException e) {
            if (Log.isLoggable(f11756a, 5)) {
                Log.w(f11756a, "Unable to delete from disk cache", e);
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.p140b.DiskCache
    /* renamed from: a */
    public synchronized void mo25024a() {
        try {
            m25020b().m25576f();
        } catch (IOException e) {
            if (Log.isLoggable(f11756a, 5)) {
                Log.w(f11756a, "Unable to clear disk cache or disk cache cleared externally", e);
            }
        }
        m25017c();
    }

    /* renamed from: c */
    private synchronized void m25017c() {
        this.f11764i = null;
    }
}
