package com.bumptech.glide.load.engine;

import android.support.annotation.AbstractC0208af;

/* loaded from: classes3.dex */
public interface Resource<Z> {
    @AbstractC0208af
    Z get();

    @AbstractC0208af
    Class<Z> getResourceClass();

    int getSize();

    void recycle();
}
