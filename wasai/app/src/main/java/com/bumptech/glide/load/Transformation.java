package com.bumptech.glide.load;

import android.content.Context;
import com.bumptech.glide.load.p245b.Resource;

/* renamed from: com.bumptech.glide.load.m */
/* loaded from: classes.dex */
public interface Transformation<T> extends Key {
    Resource<T> transform(Context context, Resource<T> vVar, int i, int i2);
}
