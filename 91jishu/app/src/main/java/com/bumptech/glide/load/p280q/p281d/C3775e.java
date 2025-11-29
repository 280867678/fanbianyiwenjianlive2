package com.bumptech.glide.load.p280q.p281d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.p274o.AbstractC3653r;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.p295t.C3956j;
import com.bumptech.glide.p295t.C3957k;

/* renamed from: com.bumptech.glide.load.q.d.e */
/* loaded from: classes.dex */
public class C3775e implements AbstractC3658v<Bitmap>, AbstractC3653r {

    /* renamed from: a */
    private final Bitmap f14562a;

    /* renamed from: b */
    private final AbstractC3559e f14563b;

    public C3775e(Bitmap bitmap, AbstractC3559e abstractC3559e) {
        this.f14562a = (Bitmap) C3956j.m12960e(bitmap, "Bitmap must not be null");
        this.f14563b = (AbstractC3559e) C3956j.m12960e(abstractC3559e, "BitmapPool must not be null");
    }

    /* renamed from: d */
    public static C3775e m13508d(Bitmap bitmap, AbstractC3559e abstractC3559e) {
        if (bitmap == null) {
            return null;
        }
        return new C3775e(bitmap, abstractC3559e);
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3653r
    /* renamed from: a */
    public void mo13370a() {
        this.f14562a.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    /* renamed from: b */
    public Bitmap get() {
        return this.f14562a;
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    /* renamed from: c */
    public Class<Bitmap> mo13369c() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public int getSize() {
        return C3957k.m12952h(this.f14562a);
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public void recycle() {
        this.f14563b.mo13458c(this.f14562a);
    }
}
