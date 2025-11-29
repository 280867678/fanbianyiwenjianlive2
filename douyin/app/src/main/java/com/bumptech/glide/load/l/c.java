package com.bumptech.glide.load.l;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.i;
import java.security.MessageDigest;

/* compiled from: UnitTransformation.java */
/* loaded from: classes.dex */
public final class c<T> implements i<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final i<?> f4025c = new c();

    private c() {
    }

    @NonNull
    public static <T> c<T> a() {
        return (c) f4025c;
    }

    @Override // com.bumptech.glide.load.i
    @NonNull
    public u<T> transform(@NonNull Context context, @NonNull u<T> uVar, int i, int i2) {
        return uVar;
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
    }
}
