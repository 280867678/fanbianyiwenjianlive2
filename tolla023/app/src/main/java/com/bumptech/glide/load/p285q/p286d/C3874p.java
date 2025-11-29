package com.bumptech.glide.load.p285q.p286d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.load.AbstractC3619n;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.q.d.p */
/* loaded from: classes.dex */
public class C3874p implements AbstractC3619n<Drawable> {

    /* renamed from: b */
    private final AbstractC3619n<Bitmap> f14771b;

    /* renamed from: c */
    private final boolean f14772c;

    public C3874p(AbstractC3619n<Bitmap> abstractC3619n, boolean z) {
        this.f14771b = abstractC3619n;
        this.f14772c = z;
    }

    /* renamed from: c */
    private AbstractC3731v<Drawable> m14367c(Context context, AbstractC3731v<Bitmap> abstractC3731v) {
        return C3882v.m14346d(context.getResources(), abstractC3731v);
    }

    @Override // com.bumptech.glide.load.AbstractC3619n
    /* renamed from: a */
    public AbstractC3731v<Drawable> mo2372a(Context context, AbstractC3731v<Drawable> abstractC3731v, int i, int i2) {
        AbstractC3632e m15097g = ComponentCallbacks2C3509c.m15100d(context).m15097g();
        Drawable drawable = abstractC3731v.get();
        AbstractC3731v<Bitmap> m14371a = C3872o.m14371a(m15097g, drawable, i, i2);
        if (m14371a != null) {
            AbstractC3731v<Bitmap> mo2372a = this.f14771b.mo2372a(context, m14371a, i, i2);
            if (!mo2372a.equals(m14371a)) {
                return m14367c(context, mo2372a);
            }
            mo2372a.recycle();
            return abstractC3731v;
        } else if (!this.f14772c) {
            return abstractC3731v;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    /* renamed from: b */
    public AbstractC3619n<BitmapDrawable> m14368b() {
        return this;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public boolean equals(Object obj) {
        if (obj instanceof C3874p) {
            return this.f14771b.equals(((C3874p) obj).f14771b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public int hashCode() {
        return this.f14771b.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f14771b.updateDiskCacheKey(messageDigest);
    }
}
