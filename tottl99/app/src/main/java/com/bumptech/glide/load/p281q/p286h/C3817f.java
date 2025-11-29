package com.bumptech.glide.load.p281q.p286h;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.load.AbstractC3528n;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p281q.p282d.C3757e;
import com.bumptech.glide.p296t.C3938j;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.q.h.f */
/* loaded from: classes.dex */
public class C3817f implements AbstractC3528n<C3813c> {

    /* renamed from: b */
    private final AbstractC3528n<Bitmap> f14655b;

    public C3817f(AbstractC3528n<Bitmap> abstractC3528n) {
        this.f14655b = (AbstractC3528n) C3938j.m17439d(abstractC3528n);
    }

    @Override // com.bumptech.glide.load.AbstractC3528n
    /* renamed from: a */
    public AbstractC3640v<C3813c> mo12995a(Context context, AbstractC3640v<C3813c> abstractC3640v, int i, int i2) {
        C3813c c3813c = abstractC3640v.get();
        AbstractC3640v<Bitmap> c3757e = new C3757e(c3813c.mo13444e(), ComponentCallbacks2C3418c.m15641d(context).mo12715g());
        AbstractC3640v<Bitmap> mo12995a = this.f14655b.mo12995a(context, c3757e, i, i2);
        if (!c3757e.equals(mo12995a)) {
            c3757e.recycle();
        }
        c3813c.mo13454m(this.f14655b, mo12995a.get());
        return abstractC3640v;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public boolean equals(Object obj) {
        if (obj instanceof C3817f) {
            return this.f14655b.equals(((C3817f) obj).f14655b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public int hashCode() {
        return this.f14655b.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f14655b.updateDiskCacheKey(messageDigest);
    }
}
