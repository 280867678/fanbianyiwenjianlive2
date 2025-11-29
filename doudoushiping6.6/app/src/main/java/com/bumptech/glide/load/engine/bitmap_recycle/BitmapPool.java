package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;

/* loaded from: classes3.dex */
public interface BitmapPool {
    void clearMemory();

    @AbstractC0208af
    Bitmap get(int i, int i2, Bitmap.Config config);

    @AbstractC0208af
    Bitmap getDirty(int i, int i2, Bitmap.Config config);

    long getMaxSize();

    void put(Bitmap bitmap);

    void setSizeMultiplier(float f);

    void trimMemory(int i);
}
