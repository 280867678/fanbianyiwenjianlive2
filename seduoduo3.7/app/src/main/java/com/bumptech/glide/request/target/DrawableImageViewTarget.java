package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class DrawableImageViewTarget extends ImageViewTarget<Drawable> {
    public DrawableImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    /* renamed from: e */
    public void mo32152c(@Nullable Drawable drawable) {
        ((ImageView) this.f12308d).setImageDrawable(drawable);
    }
}
