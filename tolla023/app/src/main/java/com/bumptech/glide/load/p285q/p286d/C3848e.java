package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.p279o.AbstractC3726r;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.p300t.C4029j;
import com.bumptech.glide.p300t.C4030k;

/* renamed from: com.bumptech.glide.load.q.d.e */
/* loaded from: classes.dex */
public class C3848e implements AbstractC3731v<Bitmap>, AbstractC3726r {

    /* renamed from: a */
    private final Bitmap f14735a;

    /* renamed from: b */
    private final AbstractC3632e f14736b;

    public C3848e(Bitmap bitmap, AbstractC3632e abstractC3632e) {
        this.f14735a = (Bitmap) C4029j.m13871e(bitmap, "Bitmap must not be null");
        this.f14736b = (AbstractC3632e) C4029j.m13871e(abstractC3632e, "BitmapPool must not be null");
    }

    /* renamed from: d */
    public static C3848e m14419d(Bitmap bitmap, AbstractC3632e abstractC3632e) {
        if (bitmap == null) {
            return null;
        }
        return new C3848e(bitmap, abstractC3632e);
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3726r
    /* renamed from: a */
    public void mo14281a() {
        this.f14735a.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    /* renamed from: b */
    public Bitmap get() {
        return this.f14735a;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    /* renamed from: c */
    public Class<Bitmap> mo14280c() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public int getSize() {
        return C4030k.m13863h(this.f14735a);
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public void recycle() {
        this.f14736b.mo14369c(this.f14735a);
    }
}
