package com.bumptech.glide.load.p281q.p282d;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.p275o.AbstractC3635r;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.p296t.C3938j;

/* renamed from: com.bumptech.glide.load.q.d.v */
/* loaded from: classes.dex */
public final class C3791v implements AbstractC3640v<BitmapDrawable>, AbstractC3635r {

    /* renamed from: a */
    private final Resources f14613a;

    /* renamed from: b */
    private final AbstractC3640v<Bitmap> f14614b;

    private C3791v(Resources resources, AbstractC3640v<Bitmap> abstractC3640v) {
        this.f14613a = (Resources) C3938j.m17439d(resources);
        this.f14614b = (AbstractC3640v) C3938j.m17439d(abstractC3640v);
    }

    /* renamed from: d */
    public static AbstractC3640v<BitmapDrawable> m16811d(Resources resources, AbstractC3640v<Bitmap> abstractC3640v) {
        if (abstractC3640v == null) {
            return null;
        }
        return new C3791v(resources, abstractC3640v);
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3635r
    /* renamed from: a */
    public void mo6935a() {
        AbstractC3640v<Bitmap> abstractC3640v = this.f14614b;
        if (abstractC3640v instanceof AbstractC3635r) {
            ((AbstractC3635r) abstractC3640v).mo6935a();
        }
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    /* renamed from: b */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f14613a, this.f14614b.get());
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    /* renamed from: c */
    public Class<BitmapDrawable> mo6930c() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public int getSize() {
        return this.f14614b.getSize();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public void recycle() {
        this.f14614b.recycle();
    }
}
