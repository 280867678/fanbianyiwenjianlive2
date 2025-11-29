package com.bumptech.glide.load.p252d.p253a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.d.a.n */
/* loaded from: classes.dex */
public class DrawableTransformation implements Transformation<Drawable> {

    /* renamed from: b */
    private final Transformation<Bitmap> f14236b;

    /* renamed from: c */
    private final boolean f14237c;

    /* renamed from: a */
    public Transformation<BitmapDrawable> m10639a() {
        return this;
    }

    public DrawableTransformation(Transformation<Bitmap> mVar, boolean z) {
        this.f14236b = mVar;
        this.f14237c = z;
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource<Drawable> transform(Context context, Resource<Drawable> vVar, int i, int i2) {
        BitmapPool a = Glide.m11479a(context).m11482a();
        Drawable d = vVar.mo10575d();
        Resource<Bitmap> a2 = DrawableToBitmapConverter.m10642a(a, d, i, i2);
        if (a2 != null) {
            Resource<Bitmap> transform = this.f14236b.transform(context, a2, i, i2);
            if (!transform.equals(a2)) {
                return m10638a(context, transform);
            }
            transform.mo10527f();
            return vVar;
        } else if (!this.f14237c) {
            return vVar;
        } else {
            throw new IllegalArgumentException("Unable to convert " + d + " to a Bitmap");
        }
    }

    /* renamed from: a */
    private Resource<Drawable> m10638a(Context context, Resource<Bitmap> vVar) {
        return LazyBitmapDrawableResource.m10631a(context.getResources(), vVar);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof DrawableTransformation) {
            return this.f14236b.equals(((DrawableTransformation) obj).f14236b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f14236b.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f14236b.updateDiskCacheKey(messageDigest);
    }
}
