package com.facebook.imagepipeline.memory;

import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
interface PoolBackend<T> {
    @Nullable
    T get(int i);

    int getSize(T t);

    @Nullable
    T pop();

    void put(T t);
}
