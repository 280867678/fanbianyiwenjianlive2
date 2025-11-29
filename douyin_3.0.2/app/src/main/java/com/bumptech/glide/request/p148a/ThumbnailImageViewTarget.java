package com.bumptech.glide.request.p148a;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* renamed from: com.bumptech.glide.request.a.q */
/* loaded from: classes.dex */
public abstract class ThumbnailImageViewTarget<T> extends ImageViewTarget<T> {
    /* renamed from: b */
    protected abstract Drawable mo24372b(T t);

    public ThumbnailImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    @Deprecated
    public ThumbnailImageViewTarget(ImageView imageView, boolean z) {
        super(imageView, z);
    }

    @Override // com.bumptech.glide.request.p148a.ImageViewTarget
    /* renamed from: a */
    protected void mo24373a(@Nullable T t) {
        ViewGroup.LayoutParams layoutParams = ((ImageView) this.f12474a).getLayoutParams();
        Drawable b = mo24372b((ThumbnailImageViewTarget<T>) t);
        if (layoutParams != null && layoutParams.width > 0 && layoutParams.height > 0) {
            b = new FixedSizeDrawable(b, layoutParams.width, layoutParams.height);
        }
        ((ImageView) this.f12474a).setImageDrawable(b);
    }
}
