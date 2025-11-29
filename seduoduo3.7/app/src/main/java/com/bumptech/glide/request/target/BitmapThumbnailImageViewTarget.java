package com.bumptech.glide.request.target;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class BitmapThumbnailImageViewTarget extends ThumbnailImageViewTarget<Bitmap> {
    /* renamed from: a */
    public Drawable mo32151e(Bitmap bitmap) {
        return new BitmapDrawable(((ImageView) this.f12308d).getResources(), bitmap);
    }
}
