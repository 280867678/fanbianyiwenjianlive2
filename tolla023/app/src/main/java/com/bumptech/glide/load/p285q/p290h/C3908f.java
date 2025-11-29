package com.bumptech.glide.load.p285q.p290h;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.load.AbstractC3619n;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p285q.p286d.C3848e;
import com.bumptech.glide.p300t.C4029j;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.q.h.f */
/* loaded from: classes.dex */
public class C3908f implements AbstractC3619n<C3904c> {

    /* renamed from: b */
    private final AbstractC3619n<Bitmap> f14834b;

    public C3908f(AbstractC3619n<Bitmap> abstractC3619n) {
        this.f14834b = (AbstractC3619n) C4029j.m13872d(abstractC3619n);
    }

    @Override // com.bumptech.glide.load.AbstractC3619n
    /* renamed from: a */
    public AbstractC3731v<C3904c> mo2372a(Context context, AbstractC3731v<C3904c> abstractC3731v, int i, int i2) {
        C3904c c3904c = abstractC3731v.get();
        AbstractC3731v<Bitmap> c3848e = new C3848e(c3904c.m14295e(), ComponentCallbacks2C3509c.m15100d(context).m15097g());
        AbstractC3731v<Bitmap> mo2372a = this.f14834b.mo2372a(context, c3848e, i, i2);
        if (!c3848e.equals(mo2372a)) {
            c3848e.recycle();
        }
        c3904c.m14287m(this.f14834b, mo2372a.get());
        return abstractC3731v;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public boolean equals(Object obj) {
        if (obj instanceof C3908f) {
            return this.f14834b.equals(((C3908f) obj).f14834b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public int hashCode() {
        return this.f14834b.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f14834b.updateDiskCacheKey(messageDigest);
    }
}
