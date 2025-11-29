package com.bumptech.glide.load;

import android.content.Context;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;

/* renamed from: com.bumptech.glide.load.h */
/* loaded from: classes.dex */
public class C3520h<T> implements AbstractC3528n<T> {

    /* renamed from: b */
    private final Collection<? extends AbstractC3528n<T>> f14082b;

    @SafeVarargs
    public C3520h(AbstractC3528n<T>... abstractC3528nArr) {
        if (abstractC3528nArr.length != 0) {
            this.f14082b = Arrays.asList(abstractC3528nArr);
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    @Override // com.bumptech.glide.load.AbstractC3528n
    /* renamed from: a */
    public AbstractC3640v<T> mo12995a(Context context, AbstractC3640v<T> abstractC3640v, int i, int i2) {
        AbstractC3640v<T> abstractC3640v2 = abstractC3640v;
        for (AbstractC3528n<T> abstractC3528n : this.f14082b) {
            AbstractC3640v<T> mo12995a = abstractC3528n.mo12995a(context, abstractC3640v2, i, i2);
            if (abstractC3640v2 != null && !abstractC3640v2.equals(abstractC3640v) && !abstractC3640v2.equals(mo12995a)) {
                abstractC3640v2.recycle();
            }
            abstractC3640v2 = mo12995a;
        }
        return abstractC3640v2;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public boolean equals(Object obj) {
        if (obj instanceof C3520h) {
            return this.f14082b.equals(((C3520h) obj).f14082b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public int hashCode() {
        return this.f14082b.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        for (AbstractC3528n<T> abstractC3528n : this.f14082b) {
            abstractC3528n.updateDiskCacheKey(messageDigest);
        }
    }
}
