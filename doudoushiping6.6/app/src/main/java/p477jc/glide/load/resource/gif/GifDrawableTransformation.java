package p477jc.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import java.security.MessageDigest;
import p477jc.glide.Glide;
import p477jc.glide.load.Transformation;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.load.resource.bitmap.BitmapResource;
import p477jc.glide.util.Preconditions;

/* renamed from: jc.glide.load.resource.gif.GifDrawableTransformation */
/* loaded from: classes.dex */
public class GifDrawableTransformation implements Transformation<GifDrawable> {
    private final Transformation<Bitmap> wrapped;

    public GifDrawableTransformation(Transformation<Bitmap> transformation) {
        this.wrapped = (Transformation) Preconditions.checkNotNull(transformation);
    }

    @Override // p477jc.glide.load.Transformation
    @AbstractC0208af
    public Resource<GifDrawable> transform(@AbstractC0208af Context context, @AbstractC0208af Resource<GifDrawable> resource, int i, int i2) {
        GifDrawable gifDrawable = resource.get();
        Resource<Bitmap> bitmapResource = new BitmapResource(gifDrawable.getFirstFrame(), Glide.get(context).getBitmapPool());
        Resource<Bitmap> transform = this.wrapped.transform(context, bitmapResource, i, i2);
        if (!bitmapResource.equals(transform)) {
            bitmapResource.recycle();
        }
        gifDrawable.setFrameTransformation(this.wrapped, transform.get());
        return resource;
    }

    @Override // p477jc.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof GifDrawableTransformation) {
            return this.wrapped.equals(((GifDrawableTransformation) obj).wrapped);
        }
        return false;
    }

    @Override // p477jc.glide.load.Key
    public int hashCode() {
        return this.wrapped.hashCode();
    }

    @Override // p477jc.glide.load.Key
    public void updateDiskCacheKey(@AbstractC0208af MessageDigest messageDigest) {
        this.wrapped.updateDiskCacheKey(messageDigest);
    }
}
