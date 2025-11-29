package com.yalantis1.ucrop1.callback;

import android.net.Uri;
import androidx.annotation.NonNull;

/* loaded from: classes14.dex */
public interface BitmapCropCallback {
    void onBitmapCropped(@NonNull Uri uri, int i, int i2, int i3, int i4);

    void onCropFailure(@NonNull Throwable th);
}
