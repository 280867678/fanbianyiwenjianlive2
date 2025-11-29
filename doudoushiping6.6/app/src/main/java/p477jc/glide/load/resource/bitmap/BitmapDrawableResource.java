package p477jc.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import android.support.annotation.AbstractC0208af;
import p477jc.glide.load.engine.Initializable;
import p477jc.glide.load.engine.bitmap_recycle.BitmapPool;
import p477jc.glide.load.resource.drawable.DrawableResource;
import p477jc.glide.util.Util;

/* renamed from: jc.glide.load.resource.bitmap.BitmapDrawableResource */
/* loaded from: classes.dex */
public class BitmapDrawableResource extends DrawableResource<BitmapDrawable> implements Initializable {
    private final BitmapPool bitmapPool;

    public BitmapDrawableResource(BitmapDrawable bitmapDrawable, BitmapPool bitmapPool) {
        super(bitmapDrawable);
        this.bitmapPool = bitmapPool;
    }

    @Override // p477jc.glide.load.engine.Resource
    @AbstractC0208af
    public Class<BitmapDrawable> getResourceClass() {
        return BitmapDrawable.class;
    }

    @Override // p477jc.glide.load.engine.Resource
    public int getSize() {
        return Util.getBitmapByteSize(((BitmapDrawable) this.drawable).getBitmap());
    }

    @Override // p477jc.glide.load.engine.Resource
    public void recycle() {
        this.bitmapPool.put(((BitmapDrawable) this.drawable).getBitmap());
    }

    @Override // p477jc.glide.load.resource.drawable.DrawableResource, p477jc.glide.load.engine.Initializable
    public void initialize() {
        ((BitmapDrawable) this.drawable).getBitmap().prepareToDraw();
    }
}
