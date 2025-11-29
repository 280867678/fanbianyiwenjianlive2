package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.load.i;
import java.security.MessageDigest;

/* compiled from: DrawableTransformation.java */
/* loaded from: classes.dex */
public class q implements i<Drawable> {

    /* renamed from: c  reason: collision with root package name */
    private final i<Bitmap> f4124c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f4125d;

    public q(i<Bitmap> iVar, boolean z) {
        this.f4124c = iVar;
        this.f4125d = z;
    }

    private u<Drawable> a(Context context, u<Bitmap> uVar) {
        return x.a(context.getResources(), uVar);
    }

    public i<BitmapDrawable> a() {
        return this;
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f4124c.equals(((q) obj).f4124c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.f4124c.hashCode();
    }

    @Override // com.bumptech.glide.load.i
    @NonNull
    public u<Drawable> transform(@NonNull Context context, @NonNull u<Drawable> uVar, int i, int i2) {
        e d2 = c.a(context).d();
        Drawable drawable = uVar.get();
        u<Bitmap> a2 = p.a(d2, drawable, i, i2);
        if (a2 != null) {
            u<Bitmap> transform = this.f4124c.transform(context, a2, i, i2);
            if (!transform.equals(a2)) {
                return a(context, transform);
            }
            transform.recycle();
            return uVar;
        } else if (!this.f4125d) {
            return uVar;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f4124c.updateDiskCacheKey(messageDigest);
    }
}
