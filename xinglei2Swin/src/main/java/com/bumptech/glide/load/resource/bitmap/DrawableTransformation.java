package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;

public class DrawableTransformation implements Transformation<Drawable> {
    private final boolean isRequired;
    private final Transformation<Bitmap> wrapped;

    public Transformation<BitmapDrawable> asBitmapDrawable() {
        return this;
    }

    public DrawableTransformation(Transformation<Bitmap> transformation, boolean z) {
        this.wrapped = transformation;
        this.isRequired = z;
    }

    @NonNull
    public Resource<Drawable> transform(@NonNull Context context, @NonNull Resource<Drawable> resource, int i, int i2) {
        Drawable drawable = (Drawable) resource.get();
        Resource convert = DrawableToBitmapConverter.convert(Glide.get(context).getBitmapPool(), drawable, i, i2);
        if (convert != null) {
            i = this.wrapped.transform(context, convert, i, i2);
            if (i.equals(convert) == 0) {
                return newDrawableResource(context, i);
            }
            i.recycle();
            return resource;
        } else if (this.isRequired == null) {
            return resource;
        } else {
            resource = new StringBuilder();
            resource.append("Unable to convert ");
            resource.append(drawable);
            resource.append(" to a Bitmap");
            throw new IllegalArgumentException(resource.toString());
        }
    }

    private Resource<Drawable> newDrawableResource(Context context, Resource<Bitmap> resource) {
        return LazyBitmapDrawableResource.obtain(context.getResources(), resource);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DrawableTransformation)) {
            return null;
        }
        return this.wrapped.equals(((DrawableTransformation) obj).wrapped);
    }

    public int hashCode() {
        return this.wrapped.hashCode();
    }

    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.wrapped.updateDiskCacheKey(messageDigest);
    }
}
