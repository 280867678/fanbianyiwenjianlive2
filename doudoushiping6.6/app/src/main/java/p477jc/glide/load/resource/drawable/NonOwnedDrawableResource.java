package p477jc.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.load.engine.Resource;

/* renamed from: jc.glide.load.resource.drawable.NonOwnedDrawableResource */
/* loaded from: classes.dex */
final class NonOwnedDrawableResource extends DrawableResource<Drawable> {
    @Override // p477jc.glide.load.engine.Resource
    public void recycle() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0209ag
    public static Resource<Drawable> newInstance(@AbstractC0209ag Drawable drawable) {
        if (drawable != null) {
            return new NonOwnedDrawableResource(drawable);
        }
        return null;
    }

    private NonOwnedDrawableResource(Drawable drawable) {
        super(drawable);
    }

    @Override // p477jc.glide.load.engine.Resource
    @AbstractC0208af
    public Class<Drawable> getResourceClass() {
        return this.drawable.getClass();
    }

    @Override // p477jc.glide.load.engine.Resource
    public int getSize() {
        return Math.max(1, this.drawable.getIntrinsicWidth() * this.drawable.getIntrinsicHeight() * 4);
    }
}
