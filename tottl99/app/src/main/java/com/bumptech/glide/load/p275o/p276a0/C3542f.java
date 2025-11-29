package com.bumptech.glide.load.p275o.p276a0;

import android.graphics.Bitmap;

/* renamed from: com.bumptech.glide.load.o.a0.f */
/* loaded from: classes.dex */
public class C3542f implements AbstractC3541e {
    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3541e
    /* renamed from: a */
    public void mo13044a(int i) {
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3541e
    /* renamed from: b */
    public void mo13045b() {
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3541e
    /* renamed from: c */
    public void mo13046c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3541e
    /* renamed from: d */
    public Bitmap mo13047d(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3541e
    /* renamed from: e */
    public Bitmap mo13048e(int i, int i2, Bitmap.Config config) {
        return mo13047d(i, i2, config);
    }
}
