package com.bumptech.glide.load.resource.p151b;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;

/* renamed from: com.bumptech.glide.load.resource.b.f */
/* loaded from: classes.dex */
public class UnitDrawableDecoder implements ResourceDecoder<Drawable, Drawable> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo27665a(@NonNull Drawable drawable, @NonNull Options fVar) {
        return true;
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Drawable> mo27666a(@NonNull Drawable drawable, int i, int i2, @NonNull Options fVar) {
        return NonOwnedDrawableResource.m27896a(drawable);
    }
}
