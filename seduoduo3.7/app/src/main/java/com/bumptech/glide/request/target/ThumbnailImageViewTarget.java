package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public abstract class ThumbnailImageViewTarget<T> extends ImageViewTarget<T> {
    @Override // com.bumptech.glide.request.target.ImageViewTarget
    /* renamed from: c */
    public void mo32152c(@Nullable T t) {
        int i;
        int i2;
        ViewGroup.LayoutParams layoutParams = ((ImageView) this.f12308d).getLayoutParams();
        Drawable e = mo32151e(t);
        if (layoutParams != null && (i = layoutParams.width) > 0 && (i2 = layoutParams.height) > 0) {
            e = new FixedSizeDrawable(e, i, i2);
        }
        ((ImageView) this.f12308d).setImageDrawable(e);
    }

    /* renamed from: e */
    public abstract Drawable mo32151e(T t);
}
