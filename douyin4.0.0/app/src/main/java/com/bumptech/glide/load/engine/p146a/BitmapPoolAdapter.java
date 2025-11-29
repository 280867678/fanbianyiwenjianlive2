package com.bumptech.glide.load.engine.p146a;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* renamed from: com.bumptech.glide.load.engine.a.f */
/* loaded from: classes.dex */
public class BitmapPoolAdapter implements BitmapPool {
    @Override // com.bumptech.glide.load.engine.p146a.BitmapPool
    /* renamed from: a */
    public long mo28207a() {
        return 0L;
    }

    @Override // com.bumptech.glide.load.engine.p146a.BitmapPool
    /* renamed from: a */
    public void mo28206a(float f) {
    }

    @Override // com.bumptech.glide.load.engine.p146a.BitmapPool
    /* renamed from: a */
    public void mo28205a(int i) {
    }

    @Override // com.bumptech.glide.load.engine.p146a.BitmapPool
    /* renamed from: b */
    public void mo28201b() {
    }

    @Override // com.bumptech.glide.load.engine.p146a.BitmapPool
    /* renamed from: a */
    public void mo27773a(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // com.bumptech.glide.load.engine.p146a.BitmapPool
    @NonNull
    /* renamed from: a */
    public Bitmap mo28204a(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.bumptech.glide.load.engine.p146a.BitmapPool
    @NonNull
    /* renamed from: b */
    public Bitmap mo28200b(int i, int i2, Bitmap.Config config) {
        return mo28204a(i, i2, config);
    }
}
