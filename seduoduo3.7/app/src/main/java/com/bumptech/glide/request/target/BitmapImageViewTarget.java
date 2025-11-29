package com.bumptech.glide.request.target;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class BitmapImageViewTarget extends ImageViewTarget<Bitmap> {
    public BitmapImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    /* renamed from: a */
    public void mo32152c(Bitmap bitmap) {
        ((ImageView) this.f12308d).setImageBitmap(bitmap);
    }
}
