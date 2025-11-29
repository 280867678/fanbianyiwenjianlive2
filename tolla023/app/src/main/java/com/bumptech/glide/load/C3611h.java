package com.bumptech.glide.load;

import android.content.Context;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;

/* renamed from: com.bumptech.glide.load.h */
/* loaded from: classes.dex */
public class C3611h<T> implements AbstractC3619n<T> {

    /* renamed from: b */
    private final Collection<? extends AbstractC3619n<T>> f14261b;

    @SafeVarargs
    public C3611h(AbstractC3619n<T>... abstractC3619nArr) {
        if (abstractC3619nArr.length != 0) {
            this.f14261b = Arrays.asList(abstractC3619nArr);
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    @Override // com.bumptech.glide.load.AbstractC3619n
    /* renamed from: a */
    public AbstractC3731v<T> mo2372a(Context context, AbstractC3731v<T> abstractC3731v, int i, int i2) {
        AbstractC3731v<T> abstractC3731v2 = abstractC3731v;
        for (AbstractC3619n<T> abstractC3619n : this.f14261b) {
            AbstractC3731v<T> mo2372a = abstractC3619n.mo2372a(context, abstractC3731v2, i, i2);
            if (abstractC3731v2 != null && !abstractC3731v2.equals(abstractC3731v) && !abstractC3731v2.equals(mo2372a)) {
                abstractC3731v2.recycle();
            }
            abstractC3731v2 = mo2372a;
        }
        return abstractC3731v2;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public boolean equals(Object obj) {
        if (obj instanceof C3611h) {
            return this.f14261b.equals(((C3611h) obj).f14261b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public int hashCode() {
        return this.f14261b.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        for (AbstractC3619n<T> abstractC3619n : this.f14261b) {
            abstractC3619n.updateDiskCacheKey(messageDigest);
        }
    }
}
