package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ListPreloader;

/* renamed from: com.bumptech.glide.util.f */
/* loaded from: classes.dex */
public class FixedPreloadSizeProvider<T> implements ListPreloader.AbstractC2033b<T> {

    /* renamed from: a */
    private final int[] f14353a;

    public FixedPreloadSizeProvider(int i, int i2) {
        this.f14353a = new int[]{i, i2};
    }

    @Override // com.bumptech.glide.ListPreloader.AbstractC2033b
    @Nullable
    /* renamed from: a */
    public int[] mo27292a(@NonNull T t, int i, int i2) {
        return this.f14353a;
    }
}
