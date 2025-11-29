package com.bumptech.glide.load.p285q;

import android.content.Context;
import com.bumptech.glide.load.AbstractC3619n;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.q.c */
/* loaded from: classes.dex */
public final class C3829c<T> implements AbstractC3619n<T> {

    /* renamed from: b */
    private static final AbstractC3619n<?> f14710b = new C3829c();

    private C3829c() {
    }

    /* renamed from: b */
    public static <T> C3829c<T> m14457b() {
        return (C3829c) f14710b;
    }

    @Override // com.bumptech.glide.load.AbstractC3619n
    /* renamed from: a */
    public AbstractC3731v<T> mo2372a(Context context, AbstractC3731v<T> abstractC3731v, int i, int i2) {
        return abstractC3731v;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
    }
}
