package p477jc.glide.request.target;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import android.view.ViewGroup;
import android.widget.ImageView;

/* renamed from: jc.glide.request.target.ThumbnailImageViewTarget */
/* loaded from: classes.dex */
public abstract class ThumbnailImageViewTarget<T> extends ImageViewTarget<T> {
    protected abstract Drawable getDrawable(T t);

    public ThumbnailImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    @Deprecated
    public ThumbnailImageViewTarget(ImageView imageView, boolean z) {
        super(imageView, z);
    }

    @Override // p477jc.glide.request.target.ImageViewTarget
    protected void setResource(@AbstractC0209ag T t) {
        ViewGroup.LayoutParams layoutParams = ((ImageView) this.view).getLayoutParams();
        Drawable drawable = getDrawable(t);
        if (layoutParams != null && layoutParams.width > 0 && layoutParams.height > 0) {
            drawable = new FixedSizeDrawable(drawable, layoutParams.width, layoutParams.height);
        }
        ((ImageView) this.view).setImageDrawable(drawable);
    }
}
