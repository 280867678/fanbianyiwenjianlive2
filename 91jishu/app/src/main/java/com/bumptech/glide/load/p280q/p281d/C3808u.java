package com.bumptech.glide.load.p280q.p281d;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.p295t.C3942a;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.q.d.u */
/* loaded from: classes.dex */
public final class C3808u implements AbstractC3544l<InputStream, Bitmap> {

    /* renamed from: a */
    private final C3774d f14618a = new C3774d();

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<Bitmap> mo13342b(InputStream inputStream, int i, int i2, C3542j c3542j) {
        return this.f14618a.mo13342b(ImageDecoder.createSource(C3942a.m12994b(inputStream)), i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(InputStream inputStream, C3542j c3542j) {
        return true;
    }
}
