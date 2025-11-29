package com.facebook.imagepipeline.memory;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import com.facebook.common.logging.FLog;
import com.facebook.imageutils.BitmapUtil;

public class BitmapPoolBackend extends LruBucketsPoolBackend<Bitmap> {
    private static final String TAG = "BitmapPoolBackend";

    public void put(Bitmap bitmap) {
        if (isReusable(bitmap)) {
            super.put(bitmap);
        }
    }

    @Nullable
    public Bitmap get(int i) {
        Bitmap bitmap = (Bitmap) super.get(i);
        if (bitmap == null || !isReusable(bitmap)) {
            return 0;
        }
        bitmap.eraseColor(0);
        return bitmap;
    }

    public int getSize(Bitmap bitmap) {
        return BitmapUtil.getSizeInBytes(bitmap);
    }

    protected boolean isReusable(@Nullable Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        boolean isRecycled = bitmap.isRecycled();
        String str = TAG;
        if (isRecycled) {
            FLog.wtf(str, "Cannot reuse a recycled bitmap: %s", new Object[]{bitmap});
            return false;
        } else if (bitmap.isMutable()) {
            return true;
        } else {
            FLog.wtf(str, "Cannot reuse an immutable bitmap: %s", new Object[]{bitmap});
            return false;
        }
    }
}
