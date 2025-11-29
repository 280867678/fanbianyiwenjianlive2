package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.p300t.C4015a;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.q.d.u */
/* loaded from: classes.dex */
public final class C3881u implements AbstractC3617l<InputStream, Bitmap> {

    /* renamed from: a */
    private final C3847d f14791a = new C3847d();

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<Bitmap> mo14253b(InputStream inputStream, int i, int i2, C3615j c3615j) {
        return this.f14791a.mo14253b(ImageDecoder.createSource(C4015a.m13905b(inputStream)), i, i2, c3615j);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(InputStream inputStream, C3615j c3615j) {
        return true;
    }
}
