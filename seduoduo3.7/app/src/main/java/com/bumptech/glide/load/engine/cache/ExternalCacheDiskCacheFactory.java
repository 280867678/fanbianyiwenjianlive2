package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import com.bumptech.glide.load.engine.cache.DiskLruCacheFactory;
import java.io.File;

@Deprecated
/* loaded from: classes.dex */
public final class ExternalCacheDiskCacheFactory extends DiskLruCacheFactory {

    /* renamed from: com.bumptech.glide.load.engine.cache.ExternalCacheDiskCacheFactory$1 */
    /* loaded from: classes.dex */
    public class C28501 implements DiskLruCacheFactory.CacheDirectoryGetter {

        /* renamed from: a */
        public final /* synthetic */ Context f11749a;

        /* renamed from: b */
        public final /* synthetic */ String f11750b;

        @Override // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.CacheDirectoryGetter
        /* renamed from: a */
        public File mo32735a() {
            File externalCacheDir = this.f11749a.getExternalCacheDir();
            if (externalCacheDir == null) {
                return null;
            }
            String str = this.f11750b;
            return str != null ? new File(externalCacheDir, str) : externalCacheDir;
        }
    }
}
