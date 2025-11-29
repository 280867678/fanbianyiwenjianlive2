package com.bumptech.glide.integration.webp.p272d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.integration.webp.d.f */
/* loaded from: classes.dex */
public class C3463f implements AbstractC3544l<InputStream, Bitmap> {

    /* renamed from: a */
    private final C3468j f13918a;

    /* renamed from: b */
    private final AbstractC3554b f13919b;

    public C3463f(C3468j c3468j, AbstractC3554b abstractC3554b) {
        this.f13918a = c3468j;
        this.f13919b = abstractC3554b;
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<Bitmap> mo13342b(InputStream inputStream, int i, int i2, C3542j c3542j) {
        return this.f13918a.m14106d(inputStream, i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(InputStream inputStream, C3542j c3542j) {
        return this.f13918a.m14098l(inputStream, c3542j);
    }
}
