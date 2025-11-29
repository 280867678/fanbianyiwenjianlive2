package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.resource.bitmap.q */
/* loaded from: classes.dex */
public class DrawableTransformation implements Transformation<Drawable> {

    /* renamed from: c */
    private final Transformation<Bitmap> f13963c;

    /* renamed from: d */
    private final boolean f13964d;

    /* renamed from: a */
    public Transformation<BitmapDrawable> m27772a() {
        return this;
    }

    public DrawableTransformation(Transformation<Bitmap> iVar, boolean z) {
        this.f13963c = iVar;
        this.f13964d = z;
    }

    @Override // com.bumptech.glide.load.Transformation
    @NonNull
    public Resource<Drawable> transform(@NonNull Context context, @NonNull Resource<Drawable> uVar, int i, int i2) {
        BitmapPool b = Glide.m28640b(context).m28641b();
        Drawable d = uVar.mo27750d();
        Resource<Bitmap> a = DrawableToBitmapConverter.m27775a(b, d, i, i2);
        if (a != null) {
            Resource<Bitmap> transform = this.f13963c.transform(context, a, i, i2);
            if (!transform.equals(a)) {
                return m27771a(context, transform);
            }
            transform.mo27699f();
            return uVar;
        } else if (!this.f13964d) {
            return uVar;
        } else {
            throw new IllegalArgumentException("Unable to convert " + d + " to a Bitmap");
        }
    }

    /* renamed from: a */
    private Resource<Drawable> m27771a(Context context, Resource<Bitmap> uVar) {
        return LazyBitmapDrawableResource.m27752a(context.getResources(), uVar);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (obj instanceof DrawableTransformation) {
            return this.f13963c.equals(((DrawableTransformation) obj).f13963c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        return this.f13963c.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f13963c.updateDiskCacheKey(messageDigest);
    }
}
