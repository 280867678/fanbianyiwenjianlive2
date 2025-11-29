package com.bumptech.glide.load.engine.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.cache.MemoryCache;

/* loaded from: classes.dex */
public class MemoryCacheAdapter implements MemoryCache {

    /* renamed from: a */
    public MemoryCache.ResourceRemovedListener f11756a;

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    @Nullable
    /* renamed from: a */
    public Resource<?> mo32730a(@NonNull Key key) {
        return null;
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    @Nullable
    /* renamed from: a */
    public Resource<?> mo32729a(@NonNull Key key, @Nullable Resource<?> resource) {
        if (resource == null) {
            return null;
        }
        this.f11756a.mo32732a(resource);
        return null;
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    /* renamed from: a */
    public void mo32731a() {
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    /* renamed from: b */
    public long mo32727b() {
        return 0L;
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    /* renamed from: c */
    public long mo32726c() {
        return 0L;
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public void trimMemory(int i) {
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    /* renamed from: a */
    public void mo32728a(@NonNull MemoryCache.ResourceRemovedListener resourceRemovedListener) {
        this.f11756a = resourceRemovedListener;
    }
}
