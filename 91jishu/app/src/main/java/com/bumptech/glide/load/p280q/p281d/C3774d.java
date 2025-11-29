package com.bumptech.glide.load.p280q.p281d;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p274o.p275a0.C3560f;
import com.bumptech.glide.load.p280q.AbstractC3752a;

/* renamed from: com.bumptech.glide.load.q.d.d */
/* loaded from: classes.dex */
public final class C3774d extends AbstractC3752a<Bitmap> {

    /* renamed from: b */
    private final AbstractC3559e f14561b = new C3560f();

    @Override // com.bumptech.glide.load.p280q.AbstractC3752a
    /* renamed from: c */
    protected AbstractC3658v<Bitmap> mo13510c(ImageDecoder.Source source, int i, int i2, ImageDecoder.OnHeaderDecodedListener onHeaderDecodedListener) {
        Bitmap decodeBitmap = ImageDecoder.decodeBitmap(source, onHeaderDecodedListener);
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + decodeBitmap.getWidth() + "x" + decodeBitmap.getHeight() + "] for [" + i + "x" + i2 + "]");
        }
        return new C3775e(decodeBitmap, this.f14561b);
    }
}
