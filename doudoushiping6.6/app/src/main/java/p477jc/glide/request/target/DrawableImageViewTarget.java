package p477jc.glide.request.target;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import android.widget.ImageView;

/* renamed from: jc.glide.request.target.DrawableImageViewTarget */
/* loaded from: classes.dex */
public class DrawableImageViewTarget extends ImageViewTarget<Drawable> {
    public DrawableImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    @Deprecated
    public DrawableImageViewTarget(ImageView imageView, boolean z) {
        super(imageView, z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setResource(@AbstractC0209ag Drawable drawable) {
        ((ImageView) this.view).setImageDrawable(drawable);
    }
}
