package com.facebook.imagepipeline.memory;

import android.graphics.Bitmap;

public class DummyBitmapPool implements BitmapPool {
    @Override // com.facebook.common.memory.Pool
    public Bitmap get(int i) {
        return Bitmap.createBitmap(1, (int) Math.ceil(((double) i) / 2.0d), Bitmap.Config.RGB_565);
    }

    public void release(Bitmap bitmap) {
        bitmap.recycle();
    }
}
