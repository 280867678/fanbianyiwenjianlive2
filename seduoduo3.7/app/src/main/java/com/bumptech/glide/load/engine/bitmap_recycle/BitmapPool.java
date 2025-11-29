package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public interface BitmapPool {
    @NonNull
    /* renamed from: a */
    Bitmap mo32780a(int i, int i2, Bitmap.Config config);

    /* renamed from: a */
    void mo32781a();

    /* renamed from: a */
    void mo32526a(Bitmap bitmap);

    @NonNull
    /* renamed from: b */
    Bitmap mo32776b(int i, int i2, Bitmap.Config config);

    void trimMemory(int i);
}
