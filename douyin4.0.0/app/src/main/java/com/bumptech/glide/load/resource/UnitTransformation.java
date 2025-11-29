package com.bumptech.glide.load.resource;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.c */
/* loaded from: classes.dex */
public final class UnitTransformation<T> implements Transformation<T> {

    /* renamed from: c */
    private static final Transformation<?> f14001c = new UnitTransformation();

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    public Resource<T> transform(@NonNull Context context, @NonNull Resource<T> uVar, int i, int i2) {
        return uVar;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
    }

    @NonNull
    /* renamed from: a */
    public static <T> UnitTransformation<T> m27743a() {
        return (UnitTransformation) f14001c;
    }

    private UnitTransformation() {
    }
}
