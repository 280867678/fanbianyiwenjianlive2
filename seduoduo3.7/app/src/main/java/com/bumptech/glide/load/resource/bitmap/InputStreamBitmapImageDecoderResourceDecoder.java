package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class InputStreamBitmapImageDecoderResourceDecoder implements ResourceDecoder<InputStream, Bitmap> {

    /* renamed from: a */
    public final BitmapImageDecoderResourceDecoder f12011a = new BitmapImageDecoderResourceDecoder();

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo32371a(@NonNull InputStream inputStream, @NonNull Options options) throws IOException {
        return true;
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo32372a(@NonNull InputStream inputStream, int i, int i2, @NonNull Options options) throws IOException {
        return this.f12011a.mo32372a(ImageDecoder.createSource(ByteBufferUtil.m32112a(inputStream)), i, i2, options);
    }
}
