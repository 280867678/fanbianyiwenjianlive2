package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.resource.p144b.ResourceDrawableDecoder;

/* renamed from: com.bumptech.glide.load.resource.bitmap.aa */
/* loaded from: classes.dex */
public class ResourceBitmapDecoder implements ResourceDecoder<Uri, Bitmap> {

    /* renamed from: a */
    private final ResourceDrawableDecoder f12140a;

    /* renamed from: b */
    private final BitmapPool f12141b;

    public ResourceBitmapDecoder(ResourceDrawableDecoder eVar, BitmapPool eVar2) {
        this.f12140a = eVar;
        this.f12141b = eVar2;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo24532a(@NonNull Uri uri, @NonNull Options fVar) {
        return "android.resource".equals(uri.getScheme());
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo24533a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        Resource<Drawable> a = this.f12140a.mo24533a(uri, i, i2, fVar);
        if (a == null) {
            return null;
        }
        return DrawableToBitmapConverter.m24642a(this.f12141b, a.mo24617d(), i, i2);
    }
}
