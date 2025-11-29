package com.bumptech.glide.load.engine.p139a;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* renamed from: com.bumptech.glide.load.engine.a.f */
/* loaded from: classes.dex */
public class BitmapPoolAdapter implements BitmapPool {
    @Override // com.bumptech.glide.load.engine.p139a.BitmapPool
    /* renamed from: a */
    public long mo25074a() {
        return 0L;
    }

    @Override // com.bumptech.glide.load.engine.p139a.BitmapPool
    /* renamed from: a */
    public void mo25073a(float f) {
    }

    @Override // com.bumptech.glide.load.engine.p139a.BitmapPool
    /* renamed from: a */
    public void mo25072a(int i) {
    }

    @Override // com.bumptech.glide.load.engine.p139a.BitmapPool
    /* renamed from: b */
    public void mo25068b() {
    }

    @Override // com.bumptech.glide.load.engine.p139a.BitmapPool
    /* renamed from: a */
    public void mo24640a(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // com.bumptech.glide.load.engine.p139a.BitmapPool
    @NonNull
    /* renamed from: a */
    public Bitmap mo25071a(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.bumptech.glide.load.engine.p139a.BitmapPool
    @NonNull
    /* renamed from: b */
    public Bitmap mo25067b(int i, int i2, Bitmap.Config config) {
        return mo25071a(i, i2, config);
    }
}
