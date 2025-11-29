package p477jc.glide.load.engine;

import android.support.annotation.AbstractC0208af;

/* renamed from: jc.glide.load.engine.Resource */
/* loaded from: classes.dex */
public interface Resource<Z> {
    @AbstractC0208af
    Z get();

    @AbstractC0208af
    Class<Z> getResourceClass();

    int getSize();

    void recycle();
}
