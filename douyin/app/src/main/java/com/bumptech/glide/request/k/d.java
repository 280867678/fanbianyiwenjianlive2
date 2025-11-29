package com.bumptech.glide.request.k;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: BitmapThumbnailImageViewTarget.java */
/* loaded from: classes.dex */
public class d extends q<Bitmap> {
    public d(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Drawable b(Bitmap bitmap) {
        return new BitmapDrawable(((ImageView) this.p0).getResources(), bitmap);
    }

    @Deprecated
    public d(ImageView imageView, boolean z) {
        super(imageView, z);
    }
}
