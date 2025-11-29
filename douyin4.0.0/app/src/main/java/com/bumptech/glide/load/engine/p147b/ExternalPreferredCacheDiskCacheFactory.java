package com.bumptech.glide.load.engine.p147b;

import android.content.Context;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.p147b.DiskCache;
import com.bumptech.glide.load.engine.p147b.DiskLruCacheFactory;
import java.io.File;

/* renamed from: com.bumptech.glide.load.engine.b.g */
/* loaded from: classes.dex */
public final class ExternalPreferredCacheDiskCacheFactory extends DiskLruCacheFactory {
    public ExternalPreferredCacheDiskCacheFactory(Context context) {
        this(context, DiskCache.AbstractC2141a.f13488b, 262144000L);
    }

    public ExternalPreferredCacheDiskCacheFactory(Context context, long j) {
        this(context, DiskCache.AbstractC2141a.f13488b, j);
    }

    public ExternalPreferredCacheDiskCacheFactory(final Context context, final String str, long j) {
        super(new DiskLruCacheFactory.AbstractC2148a() { // from class: com.bumptech.glide.load.engine.b.g.1
            @Nullable
            /* renamed from: b */
            private File m28149b() {
                File cacheDir = context.getCacheDir();
                if (cacheDir == null) {
                    return null;
                }
                String str2 = str;
                return str2 != null ? new File(cacheDir, str2) : cacheDir;
            }

            @Override // com.bumptech.glide.load.engine.p147b.DiskLruCacheFactory.AbstractC2148a
            /* renamed from: a */
            public File mo28148a() {
                File externalCacheDir;
                File b = m28149b();
                if ((b != null && b.exists()) || (externalCacheDir = context.getExternalCacheDir()) == null || !externalCacheDir.canWrite()) {
                    return b;
                }
                String str2 = str;
                return str2 != null ? new File(externalCacheDir, str2) : externalCacheDir;
            }
        }, j);
    }
}
