package com.bumptech.glide.load.model;

import android.support.annotation.AbstractC0208af;

/* loaded from: classes3.dex */
public interface ModelLoaderFactory<T, Y> {
    @AbstractC0208af
    ModelLoader<T, Y> build(@AbstractC0208af MultiModelLoaderFactory multiModelLoaderFactory);

    void teardown();
}
