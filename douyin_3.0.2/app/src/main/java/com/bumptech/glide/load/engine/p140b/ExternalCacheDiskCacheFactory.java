package com.bumptech.glide.load.engine.p140b;

import android.content.Context;
import com.bumptech.glide.load.engine.p140b.DiskCache;
import com.bumptech.glide.load.engine.p140b.DiskLruCacheFactory;
import java.io.File;

@Deprecated
/* renamed from: com.bumptech.glide.load.engine.b.f */
/* loaded from: classes.dex */
public final class ExternalCacheDiskCacheFactory extends DiskLruCacheFactory {
    public ExternalCacheDiskCacheFactory(Context context) {
        this(context, DiskCache.AbstractC1856a.f11744b, DiskCache.AbstractC1856a.f11743a);
    }

    public ExternalCacheDiskCacheFactory(Context context, int i) {
        this(context, DiskCache.AbstractC1856a.f11744b, i);
    }

    public ExternalCacheDiskCacheFactory(final Context context, final String str, int i) {
        super(new DiskLruCacheFactory.AbstractC1863a() { // from class: com.bumptech.glide.load.engine.b.f.1
            @Override // com.bumptech.glide.load.engine.p140b.DiskLruCacheFactory.AbstractC1863a
            /* renamed from: a */
            public File mo25015a() {
                File externalCacheDir = context.getExternalCacheDir();
                if (externalCacheDir == null) {
                    return null;
                }
                String str2 = str;
                return str2 != null ? new File(externalCacheDir, str2) : externalCacheDir;
            }
        }, i);
    }
}
