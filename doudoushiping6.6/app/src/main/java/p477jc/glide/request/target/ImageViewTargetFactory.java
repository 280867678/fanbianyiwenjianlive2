package p477jc.glide.request.target;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.widget.ImageView;

/* renamed from: jc.glide.request.target.ImageViewTargetFactory */
/* loaded from: classes.dex */
public class ImageViewTargetFactory {
    @AbstractC0208af
    public <Z> ViewTarget<ImageView, Z> buildTarget(@AbstractC0208af ImageView imageView, @AbstractC0208af Class<Z> cls) {
        if (Bitmap.class.equals(cls)) {
            return new BitmapImageViewTarget(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new DrawableImageViewTarget(imageView);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
