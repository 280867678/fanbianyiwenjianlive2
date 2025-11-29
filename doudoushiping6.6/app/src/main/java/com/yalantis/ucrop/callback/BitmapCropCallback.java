package com.yalantis.ucrop.callback;

import android.net.Uri;
import android.support.annotation.AbstractC0208af;

/* loaded from: classes5.dex */
public interface BitmapCropCallback {
    void onBitmapCropped(@AbstractC0208af Uri uri, int i, int i2, int i3, int i4);

    void onCropFailure(@AbstractC0208af Throwable th);
}
