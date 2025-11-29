package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public interface LruPoolStrategy {
    @Nullable
    /* renamed from: a */
    Bitmap mo32756a(int i, int i2, Bitmap.Config config);

    /* renamed from: a */
    void mo32755a(Bitmap bitmap);

    /* renamed from: b */
    String mo32753b(int i, int i2, Bitmap.Config config);

    /* renamed from: b */
    String mo32752b(Bitmap bitmap);

    /* renamed from: c */
    int mo32751c(Bitmap bitmap);

    @Nullable
    Bitmap removeLast();
}
