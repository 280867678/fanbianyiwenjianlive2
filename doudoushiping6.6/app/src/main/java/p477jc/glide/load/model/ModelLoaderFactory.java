package p477jc.glide.load.model;

import android.support.annotation.AbstractC0208af;

/* renamed from: jc.glide.load.model.ModelLoaderFactory */
/* loaded from: classes.dex */
public interface ModelLoaderFactory<T, Y> {
    @AbstractC0208af
    ModelLoader<T, Y> build(@AbstractC0208af MultiModelLoaderFactory multiModelLoaderFactory);

    void teardown();
}
