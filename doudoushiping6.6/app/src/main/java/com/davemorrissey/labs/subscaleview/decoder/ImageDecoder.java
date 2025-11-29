package com.davemorrissey.labs.subscaleview.decoder;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.support.annotation.AbstractC0208af;

/* loaded from: classes2.dex */
public interface ImageDecoder {
    @AbstractC0208af
    Bitmap decode(Context context, @AbstractC0208af Uri uri) throws Exception;
}
