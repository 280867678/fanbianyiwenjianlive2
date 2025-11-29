package com.bumptech.glide.load.p280q;

import android.content.Context;
import com.bumptech.glide.load.AbstractC3546n;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.q.c */
/* loaded from: classes.dex */
public final class C3756c<T> implements AbstractC3546n<T> {

    /* renamed from: b */
    private static final AbstractC3546n<?> f14537b = new C3756c();

    private C3756c() {
    }

    /* renamed from: b */
    public static <T> C3756c<T> m13546b() {
        return (C3756c) f14537b;
    }

    @Override // com.bumptech.glide.load.AbstractC3546n
    /* renamed from: a */
    public AbstractC3658v<T> mo2243a(Context context, AbstractC3658v<T> abstractC3658v, int i, int i2) {
        return abstractC3658v;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
    }
}
