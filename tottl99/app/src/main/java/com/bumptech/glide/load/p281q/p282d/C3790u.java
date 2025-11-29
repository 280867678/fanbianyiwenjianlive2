package com.bumptech.glide.load.p281q.p282d;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.p296t.C3924a;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.q.d.u */
/* loaded from: classes.dex */
public final class C3790u implements AbstractC3526l<InputStream, Bitmap> {

    /* renamed from: a */
    private final C3756d f14612a = new C3756d();

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<Bitmap> mo6925b(InputStream inputStream, int i, int i2, C3524j c3524j) {
        return this.f14612a.mo6925b(ImageDecoder.createSource(C3924a.m17406b(inputStream)), i, i2, c3524j);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(InputStream inputStream, C3524j c3524j) {
        return true;
    }
}
