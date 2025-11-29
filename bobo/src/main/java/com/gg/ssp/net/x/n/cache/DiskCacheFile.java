package com.gg.ssp.net.x.n.cache;

import com.gg.ssp.net.x.a.b.d;
import com.gg.ssp.net.x.a.b.i;
import java.io.Closeable;
import java.io.File;

public final class DiskCacheFile extends File implements Closeable {
    private final DiskCacheEntity cacheEntity;
    private final i lock;

    DiskCacheFile(String str, DiskCacheEntity diskCacheEntity, i iVar) {
        super(str);
        this.cacheEntity = diskCacheEntity;
        this.lock = iVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        d.a(this.lock);
    }

    public DiskCacheFile commit() {
        return getDiskCache().commitDiskCacheFile(this);
    }

    public LruDiskCache getDiskCache() {
        return LruDiskCache.getDiskCache(getParentFile().getName());
    }

    public DiskCacheEntity getCacheEntity() {
        return this.cacheEntity;
    }

    /* access modifiers changed from: protected */
    @Override // java.lang.Object
    public void finalize() {
        super.finalize();
        close();
    }
}
