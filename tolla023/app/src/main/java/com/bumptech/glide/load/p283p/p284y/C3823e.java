package com.bumptech.glide.load.p283p.p284y;

import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.load.p283p.AbstractC3782o;
import com.bumptech.glide.load.p283p.C3766g;
import com.bumptech.glide.load.p283p.C3788r;
import java.io.InputStream;
import java.net.URL;

/* renamed from: com.bumptech.glide.load.p.y.e */
/* loaded from: classes.dex */
public class C3823e implements AbstractC3780n<URL, InputStream> {

    /* renamed from: a */
    private final AbstractC3780n<C3766g, InputStream> f14699a;

    /* renamed from: com.bumptech.glide.load.p.y.e$a */
    /* loaded from: classes.dex */
    public static class C3824a implements AbstractC3782o<URL, InputStream> {
        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<URL, InputStream> mo8349b(C3788r c3788r) {
            return new C3823e(c3788r.m14497d(C3766g.class, InputStream.class));
        }
    }

    public C3823e(AbstractC3780n<C3766g, InputStream> abstractC3780n) {
        this.f14699a = abstractC3780n;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<InputStream> mo8352b(URL url, int i, int i2, C3615j c3615j) {
        return this.f14699a.mo8352b(new C3766g(url), i, i2, c3615j);
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: d */
    public boolean mo8353a(URL url) {
        return true;
    }
}
