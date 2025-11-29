package com.bumptech.glide.load.p280q.p281d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.load.AbstractC3546n;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.q.d.p */
/* loaded from: classes.dex */
public class C3801p implements AbstractC3546n<Drawable> {

    /* renamed from: b */
    private final AbstractC3546n<Bitmap> f14598b;

    /* renamed from: c */
    private final boolean f14599c;

    public C3801p(AbstractC3546n<Bitmap> abstractC3546n, boolean z) {
        this.f14598b = abstractC3546n;
        this.f14599c = z;
    }

    /* renamed from: c */
    private AbstractC3658v<Drawable> m13456c(Context context, AbstractC3658v<Bitmap> abstractC3658v) {
        return C3809v.m13435d(context.getResources(), abstractC3658v);
    }

    @Override // com.bumptech.glide.load.AbstractC3546n
    /* renamed from: a */
    public AbstractC3658v<Drawable> mo2243a(Context context, AbstractC3658v<Drawable> abstractC3658v, int i, int i2) {
        AbstractC3559e m14186g = ComponentCallbacks2C3436c.m14189d(context).m14186g();
        Drawable drawable = abstractC3658v.get();
        AbstractC3658v<Bitmap> m13460a = C3799o.m13460a(m14186g, drawable, i, i2);
        if (m13460a != null) {
            AbstractC3658v<Bitmap> mo2243a = this.f14598b.mo2243a(context, m13460a, i, i2);
            if (!mo2243a.equals(m13460a)) {
                return m13456c(context, mo2243a);
            }
            mo2243a.recycle();
            return abstractC3658v;
        } else if (!this.f14599c) {
            return abstractC3658v;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    /* renamed from: b */
    public AbstractC3546n<BitmapDrawable> m13457b() {
        return this;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public boolean equals(Object obj) {
        if (obj instanceof C3801p) {
            return this.f14598b.equals(((C3801p) obj).f14598b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public int hashCode() {
        return this.f14598b.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f14598b.updateDiskCacheKey(messageDigest);
    }
}
