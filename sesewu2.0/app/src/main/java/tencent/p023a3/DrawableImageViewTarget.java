package tencent.p023a3;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: tencent.a3.d */
/* loaded from: classes.dex */
public class DrawableImageViewTarget extends ImageViewTarget<Drawable> {
    public DrawableImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    @Override // tencent.p023a3.ImageViewTarget
    /* renamed from: l */
    public void mo9925l(Drawable drawable) {
        ((ImageView) this.f5325a).setImageDrawable(drawable);
    }
}
