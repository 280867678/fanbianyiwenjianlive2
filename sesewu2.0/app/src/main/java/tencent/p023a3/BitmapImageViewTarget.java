package tencent.p023a3;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* renamed from: tencent.a3.b */
/* loaded from: classes.dex */
public class BitmapImageViewTarget extends ImageViewTarget<Bitmap> {
    public BitmapImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    @Override // tencent.p023a3.ImageViewTarget
    /* renamed from: l */
    public void mo9925l(Bitmap bitmap) {
        ((ImageView) this.f5325a).setImageBitmap(bitmap);
    }
}
