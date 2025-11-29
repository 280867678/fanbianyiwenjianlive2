package com.bumptech.glide.integration.webp.p277d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.integration.webp.d.e */
/* loaded from: classes.dex */
public class C3535e implements AbstractC3617l<InputStream, Bitmap> {

    /* renamed from: a */
    private final C3531a f14090a;

    public C3535e(C3531a c3531a) {
        this.f14090a = c3531a;
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<Bitmap> mo14253b(InputStream inputStream, int i, int i2, C3615j c3615j) {
        return this.f14090a.m15049a(inputStream, i, i2, c3615j);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(InputStream inputStream, C3615j c3615j) {
        return this.f14090a.m15047c(inputStream, c3615j);
    }
}
