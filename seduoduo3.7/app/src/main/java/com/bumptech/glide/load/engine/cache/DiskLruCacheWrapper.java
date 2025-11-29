package com.bumptech.glide.load.engine.cache;

import android.util.Log;
import com.bumptech.glide.disklrucache.DiskLruCache;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.cache.DiskCache;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public class DiskLruCacheWrapper implements DiskCache {

    /* renamed from: b */
    public final File f11745b;

    /* renamed from: c */
    public final long f11746c;

    /* renamed from: e */
    public DiskLruCache f11748e;

    /* renamed from: d */
    public final DiskCacheWriteLocker f11747d = new DiskCacheWriteLocker();

    /* renamed from: a */
    public final SafeKeyGenerator f11744a = new SafeKeyGenerator();

    @Deprecated
    public DiskLruCacheWrapper(File file, long j) {
        this.f11745b = file;
        this.f11746c = j;
    }

    /* renamed from: a */
    public static DiskCache m32737a(File file, long j) {
        return new DiskLruCacheWrapper(file, j);
    }

    /* renamed from: a */
    public final synchronized DiskLruCache m32740a() throws IOException {
        if (this.f11748e == null) {
            this.f11748e = DiskLruCache.m33124a(this.f11745b, 1, 1, this.f11746c);
        }
        return this.f11748e;
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    /* renamed from: a */
    public File mo32739a(Key key) {
        String b = this.f11744a.m32715b(key);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + b + " for for Key: " + key);
        }
        try {
            DiskLruCache.Value e = m32740a().m33110e(b);
            if (e != null) {
                return e.m33084a(0);
            }
            return null;
        } catch (IOException e2) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e2);
            return null;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    /* renamed from: a */
    public void mo32738a(Key key, DiskCache.Writer writer) {
        DiskLruCache a;
        String b = this.f11744a.m32715b(key);
        this.f11747d.m32744a(b);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + b + " for for Key: " + key);
            }
            try {
                a = m32740a();
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            if (a.m33110e(b) == null) {
                DiskLruCache.Editor a2 = a.m33121a(b);
                if (a2 != null) {
                    try {
                        if (writer.mo32745a(a2.m33103a(0))) {
                            a2.m33099c();
                        }
                        a2.m33101b();
                    } catch (Throwable th) {
                        a2.m33101b();
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("Had two simultaneous puts for: " + b);
                }
            }
        } finally {
            this.f11747d.m32743b(b);
        }
    }
}
