package com.bumptech.glide.load.p281q.p282d;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p275o.p276a0.C3542f;
import com.bumptech.glide.load.p281q.AbstractC3734a;

/* renamed from: com.bumptech.glide.load.q.d.d */
/* loaded from: classes.dex */
public final class C3756d extends AbstractC3734a<Bitmap> {

    /* renamed from: b */
    private final AbstractC3541e f14555b = new C3542f();

    @Override // com.bumptech.glide.load.p281q.AbstractC3734a
    /* renamed from: c */
    protected AbstractC3640v<Bitmap> mo13343c(ImageDecoder.Source source, int i, int i2, ImageDecoder.OnHeaderDecodedListener onHeaderDecodedListener) {
        Bitmap decodeBitmap = ImageDecoder.decodeBitmap(source, onHeaderDecodedListener);
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + decodeBitmap.getWidth() + "x" + decodeBitmap.getHeight() + "] for [" + i + "x" + i2 + "]");
        }
        return new C3757e(decodeBitmap, this.f14555b);
    }
}
