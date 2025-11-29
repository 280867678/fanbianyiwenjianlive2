package com.bumptech.glide.load.p280q.p281d;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.q.d.h */
/* loaded from: classes.dex */
public final class C3778h implements AbstractC3544l<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final C3774d f14565a = new C3774d();

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<Bitmap> mo13342b(ByteBuffer byteBuffer, int i, int i2, C3542j c3542j) {
        return this.f14565a.mo13342b(ImageDecoder.createSource(byteBuffer), i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(ByteBuffer byteBuffer, C3542j c3542j) {
        return true;
    }
}
