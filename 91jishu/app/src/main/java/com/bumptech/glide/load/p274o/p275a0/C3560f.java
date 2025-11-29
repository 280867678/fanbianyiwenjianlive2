package com.bumptech.glide.load.p274o.p275a0;

import android.graphics.Bitmap;

/* renamed from: com.bumptech.glide.load.o.a0.f */
/* loaded from: classes.dex */
public class C3560f implements AbstractC3559e {
    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3559e
    /* renamed from: a */
    public void mo13871a(int i) {
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3559e
    /* renamed from: b */
    public void mo13870b() {
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3559e
    /* renamed from: c */
    public void mo13458c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3559e
    /* renamed from: d */
    public Bitmap mo13869d(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3559e
    /* renamed from: e */
    public Bitmap mo13868e(int i, int i2, Bitmap.Config config) {
        return mo13869d(i, i2, config);
    }
}
