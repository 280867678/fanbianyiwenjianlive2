package com.davemorrissey.labs.subscaleview.decoder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.support.annotation.AbstractC0208af;

/* loaded from: classes2.dex */
public interface ImageRegionDecoder {
    @AbstractC0208af
    Bitmap decodeRegion(@AbstractC0208af Rect rect, int i);

    @AbstractC0208af
    Point init(Context context, @AbstractC0208af Uri uri) throws Exception;

    boolean isReady();

    void recycle();
}
