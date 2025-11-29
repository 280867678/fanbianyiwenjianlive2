package com.koushikdutta.urlimageviewhelper;

import android.graphics.Bitmap;

/* loaded from: classes6.dex */
public class LruBitmapCache extends LruCache<String, Bitmap> {
    public LruBitmapCache(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.koushikdutta.urlimageviewhelper.LruCache
    public int sizeOf(String str, Bitmap bitmap) {
        return bitmap.getRowBytes() * bitmap.getHeight();
    }
}
