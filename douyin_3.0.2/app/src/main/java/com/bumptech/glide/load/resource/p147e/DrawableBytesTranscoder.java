package com.bumptech.glide.load.resource.p147e;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.load.resource.p146d.GifDrawable;

/* renamed from: com.bumptech.glide.load.resource.e.c */
/* loaded from: classes.dex */
public final class DrawableBytesTranscoder implements ResourceTranscoder<Drawable, byte[]> {

    /* renamed from: a */
    private final BitmapPool f12322a;

    /* renamed from: b */
    private final ResourceTranscoder<Bitmap, byte[]> f12323b;

    /* renamed from: c */
    private final ResourceTranscoder<GifDrawable, byte[]> f12324c;

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: a */
    private static Resource<GifDrawable> m24531a(@NonNull Resource<Drawable> uVar) {
        return uVar;
    }

    public DrawableBytesTranscoder(@NonNull BitmapPool eVar, @NonNull ResourceTranscoder<Bitmap, byte[]> eVar2, @NonNull ResourceTranscoder<GifDrawable, byte[]> eVar3) {
        this.f12322a = eVar;
        this.f12323b = eVar2;
        this.f12324c = eVar3;
    }

    @Override // com.bumptech.glide.load.resource.p147e.ResourceTranscoder
    @Nullable
    /* renamed from: a */
    public Resource<byte[]> mo24525a(@NonNull Resource<Drawable> uVar, @NonNull Options fVar) {
        Drawable d = uVar.mo24617d();
        if (d instanceof BitmapDrawable) {
            return this.f12323b.mo24525a(BitmapResource.m24687a(((BitmapDrawable) d).getBitmap(), this.f12322a), fVar);
        }
        if (d instanceof GifDrawable) {
            return this.f12324c.mo24525a(m24531a(uVar), fVar);
        }
        return null;
    }
}
