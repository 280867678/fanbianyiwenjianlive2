package com.bumptech.glide.load.p281q.p282d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.load.AbstractC3528n;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.q.d.p */
/* loaded from: classes.dex */
public class C3783p implements AbstractC3528n<Drawable> {

    /* renamed from: b */
    private final AbstractC3528n<Bitmap> f14592b;

    /* renamed from: c */
    private final boolean f14593c;

    public C3783p(AbstractC3528n<Bitmap> abstractC3528n, boolean z) {
        this.f14592b = abstractC3528n;
        this.f14593c = z;
    }

    /* renamed from: c */
    private AbstractC3640v<Drawable> m16779c(Context context, AbstractC3640v<Bitmap> abstractC3640v) {
        return C3791v.m16811d(context.getResources(), abstractC3640v);
    }

    @Override // com.bumptech.glide.load.AbstractC3528n
    /* renamed from: a */
    public AbstractC3640v<Drawable> mo12995a(Context context, AbstractC3640v<Drawable> abstractC3640v, int i, int i2) {
        AbstractC3541e mo12715g = ComponentCallbacks2C3418c.m15641d(context).mo12715g();
        Drawable drawable = abstractC3640v.get();
        AbstractC3640v<Bitmap> m16776a = C3781o.m16776a(mo12715g, drawable, i, i2);
        if (m16776a != null) {
            AbstractC3640v<Bitmap> mo12995a = this.f14592b.mo12995a(context, m16776a, i, i2);
            if (!mo12995a.equals(m16776a)) {
                return m16779c(context, mo12995a);
            }
            mo12995a.recycle();
            return abstractC3640v;
        } else if (!this.f14593c) {
            return abstractC3640v;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    /* renamed from: b */
    public AbstractC3528n<BitmapDrawable> mo13391b() {
        return this;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public boolean equals(Object obj) {
        if (obj instanceof C3783p) {
            return this.f14592b.equals(((C3783p) obj).f14592b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public int hashCode() {
        return this.f14592b.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f14592b.updateDiskCacheKey(messageDigest);
    }
}
