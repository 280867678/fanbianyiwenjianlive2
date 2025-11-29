package com.bumptech.glide.request.k;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* compiled from: DrawableImageViewTarget.java */
/* loaded from: classes.dex */
public class g extends j<Drawable> {
    public g(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void a(@Nullable Drawable drawable) {
        ((ImageView) this.p0).setImageDrawable(drawable);
    }

    @Deprecated
    public g(ImageView imageView, boolean z) {
        super(imageView, z);
    }
}
