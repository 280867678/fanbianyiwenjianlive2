package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.f;

/* compiled from: FixedPreloadSizeProvider.java */
/* loaded from: classes.dex */
public class f<T> implements f.b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final int[] f4235a;

    public f(int i, int i2) {
        this.f4235a = new int[]{i, i2};
    }

    @Override // com.bumptech.glide.f.b
    @Nullable
    public int[] a(@NonNull T t, int i, int i2) {
        return this.f4235a;
    }
}
