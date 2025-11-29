package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.bitmap.q */
/* loaded from: classes.dex */
public class DrawableTransformation implements Transformation<Drawable> {

    /* renamed from: c */
    private final Transformation<Bitmap> f12219c;

    /* renamed from: d */
    private final boolean f12220d;

    /* renamed from: a */
    public Transformation<BitmapDrawable> m24639a() {
        return this;
    }

    public DrawableTransformation(Transformation<Bitmap> iVar, boolean z) {
        this.f12219c = iVar;
        this.f12220d = z;
    }

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    public Resource<Drawable> transform(@NonNull Context context, @NonNull Resource<Drawable> uVar, int i, int i2) {
        BitmapPool b = Glide.m25507b(context).m25508b();
        Drawable d = uVar.mo24617d();
        Resource<Bitmap> a = DrawableToBitmapConverter.m24642a(b, d, i, i2);
        if (a != null) {
            Resource<Bitmap> transform = this.f12219c.transform(context, a, i, i2);
            if (!transform.equals(a)) {
                return m24638a(context, transform);
            }
            transform.mo24566f();
            return uVar;
        } else if (!this.f12220d) {
            return uVar;
        } else {
            throw new IllegalArgumentException("Unable to convert " + d + " to a Bitmap");
        }
    }

    /* renamed from: a */
    private Resource<Drawable> m24638a(Context context, Resource<Bitmap> uVar) {
        return LazyBitmapDrawableResource.m24619a(context.getResources(), uVar);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof DrawableTransformation) {
            return this.f12219c.equals(((DrawableTransformation) obj).f12219c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f12219c.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f12219c.updateDiskCacheKey(messageDigest);
    }
}
