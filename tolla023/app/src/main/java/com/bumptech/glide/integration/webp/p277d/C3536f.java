package com.bumptech.glide.integration.webp.p277d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.integration.webp.d.f */
/* loaded from: classes.dex */
public class C3536f implements AbstractC3617l<InputStream, Bitmap> {

    /* renamed from: a */
    private final C3541j f14091a;

    /* renamed from: b */
    private final AbstractC3627b f14092b;

    public C3536f(C3541j c3541j, AbstractC3627b abstractC3627b) {
        this.f14091a = c3541j;
        this.f14092b = abstractC3627b;
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<Bitmap> mo14253b(InputStream inputStream, int i, int i2, C3615j c3615j) {
        return this.f14091a.m15017d(inputStream, i, i2, c3615j);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(InputStream inputStream, C3615j c3615j) {
        return this.f14091a.m15009l(inputStream, c3615j);
    }
}
