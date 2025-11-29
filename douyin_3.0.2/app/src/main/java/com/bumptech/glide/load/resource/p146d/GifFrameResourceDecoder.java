package com.bumptech.glide.load.resource.p146d;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;

/* renamed from: com.bumptech.glide.load.resource.d.h */
/* loaded from: classes.dex */
public final class GifFrameResourceDecoder implements ResourceDecoder<GifDecoder, Bitmap> {

    /* renamed from: a */
    private final BitmapPool f12312a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo24532a(@NonNull GifDecoder gifDecoder, @NonNull Options fVar) {
        return true;
    }

    public GifFrameResourceDecoder(BitmapPool eVar) {
        this.f12312a = eVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo24533a(@NonNull GifDecoder gifDecoder, int i, int i2, @NonNull Options fVar) {
        return BitmapResource.m24687a(gifDecoder.mo25373n(), this.f12312a);
    }
}
