package p477jc.glide.load.engine.cache;

import android.annotation.SuppressLint;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.load.Key;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.load.engine.cache.MemoryCache;
import p477jc.glide.util.LruCache;

/* renamed from: jc.glide.load.engine.cache.LruResourceCache */
/* loaded from: classes.dex */
public class LruResourceCache extends LruCache<Key, Resource<?>> implements MemoryCache {
    private MemoryCache.ResourceRemovedListener listener;

    @Override // p477jc.glide.load.engine.cache.MemoryCache
    @AbstractC0209ag
    public /* bridge */ /* synthetic */ Resource put(@AbstractC0208af Key key, @AbstractC0209ag Resource resource) {
        return (Resource) super.put((LruResourceCache) key, (Key) resource);
    }

    @Override // p477jc.glide.load.engine.cache.MemoryCache
    @AbstractC0209ag
    public /* bridge */ /* synthetic */ Resource remove(@AbstractC0208af Key key) {
        return (Resource) super.remove((LruResourceCache) key);
    }

    public LruResourceCache(long j) {
        super(j);
    }

    @Override // p477jc.glide.load.engine.cache.MemoryCache
    public void setResourceRemovedListener(@AbstractC0208af MemoryCache.ResourceRemovedListener resourceRemovedListener) {
        this.listener = resourceRemovedListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onItemEvicted(@AbstractC0208af Key key, @AbstractC0209ag Resource<?> resource) {
        MemoryCache.ResourceRemovedListener resourceRemovedListener = this.listener;
        if (resourceRemovedListener != null && resource != null) {
            resourceRemovedListener.onResourceRemoved(resource);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getSize(@AbstractC0209ag Resource<?> resource) {
        if (resource == null) {
            return super.getSize((LruResourceCache) null);
        }
        return resource.getSize();
    }

    @Override // p477jc.glide.load.engine.cache.MemoryCache
    @SuppressLint({"InlinedApi"})
    public void trimMemory(int i) {
        if (i >= 40) {
            clearMemory();
        } else if (i >= 20 || i == 15) {
            trimToSize(getMaxSize() / 2);
        }
    }
}
