package com.bumptech.glide.p237e.p238a;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: com.bumptech.glide.e.a.c */
/* loaded from: classes.dex */
public class DrawableImageViewTarget extends ImageViewTarget<Drawable> {
    public DrawableImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void mo11357a(Drawable drawable) {
        ((ImageView) this.f13542a).setImageDrawable(drawable);
    }
}
