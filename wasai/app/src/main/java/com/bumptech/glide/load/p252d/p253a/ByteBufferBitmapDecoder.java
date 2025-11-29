package com.bumptech.glide.load.p252d.p253a;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.p241g.ByteBufferUtil;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.d.a.f */
/* loaded from: classes.dex */
public class ByteBufferBitmapDecoder implements ResourceDecoder<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final Downsampler f14202a;

    public ByteBufferBitmapDecoder(Downsampler lVar) {
        this.f14202a = lVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10474a(ByteBuffer byteBuffer, Options jVar) {
        return this.f14202a.m10649a(byteBuffer);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo10475a(ByteBuffer byteBuffer, int i, int i2, Options jVar) throws IOException {
        return this.f14202a.m10655a(ByteBufferUtil.m11257b(byteBuffer), i, i2, jVar);
    }
}
