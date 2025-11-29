package com.bumptech.glide.integration.webp.p272d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.integration.webp.d.e */
/* loaded from: classes.dex */
public class C3462e implements AbstractC3544l<InputStream, Bitmap> {

    /* renamed from: a */
    private final C3458a f13917a;

    public C3462e(C3458a c3458a) {
        this.f13917a = c3458a;
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<Bitmap> mo13342b(InputStream inputStream, int i, int i2, C3542j c3542j) {
        return this.f13917a.m14138a(inputStream, i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(InputStream inputStream, C3542j c3542j) {
        return this.f13917a.m14136c(inputStream, c3542j);
    }
}
