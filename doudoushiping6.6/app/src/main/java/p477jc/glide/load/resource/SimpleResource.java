package p477jc.glide.load.resource;

import android.support.annotation.AbstractC0208af;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.util.Preconditions;

/* renamed from: jc.glide.load.resource.SimpleResource */
/* loaded from: classes.dex */
public class SimpleResource<T> implements Resource<T> {
    protected final T data;

    @Override // p477jc.glide.load.engine.Resource
    public final int getSize() {
        return 1;
    }

    @Override // p477jc.glide.load.engine.Resource
    public void recycle() {
    }

    public SimpleResource(@AbstractC0208af T t) {
        this.data = (T) Preconditions.checkNotNull(t);
    }

    @Override // p477jc.glide.load.engine.Resource
    @AbstractC0208af
    public Class<T> getResourceClass() {
        return (Class<T>) this.data.getClass();
    }

    @Override // p477jc.glide.load.engine.Resource
    @AbstractC0208af
    public final T get() {
        return this.data;
    }
}
