package com.bumptech.glide.request.p155a;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* renamed from: com.bumptech.glide.request.a.q */
/* loaded from: classes.dex */
public abstract class ThumbnailImageViewTarget<T> extends ImageViewTarget<T> {
    /* renamed from: b */
    protected abstract Drawable mo27505b(T t);

    public ThumbnailImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    @Deprecated
    public ThumbnailImageViewTarget(ImageView imageView, boolean z) {
        super(imageView, z);
    }

    @Override // com.bumptech.glide.request.p155a.ImageViewTarget
    /* renamed from: a */
    protected void mo27506a(@Nullable T t) {
        ViewGroup.LayoutParams layoutParams = ((ImageView) this.f14218a).getLayoutParams();
        Drawable b = mo27505b((ThumbnailImageViewTarget<T>) t);
        if (layoutParams != null && layoutParams.width > 0 && layoutParams.height > 0) {
            b = new FixedSizeDrawable(b, layoutParams.width, layoutParams.height);
        }
        ((ImageView) this.f14218a).setImageDrawable(b);
    }
}
