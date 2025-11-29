package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.load.p279o.p280a0.C3633f;
import com.bumptech.glide.load.p285q.AbstractC3825a;

/* renamed from: com.bumptech.glide.load.q.d.d */
/* loaded from: classes.dex */
public final class C3847d extends AbstractC3825a<Bitmap> {

    /* renamed from: b */
    private final AbstractC3632e f14734b = new C3633f();

    @Override // com.bumptech.glide.load.p285q.AbstractC3825a
    /* renamed from: c */
    protected AbstractC3731v<Bitmap> mo14421c(ImageDecoder.Source source, int i, int i2, ImageDecoder.OnHeaderDecodedListener onHeaderDecodedListener) {
        Bitmap decodeBitmap = ImageDecoder.decodeBitmap(source, onHeaderDecodedListener);
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + decodeBitmap.getWidth() + "x" + decodeBitmap.getHeight() + "] for [" + i + "x" + i2 + "]");
        }
        return new C3848e(decodeBitmap, this.f14734b);
    }
}
