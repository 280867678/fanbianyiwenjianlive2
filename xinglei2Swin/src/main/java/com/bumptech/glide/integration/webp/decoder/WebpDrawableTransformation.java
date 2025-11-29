package com.bumptech.glide.integration.webp.decoder;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

public class WebpDrawableTransformation implements Transformation<WebpDrawable> {
    private final Transformation<Bitmap> wrapped;

    public WebpDrawableTransformation(Transformation<Bitmap> transformation) {
        this.wrapped = (Transformation) Preconditions.checkNotNull(transformation);
    }

    public Resource<WebpDrawable> transform(Context context, Resource<WebpDrawable> resource, int i, int i2) {
        WebpDrawable webpDrawable = (WebpDrawable) resource.get();
        Resource bitmapResource = new BitmapResource(webpDrawable.getFirstFrame(), Glide.get(context).getBitmapPool());
        context = this.wrapped.transform(context, bitmapResource, i, i2);
        if (bitmapResource.equals(context) == 0) {
            bitmapResource.recycle();
        }
        webpDrawable.setFrameTransformation(this.wrapped, (Bitmap) context.get());
        return resource;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof WebpDrawableTransformation)) {
            return null;
        }
        return this.wrapped.equals(((WebpDrawableTransformation) obj).wrapped);
    }

    public int hashCode() {
        return this.wrapped.hashCode();
    }

    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.wrapped.updateDiskCacheKey(messageDigest);
    }
}
