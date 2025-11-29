package p477jc.glide.load.engine.cache;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.load.Key;
import p477jc.glide.load.engine.Resource;

/* renamed from: jc.glide.load.engine.cache.MemoryCache */
/* loaded from: classes.dex */
public interface MemoryCache {

    /* renamed from: jc.glide.load.engine.cache.MemoryCache$ResourceRemovedListener */
    /* loaded from: classes.dex */
    public interface ResourceRemovedListener {
        void onResourceRemoved(@AbstractC0208af Resource<?> resource);
    }

    void clearMemory();

    long getCurrentSize();

    long getMaxSize();

    @AbstractC0209ag
    Resource<?> put(@AbstractC0208af Key key, @AbstractC0209ag Resource<?> resource);

    @AbstractC0209ag
    Resource<?> remove(@AbstractC0208af Key key);

    void setResourceRemovedListener(@AbstractC0208af ResourceRemovedListener resourceRemovedListener);

    void setSizeMultiplier(float f);

    void trimMemory(int i);
}
