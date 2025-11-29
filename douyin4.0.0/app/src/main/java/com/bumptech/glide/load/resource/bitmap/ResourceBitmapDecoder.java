package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.resource.p151b.ResourceDrawableDecoder;

/* renamed from: com.bumptech.glide.load.resource.bitmap.aa */
/* loaded from: classes.dex */
public class ResourceBitmapDecoder implements ResourceDecoder<Uri, Bitmap> {

    /* renamed from: a */
    private final ResourceDrawableDecoder f13884a;

    /* renamed from: b */
    private final BitmapPool f13885b;

    public ResourceBitmapDecoder(ResourceDrawableDecoder eVar, BitmapPool eVar2) {
        this.f13884a = eVar;
        this.f13885b = eVar2;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo27665a(@NonNull Uri uri, @NonNull Options fVar) {
        return "android.resource".equals(uri.getScheme());
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo27666a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        Resource<Drawable> a = this.f13884a.mo27666a(uri, i, i2, fVar);
        if (a == null) {
            return null;
        }
        return DrawableToBitmapConverter.m27775a(this.f13885b, a.mo27750d(), i, i2);
    }
}
