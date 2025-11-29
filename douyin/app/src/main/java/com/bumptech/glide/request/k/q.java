package com.bumptech.glide.request.k;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* compiled from: ThumbnailImageViewTarget.java */
/* loaded from: classes.dex */
public abstract class q<T> extends j<T> {
    public q(ImageView imageView) {
        super(imageView);
    }

    @Override // com.bumptech.glide.request.k.j
    protected void a(@Nullable T t) {
        int i;
        int i2;
        ViewGroup.LayoutParams layoutParams = ((ImageView) this.p0).getLayoutParams();
        Drawable b2 = b((q<T>) t);
        if (layoutParams != null && (i = layoutParams.width) > 0 && (i2 = layoutParams.height) > 0) {
            b2 = new i(b2, i, i2);
        }
        ((ImageView) this.p0).setImageDrawable(b2);
    }

    protected abstract Drawable b(T t);

    @Deprecated
    public q(ImageView imageView, boolean z) {
        super(imageView, z);
    }
}
