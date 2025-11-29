package p477jc.glide.load.resource.drawable;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import p477jc.glide.load.engine.Initializable;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.load.resource.gif.GifDrawable;
import p477jc.glide.util.Preconditions;

/* renamed from: jc.glide.load.resource.drawable.DrawableResource */
/* loaded from: classes.dex */
public abstract class DrawableResource<T extends Drawable> implements Initializable, Resource<T> {
    protected final T drawable;

    public DrawableResource(T t) {
        this.drawable = (T) Preconditions.checkNotNull(t);
    }

    @Override // p477jc.glide.load.engine.Resource
    @AbstractC0208af
    public final T get() {
        Drawable.ConstantState constantState = this.drawable.getConstantState();
        if (constantState == null) {
            return this.drawable;
        }
        return (T) constantState.newDrawable();
    }

    @Override // p477jc.glide.load.engine.Initializable
    public void initialize() {
        T t = this.drawable;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof GifDrawable) {
            ((GifDrawable) t).getFirstFrame().prepareToDraw();
        }
    }
}
