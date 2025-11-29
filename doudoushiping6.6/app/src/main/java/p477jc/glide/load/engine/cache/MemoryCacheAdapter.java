package p477jc.glide.load.engine.cache;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.load.Key;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.load.engine.cache.MemoryCache;

/* renamed from: jc.glide.load.engine.cache.MemoryCacheAdapter */
/* loaded from: classes.dex */
public class MemoryCacheAdapter implements MemoryCache {
    private MemoryCache.ResourceRemovedListener listener;

    @Override // p477jc.glide.load.engine.cache.MemoryCache
    public void clearMemory() {
    }

    @Override // p477jc.glide.load.engine.cache.MemoryCache
    public long getCurrentSize() {
        return 0L;
    }

    @Override // p477jc.glide.load.engine.cache.MemoryCache
    public long getMaxSize() {
        return 0L;
    }

    @Override // p477jc.glide.load.engine.cache.MemoryCache
    @AbstractC0209ag
    public Resource<?> remove(@AbstractC0208af Key key) {
        return null;
    }

    @Override // p477jc.glide.load.engine.cache.MemoryCache
    public void setSizeMultiplier(float f) {
    }

    @Override // p477jc.glide.load.engine.cache.MemoryCache
    public void trimMemory(int i) {
    }

    @Override // p477jc.glide.load.engine.cache.MemoryCache
    @AbstractC0209ag
    public Resource<?> put(@AbstractC0208af Key key, @AbstractC0209ag Resource<?> resource) {
        if (resource == null) {
            return null;
        }
        this.listener.onResourceRemoved(resource);
        return null;
    }

    @Override // p477jc.glide.load.engine.cache.MemoryCache
    public void setResourceRemovedListener(@AbstractC0208af MemoryCache.ResourceRemovedListener resourceRemovedListener) {
        this.listener = resourceRemovedListener;
    }
}
