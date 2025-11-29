package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class ByteBufferBitmapDecoder implements ResourceDecoder<ByteBuffer, Bitmap> {

    /* renamed from: a */
    public final Downsampler f11949a;

    public ByteBufferBitmapDecoder(Downsampler downsampler) {
        this.f11949a = downsampler;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo32371a(@NonNull ByteBuffer byteBuffer, @NonNull Options options) {
        return this.f11949a.m32535a(byteBuffer);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo32372a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull Options options) throws IOException {
        return this.f11949a.m32538a(ByteBufferUtil.m32108c(byteBuffer), i, i2, options);
    }
}
