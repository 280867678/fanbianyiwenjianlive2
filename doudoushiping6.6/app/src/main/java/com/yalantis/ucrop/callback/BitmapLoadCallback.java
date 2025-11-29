package com.yalantis.ucrop.callback;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.yalantis.ucrop.model.ExifInfo;

/* loaded from: classes5.dex */
public interface BitmapLoadCallback {
    void onBitmapLoaded(@AbstractC0208af Bitmap bitmap, @AbstractC0208af ExifInfo exifInfo, @AbstractC0208af String str, @AbstractC0209ag String str2);

    void onFailure(@AbstractC0208af Exception exc);
}
