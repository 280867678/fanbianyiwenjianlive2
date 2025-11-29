package com.bumptech.glide.load.p281q.p282d;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.q.d.h */
/* loaded from: classes.dex */
public final class C3760h implements AbstractC3526l<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final C3756d f14559a = new C3756d();

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<Bitmap> mo6925b(ByteBuffer byteBuffer, int i, int i2, C3524j c3524j) {
        return this.f14559a.mo6925b(ImageDecoder.createSource(byteBuffer), i, i2, c3524j);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(ByteBuffer byteBuffer, C3524j c3524j) {
        return true;
    }
}
