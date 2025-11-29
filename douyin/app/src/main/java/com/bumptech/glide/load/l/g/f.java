package com.bumptech.glide.load.l.g;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.resource.bitmap.g;
import com.bumptech.glide.util.k;
import java.security.MessageDigest;

/* compiled from: GifDrawableTransformation.java */
/* loaded from: classes.dex */
public class f implements i<c> {

    /* renamed from: c  reason: collision with root package name */
    private final i<Bitmap> f4041c;

    public f(i<Bitmap> iVar) {
        this.f4041c = (i) k.a(iVar);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f4041c.equals(((f) obj).f4041c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.f4041c.hashCode();
    }

    @Override // com.bumptech.glide.load.i
    @NonNull
    public u<c> transform(@NonNull Context context, @NonNull u<c> uVar, int i, int i2) {
        c cVar = uVar.get();
        u<Bitmap> gVar = new g(cVar.d(), c.a(context).d());
        u<Bitmap> transform = this.f4041c.transform(context, gVar, i, i2);
        if (!gVar.equals(transform)) {
            gVar.recycle();
        }
        cVar.a(this.f4041c, transform.get());
        return uVar;
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f4041c.updateDiskCacheKey(messageDigest);
    }
}
