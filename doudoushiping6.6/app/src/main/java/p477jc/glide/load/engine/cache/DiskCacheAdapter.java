package p477jc.glide.load.engine.cache;

import java.io.File;
import p477jc.glide.load.Key;
import p477jc.glide.load.engine.cache.DiskCache;

/* renamed from: jc.glide.load.engine.cache.DiskCacheAdapter */
/* loaded from: classes.dex */
public class DiskCacheAdapter implements DiskCache {
    @Override // p477jc.glide.load.engine.cache.DiskCache
    public void clear() {
    }

    @Override // p477jc.glide.load.engine.cache.DiskCache
    public void delete(Key key) {
    }

    @Override // p477jc.glide.load.engine.cache.DiskCache
    public File get(Key key) {
        return null;
    }

    @Override // p477jc.glide.load.engine.cache.DiskCache
    public void put(Key key, DiskCache.Writer writer) {
    }

    /* renamed from: jc.glide.load.engine.cache.DiskCacheAdapter$Factory */
    /* loaded from: classes.dex */
    public static final class Factory implements DiskCache.Factory {
        @Override // p477jc.glide.load.engine.cache.DiskCache.Factory
        public DiskCache build() {
            return new DiskCacheAdapter();
        }
    }
}
