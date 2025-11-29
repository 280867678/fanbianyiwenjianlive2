package com.bumptech.glide.load.engine.p140b;

import android.content.Context;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.p140b.DiskCache;
import com.bumptech.glide.load.engine.p140b.DiskLruCacheFactory;
import java.io.File;

/* renamed from: com.bumptech.glide.load.engine.b.g */
/* loaded from: classes.dex */
public final class ExternalPreferredCacheDiskCacheFactory extends DiskLruCacheFactory {
    public ExternalPreferredCacheDiskCacheFactory(Context context) {
        this(context, DiskCache.AbstractC1856a.f11744b, 262144000L);
    }

    public ExternalPreferredCacheDiskCacheFactory(Context context, long j) {
        this(context, DiskCache.AbstractC1856a.f11744b, j);
    }

    public ExternalPreferredCacheDiskCacheFactory(final Context context, final String str, long j) {
        super(new DiskLruCacheFactory.AbstractC1863a() { // from class: com.bumptech.glide.load.engine.b.g.1
            @Nullable
            /* renamed from: b */
            private File m25016b() {
                File cacheDir = context.getCacheDir();
                if (cacheDir == null) {
                    return null;
                }
                String str2 = str;
                return str2 != null ? new File(cacheDir, str2) : cacheDir;
            }

            @Override // com.bumptech.glide.load.engine.p140b.DiskLruCacheFactory.AbstractC1863a
            /* renamed from: a */
            public File mo25015a() {
                File externalCacheDir;
                File b = m25016b();
                if ((b != null && b.exists()) || (externalCacheDir = context.getExternalCacheDir()) == null || !externalCacheDir.canWrite()) {
                    return b;
                }
                String str2 = str;
                return str2 != null ? new File(externalCacheDir, str2) : externalCacheDir;
            }
        }, j);
    }
}
