package com.bumptech.glide.load.engine.p147b;

import android.content.Context;
import com.bumptech.glide.load.engine.p147b.DiskCache;
import com.bumptech.glide.load.engine.p147b.DiskLruCacheFactory;
import java.io.File;

@Deprecated
/* renamed from: com.bumptech.glide.load.engine.b.f */
/* loaded from: classes.dex */
public final class ExternalCacheDiskCacheFactory extends DiskLruCacheFactory {
    public ExternalCacheDiskCacheFactory(Context context) {
        this(context, DiskCache.AbstractC2141a.f13488b, DiskCache.AbstractC2141a.f13487a);
    }

    public ExternalCacheDiskCacheFactory(Context context, int i) {
        this(context, DiskCache.AbstractC2141a.f13488b, i);
    }

    public ExternalCacheDiskCacheFactory(final Context context, final String str, int i) {
        super(new DiskLruCacheFactory.AbstractC2148a() { // from class: com.bumptech.glide.load.engine.b.f.1
            @Override // com.bumptech.glide.load.engine.p147b.DiskLruCacheFactory.AbstractC2148a
            /* renamed from: a */
            public File mo28148a() {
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
