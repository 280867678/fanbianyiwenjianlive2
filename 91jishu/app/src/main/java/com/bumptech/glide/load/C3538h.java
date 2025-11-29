package com.bumptech.glide.load;

import android.content.Context;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;

/* renamed from: com.bumptech.glide.load.h */
/* loaded from: classes.dex */
public class C3538h<T> implements AbstractC3546n<T> {

    /* renamed from: b */
    private final Collection<? extends AbstractC3546n<T>> f14088b;

    @SafeVarargs
    public C3538h(AbstractC3546n<T>... abstractC3546nArr) {
        if (abstractC3546nArr.length != 0) {
            this.f14088b = Arrays.asList(abstractC3546nArr);
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    @Override // com.bumptech.glide.load.AbstractC3546n
    /* renamed from: a */
    public AbstractC3658v<T> mo2243a(Context context, AbstractC3658v<T> abstractC3658v, int i, int i2) {
        AbstractC3658v<T> abstractC3658v2 = abstractC3658v;
        for (AbstractC3546n<T> abstractC3546n : this.f14088b) {
            AbstractC3658v<T> mo2243a = abstractC3546n.mo2243a(context, abstractC3658v2, i, i2);
            if (abstractC3658v2 != null && !abstractC3658v2.equals(abstractC3658v) && !abstractC3658v2.equals(mo2243a)) {
                abstractC3658v2.recycle();
            }
            abstractC3658v2 = mo2243a;
        }
        return abstractC3658v2;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public boolean equals(Object obj) {
        if (obj instanceof C3538h) {
            return this.f14088b.equals(((C3538h) obj).f14088b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public int hashCode() {
        return this.f14088b.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        for (AbstractC3546n<T> abstractC3546n : this.f14088b) {
            abstractC3546n.updateDiskCacheKey(messageDigest);
        }
    }
}
