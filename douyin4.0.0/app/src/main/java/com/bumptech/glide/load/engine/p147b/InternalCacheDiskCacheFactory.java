package com.bumptech.glide.load.engine.p147b;

import android.content.Context;
import com.bumptech.glide.load.engine.p147b.DiskCache;
import com.bumptech.glide.load.engine.p147b.DiskLruCacheFactory;
import java.io.File;

/* renamed from: com.bumptech.glide.load.engine.b.h */
/* loaded from: classes.dex */
public final class InternalCacheDiskCacheFactory extends DiskLruCacheFactory {
    public InternalCacheDiskCacheFactory(Context context) {
        this(context, DiskCache.AbstractC2141a.f13488b, 262144000L);
    }

    public InternalCacheDiskCacheFactory(Context context, long j) {
        this(context, DiskCache.AbstractC2141a.f13488b, j);
    }

    public InternalCacheDiskCacheFactory(final Context context, final String str, long j) {
        super(new DiskLruCacheFactory.AbstractC2148a() { // from class: com.bumptech.glide.load.engine.b.h.1
            @Override // com.bumptech.glide.load.engine.p147b.DiskLruCacheFactory.AbstractC2148a
            /* renamed from: a */
            public File mo28148a() {
                File cacheDir = context.getCacheDir();
                if (cacheDir == null) {
                    return null;
                }
                String str2 = str;
                return str2 != null ? new File(cacheDir, str2) : cacheDir;
            }
        }, j);
    }
}
