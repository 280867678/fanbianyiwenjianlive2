package p477jc.glide.request.transition;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;

/* renamed from: jc.glide.request.transition.BitmapTransitionFactory */
/* loaded from: classes.dex */
public class BitmapTransitionFactory extends BitmapContainerTransitionFactory<Bitmap> {
    /* JADX INFO: Access modifiers changed from: protected */
    @AbstractC0208af
    public Bitmap getBitmap(@AbstractC0208af Bitmap bitmap) {
        return bitmap;
    }

    public BitmapTransitionFactory(@AbstractC0208af TransitionFactory<Drawable> transitionFactory) {
        super(transitionFactory);
    }
}
