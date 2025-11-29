package com.bumptech.glide.load.p245b.p246a;

import android.graphics.Bitmap;

/* renamed from: com.bumptech.glide.load.b.a.f */
/* loaded from: classes.dex */
public class BitmapPoolAdapter implements BitmapPool {
    @Override // com.bumptech.glide.load.p245b.p246a.BitmapPool
    /* renamed from: a */
    public void mo11021a() {
    }

    @Override // com.bumptech.glide.load.p245b.p246a.BitmapPool
    /* renamed from: a */
    public void mo11020a(int i) {
    }

    @Override // com.bumptech.glide.load.p245b.p246a.BitmapPool
    /* renamed from: a */
    public void mo10640a(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // com.bumptech.glide.load.p245b.p246a.BitmapPool
    /* renamed from: a */
    public Bitmap mo11019a(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.bumptech.glide.load.p245b.p246a.BitmapPool
    /* renamed from: b */
    public Bitmap mo11015b(int i, int i2, Bitmap.Config config) {
        return mo11019a(i, i2, config);
    }
}
