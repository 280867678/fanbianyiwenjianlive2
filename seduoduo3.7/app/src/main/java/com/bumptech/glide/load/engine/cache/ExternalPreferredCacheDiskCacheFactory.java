package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.cache.DiskLruCacheFactory;
import java.io.File;

/* loaded from: classes.dex */
public final class ExternalPreferredCacheDiskCacheFactory extends DiskLruCacheFactory {

    /* renamed from: com.bumptech.glide.load.engine.cache.ExternalPreferredCacheDiskCacheFactory$1 */
    /* loaded from: classes.dex */
    public class C28511 implements DiskLruCacheFactory.CacheDirectoryGetter {

        /* renamed from: a */
        public final /* synthetic */ Context f11751a;

        /* renamed from: b */
        public final /* synthetic */ String f11752b;

        @Override // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.CacheDirectoryGetter
        /* renamed from: a */
        public File mo32735a() {
            File externalCacheDir;
            File b = m32736b();
            if ((b != null && b.exists()) || (externalCacheDir = this.f11751a.getExternalCacheDir()) == null || !externalCacheDir.canWrite()) {
                return b;
            }
            String str = this.f11752b;
            return str != null ? new File(externalCacheDir, str) : externalCacheDir;
        }

        @Nullable
        /* renamed from: b */
        public final File m32736b() {
            File cacheDir = this.f11751a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            String str = this.f11752b;
            return str != null ? new File(cacheDir, str) : cacheDir;
        }
    }
}
