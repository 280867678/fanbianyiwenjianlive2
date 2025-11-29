package com.bumptech.glide.load.p245b.p247b;

import android.util.Log;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.p245b.p247b.DiskCache;
import com.bumptech.glide.p233a.C2688a;
import java.io.File;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.b.b.e */
/* loaded from: classes.dex */
public class DiskLruCacheWrapper implements DiskCache {

    /* renamed from: b */
    private final File f13827b;

    /* renamed from: c */
    private final long f13828c;

    /* renamed from: e */
    private C2688a f13830e;

    /* renamed from: d */
    private final DiskCacheWriteLocker f13829d = new DiskCacheWriteLocker();

    /* renamed from: a */
    private final SafeKeyGenerator f13826a = new SafeKeyGenerator();

    /* renamed from: a */
    public static DiskCache m10979a(File file, long j) {
        return new DiskLruCacheWrapper(file, j);
    }

    @Deprecated
    protected DiskLruCacheWrapper(File file, long j) {
        this.f13827b = file;
        this.f13828c = j;
    }

    /* renamed from: a */
    private synchronized C2688a m10982a() throws IOException {
        if (this.f13830e == null) {
            this.f13830e = C2688a.m11570a(this.f13827b, 1, 1, this.f13828c);
        }
        return this.f13830e;
    }

    @Override // com.bumptech.glide.load.p245b.p247b.DiskCache
    /* renamed from: a */
    public File mo10981a(Key gVar) {
        String a = this.f13826a.m10960a(gVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + a + " for for Key: " + gVar);
        }
        try {
            C2688a.C2693d a2 = m10982a().m11568a(a);
            if (a2 != null) {
                return a2.m11531a(0);
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.bumptech.glide.load.p245b.p247b.DiskCache
    /* renamed from: a */
    public void mo10980a(Key gVar, DiskCache.AbstractC2762b bVar) {
        C2688a a;
        String a2 = this.f13826a.m10960a(gVar);
        this.f13829d.m10987a(a2);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + a2 + " for for Key: " + gVar);
            }
            try {
                a = m10982a();
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            if (a.m11568a(a2) == null) {
                C2688a.C2691b b = a.m11564b(a2);
                if (b != null) {
                    try {
                        if (bVar.mo10945a(b.m11550a(0))) {
                            b.m11551a();
                        }
                        b.m11546c();
                    } catch (Throwable th) {
                        b.m11546c();
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("Had two simultaneous puts for: " + a2);
                }
            }
        } finally {
            this.f13829d.m10986b(a2);
        }
    }
}
