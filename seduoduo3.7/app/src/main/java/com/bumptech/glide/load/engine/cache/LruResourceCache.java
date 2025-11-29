package com.bumptech.glide.load.engine.cache;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.util.LruCache;

/* loaded from: classes.dex */
public class LruResourceCache extends LruCache<Key, Resource<?>> implements MemoryCache {

    /* renamed from: e */
    public MemoryCache.ResourceRemovedListener f11755e;

    public LruResourceCache(long j) {
        super(j);
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    @SuppressLint({"InlinedApi"})
    public void trimMemory(int i) {
        if (i >= 40) {
            m32094a();
        } else if (i >= 20 || i == 15) {
            m32093a(m32087c() / 2);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    @Nullable
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Resource mo32729a(@NonNull Key key, @Nullable Resource resource) {
        return (Resource) super.m32088b((LruResourceCache) key, (Key) resource);
    }

    /* renamed from: b */
    public void mo32091a(@NonNull Key key, @Nullable Resource<?> resource) {
        MemoryCache.ResourceRemovedListener resourceRemovedListener = this.f11755e;
        if (resourceRemovedListener != null && resource != null) {
            resourceRemovedListener.mo32732a(resource);
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    @Nullable
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Resource mo32730a(@NonNull Key key) {
        return (Resource) super.m32086c(key);
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    /* renamed from: a */
    public void mo32728a(@NonNull MemoryCache.ResourceRemovedListener resourceRemovedListener) {
        this.f11755e = resourceRemovedListener;
    }

    /* renamed from: a */
    public int mo32089b(@Nullable Resource<?> resource) {
        if (resource == null) {
            return super.mo32089b(null);
        }
        return resource.getSize();
    }
}
