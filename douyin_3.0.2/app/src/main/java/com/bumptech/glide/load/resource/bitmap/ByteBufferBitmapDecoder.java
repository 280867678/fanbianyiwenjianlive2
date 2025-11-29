package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.resource.bitmap.j */
/* loaded from: classes.dex */
public class ByteBufferBitmapDecoder implements ResourceDecoder<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final Downsampler f12191a;

    public ByteBufferBitmapDecoder(Downsampler oVar) {
        this.f12191a = oVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo24532a(@NonNull ByteBuffer byteBuffer, @NonNull Options fVar) {
        return this.f12191a.m24651a(byteBuffer);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo24533a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull Options fVar) throws IOException {
        return this.f12191a.m24654a(ByteBufferUtil.m24248b(byteBuffer), i, i2, fVar);
    }
}
