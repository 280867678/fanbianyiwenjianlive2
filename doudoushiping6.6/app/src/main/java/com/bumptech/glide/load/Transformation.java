package com.bumptech.glide.load;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.engine.Resource;

/* loaded from: classes3.dex */
public interface Transformation<T> extends Key {
    @AbstractC0208af
    Resource<T> transform(@AbstractC0208af Context context, @AbstractC0208af Resource<T> resource, int i, int i2);
}
