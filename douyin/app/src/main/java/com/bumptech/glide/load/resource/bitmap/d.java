package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.i;
import com.bumptech.glide.util.k;
import java.security.MessageDigest;

/* compiled from: BitmapDrawableTransformation.java */
@Deprecated
/* loaded from: classes.dex */
public class d implements i<BitmapDrawable> {

    /* renamed from: c  reason: collision with root package name */
    private final i<Drawable> f4084c;

    public d(i<Bitmap> iVar) {
        this.f4084c = (i) k.a(new q(iVar, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static u<BitmapDrawable> a(u<Drawable> uVar) {
        if (uVar.get() instanceof BitmapDrawable) {
            return uVar;
        }
        throw new IllegalArgumentException("Wrapped transformation unexpectedly returned a non BitmapDrawable resource: " + uVar.get());
    }

    private static u<Drawable> b(u<BitmapDrawable> uVar) {
        return uVar;
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f4084c.equals(((d) obj).f4084c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.f4084c.hashCode();
    }

    @Override // com.bumptech.glide.load.i
    @NonNull
    public u<BitmapDrawable> transform(@NonNull Context context, @NonNull u<BitmapDrawable> uVar, int i, int i2) {
        return a(this.f4084c.transform(context, b(uVar), i, i2));
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f4084c.updateDiskCacheKey(messageDigest);
    }
}
