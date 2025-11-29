package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.engine.cache.DiskCache;
import java.io.File;

/* loaded from: classes.dex */
public class DiskLruCacheFactory implements DiskCache.Factory {

    /* renamed from: a */
    public final long f11739a;

    /* renamed from: b */
    public final CacheDirectoryGetter f11740b;

    /* renamed from: com.bumptech.glide.load.engine.cache.DiskLruCacheFactory$1 */
    /* loaded from: classes.dex */
    public class C28481 implements CacheDirectoryGetter {

        /* renamed from: a */
        public final /* synthetic */ String f11741a;

        @Override // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.CacheDirectoryGetter
        /* renamed from: a */
        public File mo32735a() {
            return new File(this.f11741a);
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.cache.DiskLruCacheFactory$2 */
    /* loaded from: classes.dex */
    public class C28492 implements CacheDirectoryGetter {

        /* renamed from: a */
        public final /* synthetic */ String f11742a;

        /* renamed from: b */
        public final /* synthetic */ String f11743b;

        @Override // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.CacheDirectoryGetter
        /* renamed from: a */
        public File mo32735a() {
            return new File(this.f11742a, this.f11743b);
        }
    }

    /* loaded from: classes.dex */
    public interface CacheDirectoryGetter {
        /* renamed from: a */
        File mo32735a();
    }

    public DiskLruCacheFactory(CacheDirectoryGetter cacheDirectoryGetter, long j) {
        this.f11739a = j;
        this.f11740b = cacheDirectoryGetter;
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache.Factory
    public DiskCache build() {
        File a = this.f11740b.mo32735a();
        if (a == null) {
            return null;
        }
        if (a.isDirectory() || a.mkdirs()) {
            return DiskLruCacheWrapper.m32737a(a, this.f11739a);
        }
        return null;
    }
}
