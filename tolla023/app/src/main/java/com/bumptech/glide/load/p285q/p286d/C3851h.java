package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.q.d.h */
/* loaded from: classes.dex */
public final class C3851h implements AbstractC3617l<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final C3847d f14738a = new C3847d();

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<Bitmap> mo14253b(ByteBuffer byteBuffer, int i, int i2, C3615j c3615j) {
        return this.f14738a.mo14253b(ImageDecoder.createSource(byteBuffer), i, i2, c3615j);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(ByteBuffer byteBuffer, C3615j c3615j) {
        return true;
    }
}
