package com.bumptech.glide.load.p280q.p281d;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.p274o.AbstractC3653r;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.p295t.C3956j;

/* renamed from: com.bumptech.glide.load.q.d.v */
/* loaded from: classes.dex */
public final class C3809v implements AbstractC3658v<BitmapDrawable>, AbstractC3653r {

    /* renamed from: a */
    private final Resources f14619a;

    /* renamed from: b */
    private final AbstractC3658v<Bitmap> f14620b;

    private C3809v(Resources resources, AbstractC3658v<Bitmap> abstractC3658v) {
        this.f14619a = (Resources) C3956j.m12961d(resources);
        this.f14620b = (AbstractC3658v) C3956j.m12961d(abstractC3658v);
    }

    /* renamed from: d */
    public static AbstractC3658v<BitmapDrawable> m13435d(Resources resources, AbstractC3658v<Bitmap> abstractC3658v) {
        if (abstractC3658v == null) {
            return null;
        }
        return new C3809v(resources, abstractC3658v);
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3653r
    /* renamed from: a */
    public void mo13370a() {
        AbstractC3658v<Bitmap> abstractC3658v = this.f14620b;
        if (abstractC3658v instanceof AbstractC3653r) {
            ((AbstractC3653r) abstractC3658v).mo13370a();
        }
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    /* renamed from: b */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f14619a, this.f14620b.get());
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    /* renamed from: c */
    public Class<BitmapDrawable> mo13369c() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public int getSize() {
        return this.f14620b.getSize();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public void recycle() {
        this.f14620b.recycle();
    }
}
