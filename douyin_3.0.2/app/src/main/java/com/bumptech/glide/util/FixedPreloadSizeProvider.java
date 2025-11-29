package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ListPreloader;

/* renamed from: com.bumptech.glide.util.f */
/* loaded from: classes.dex */
public class FixedPreloadSizeProvider<T> implements ListPreloader.AbstractC1749b<T> {

    /* renamed from: a */
    private final int[] f12609a;

    public FixedPreloadSizeProvider(int i, int i2) {
        this.f12609a = new int[]{i, i2};
    }

    @Override // com.bumptech.glide.ListPreloader.AbstractC1749b
    @Nullable
    /* renamed from: a */
    public int[] mo24159a(@NonNull T t, int i, int i2) {
        return this.f12609a;
    }
}
