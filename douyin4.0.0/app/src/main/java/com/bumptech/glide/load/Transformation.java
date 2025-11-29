package com.bumptech.glide.load;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.Resource;

/* renamed from: com.bumptech.glide.load.i */
/* loaded from: classes.dex */
public interface Transformation<T> extends AbstractC2119c {
    @NonNull
    Resource<T> transform(@NonNull Context context, @NonNull Resource<T> uVar, int i, int i2);
}
