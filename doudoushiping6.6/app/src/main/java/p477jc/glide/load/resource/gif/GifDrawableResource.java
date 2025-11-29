package p477jc.glide.load.resource.gif;

import android.support.annotation.AbstractC0208af;
import p477jc.glide.load.engine.Initializable;
import p477jc.glide.load.resource.drawable.DrawableResource;

/* renamed from: jc.glide.load.resource.gif.GifDrawableResource */
/* loaded from: classes.dex */
public class GifDrawableResource extends DrawableResource<GifDrawable> implements Initializable {
    public GifDrawableResource(GifDrawable gifDrawable) {
        super(gifDrawable);
    }

    @Override // p477jc.glide.load.engine.Resource
    @AbstractC0208af
    public Class<GifDrawable> getResourceClass() {
        return GifDrawable.class;
    }

    @Override // p477jc.glide.load.engine.Resource
    public int getSize() {
        return ((GifDrawable) this.drawable).getSize();
    }

    @Override // p477jc.glide.load.engine.Resource
    public void recycle() {
        ((GifDrawable) this.drawable).stop();
        ((GifDrawable) this.drawable).recycle();
    }

    @Override // p477jc.glide.load.resource.drawable.DrawableResource, p477jc.glide.load.engine.Initializable
    public void initialize() {
        ((GifDrawable) this.drawable).getFirstFrame().prepareToDraw();
    }
}
