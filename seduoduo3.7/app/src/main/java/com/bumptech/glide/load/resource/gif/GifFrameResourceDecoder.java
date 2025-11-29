package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;

/* loaded from: classes.dex */
public final class GifFrameResourceDecoder implements ResourceDecoder<GifDecoder, Bitmap> {

    /* renamed from: a */
    public final BitmapPool f12102a;

    public GifFrameResourceDecoder(BitmapPool bitmapPool) {
        this.f12102a = bitmapPool;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo32371a(@NonNull GifDecoder gifDecoder, @NonNull Options options) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo32372a(@NonNull GifDecoder gifDecoder, int i, int i2, @NonNull Options options) {
        return BitmapResource.m32576a(gifDecoder.mo33055a(), this.f12102a);
    }
}
