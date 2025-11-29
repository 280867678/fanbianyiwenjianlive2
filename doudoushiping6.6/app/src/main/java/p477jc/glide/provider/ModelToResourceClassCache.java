package p477jc.glide.provider;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.util.ArrayMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p477jc.glide.util.MultiClassKey;

/* renamed from: jc.glide.provider.ModelToResourceClassCache */
/* loaded from: classes.dex */
public class ModelToResourceClassCache {
    private final AtomicReference<MultiClassKey> resourceClassKeyRef = new AtomicReference<>();
    private final ArrayMap<MultiClassKey, List<Class<?>>> registeredResourceClassCache = new ArrayMap<>();

    @AbstractC0209ag
    public List<Class<?>> get(@AbstractC0208af Class<?> cls, @AbstractC0208af Class<?> cls2) {
        List<Class<?>> list;
        MultiClassKey andSet = this.resourceClassKeyRef.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey(cls, cls2);
        } else {
            andSet.set(cls, cls2);
        }
        synchronized (this.registeredResourceClassCache) {
            list = this.registeredResourceClassCache.get(andSet);
        }
        this.resourceClassKeyRef.set(andSet);
        return list;
    }

    public void put(@AbstractC0208af Class<?> cls, @AbstractC0208af Class<?> cls2, @AbstractC0208af List<Class<?>> list) {
        synchronized (this.registeredResourceClassCache) {
            this.registeredResourceClassCache.put(new MultiClassKey(cls, cls2), list);
        }
    }

    public void clear() {
        synchronized (this.registeredResourceClassCache) {
            this.registeredResourceClassCache.clear();
        }
    }
}
