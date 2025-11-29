package com.bumptech.glide.load.p285q.p286d;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.p279o.AbstractC3726r;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.p300t.C4029j;

/* renamed from: com.bumptech.glide.load.q.d.v */
/* loaded from: classes.dex */
public final class C3882v implements AbstractC3731v<BitmapDrawable>, AbstractC3726r {

    /* renamed from: a */
    private final Resources f14792a;

    /* renamed from: b */
    private final AbstractC3731v<Bitmap> f14793b;

    private C3882v(Resources resources, AbstractC3731v<Bitmap> abstractC3731v) {
        this.f14792a = (Resources) C4029j.m13872d(resources);
        this.f14793b = (AbstractC3731v) C4029j.m13872d(abstractC3731v);
    }

    /* renamed from: d */
    public static AbstractC3731v<BitmapDrawable> m14346d(Resources resources, AbstractC3731v<Bitmap> abstractC3731v) {
        if (abstractC3731v == null) {
            return null;
        }
        return new C3882v(resources, abstractC3731v);
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3726r
    /* renamed from: a */
    public void mo14281a() {
        AbstractC3731v<Bitmap> abstractC3731v = this.f14793b;
        if (abstractC3731v instanceof AbstractC3726r) {
            ((AbstractC3726r) abstractC3731v).mo14281a();
        }
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    /* renamed from: b */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f14792a, this.f14793b.get());
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    /* renamed from: c */
    public Class<BitmapDrawable> mo14280c() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public int getSize() {
        return this.f14793b.getSize();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public void recycle() {
        this.f14793b.recycle();
    }
}
