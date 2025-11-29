package com.bumptech.glide.load.p278p.p279y;

import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.load.p278p.AbstractC3709o;
import com.bumptech.glide.load.p278p.C3693g;
import com.bumptech.glide.load.p278p.C3715r;
import java.io.InputStream;
import java.net.URL;

/* renamed from: com.bumptech.glide.load.p.y.e */
/* loaded from: classes.dex */
public class C3750e implements AbstractC3707n<URL, InputStream> {

    /* renamed from: a */
    private final AbstractC3707n<C3693g, InputStream> f14526a;

    /* renamed from: com.bumptech.glide.load.p.y.e$a */
    /* loaded from: classes.dex */
    public static class C3751a implements AbstractC3709o<URL, InputStream> {
        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<URL, InputStream> mo7540b(C3715r c3715r) {
            return new C3750e(c3715r.m13586d(C3693g.class, InputStream.class));
        }
    }

    public C3750e(AbstractC3707n<C3693g, InputStream> abstractC3707n) {
        this.f14526a = abstractC3707n;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<InputStream> mo7543b(URL url, int i, int i2, C3542j c3542j) {
        return this.f14526a.mo7543b(new C3693g(url), i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: d */
    public boolean mo7544a(URL url) {
        return true;
    }
}
