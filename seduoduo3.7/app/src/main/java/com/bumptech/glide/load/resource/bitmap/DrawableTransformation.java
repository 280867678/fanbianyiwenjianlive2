package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class DrawableTransformation implements Transformation<Drawable> {

    /* renamed from: a */
    public final Transformation<Bitmap> f11986a;

    /* renamed from: b */
    public final boolean f11987b;

    public DrawableTransformation(Transformation<Bitmap> transformation, boolean z) {
        this.f11986a = transformation;
        this.f11987b = z;
    }

    /* renamed from: a */
    public Transformation<BitmapDrawable> m32525a() {
        return this;
    }

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    /* renamed from: a */
    public Resource<Drawable> mo32401a(@NonNull Context context, @NonNull Resource<Drawable> resource, int i, int i2) {
        BitmapPool c = Glide.m33215a(context).m33204c();
        Drawable drawable = resource.get();
        Resource<Bitmap> a = DrawableToBitmapConverter.m32528a(c, drawable, i, i2);
        if (a != null) {
            Resource<Bitmap> a2 = this.f11986a.mo32401a(context, a, i, i2);
            if (!a2.equals(a)) {
                return m32524a(context, a2);
            }
            a2.mo32404a();
            return resource;
        } else if (!this.f11987b) {
            return resource;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof DrawableTransformation) {
            return this.f11986a.equals(((DrawableTransformation) obj).f11986a);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f11986a.hashCode();
    }

    /* renamed from: a */
    public final Resource<Drawable> m32524a(Context context, Resource<Bitmap> resource) {
        return LazyBitmapDrawableResource.m32505a(context.getResources(), resource);
    }

    @Override // com.bumptech.glide.load.Key
    /* renamed from: a */
    public void mo32114a(@NonNull MessageDigest messageDigest) {
        this.f11986a.mo32114a(messageDigest);
    }
}
