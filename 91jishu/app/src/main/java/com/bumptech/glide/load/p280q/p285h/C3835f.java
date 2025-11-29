package com.bumptech.glide.load.p280q.p285h;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.load.AbstractC3546n;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p280q.p281d.C3775e;
import com.bumptech.glide.p295t.C3956j;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.q.h.f */
/* loaded from: classes.dex */
public class C3835f implements AbstractC3546n<C3831c> {

    /* renamed from: b */
    private final AbstractC3546n<Bitmap> f14661b;

    public C3835f(AbstractC3546n<Bitmap> abstractC3546n) {
        this.f14661b = (AbstractC3546n) C3956j.m12961d(abstractC3546n);
    }

    @Override // com.bumptech.glide.load.AbstractC3546n
    /* renamed from: a */
    public AbstractC3658v<C3831c> mo2243a(Context context, AbstractC3658v<C3831c> abstractC3658v, int i, int i2) {
        C3831c c3831c = abstractC3658v.get();
        AbstractC3658v<Bitmap> c3775e = new C3775e(c3831c.m13384e(), ComponentCallbacks2C3436c.m14189d(context).m14186g());
        AbstractC3658v<Bitmap> mo2243a = this.f14661b.mo2243a(context, c3775e, i, i2);
        if (!c3775e.equals(mo2243a)) {
            c3775e.recycle();
        }
        c3831c.m13376m(this.f14661b, mo2243a.get());
        return abstractC3658v;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public boolean equals(Object obj) {
        if (obj instanceof C3835f) {
            return this.f14661b.equals(((C3835f) obj).f14661b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public int hashCode() {
        return this.f14661b.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f14661b.updateDiskCacheKey(messageDigest);
    }
}
