package com.bumptech.glide.load.p279p.p280y;

import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.load.p279p.AbstractC3691o;
import com.bumptech.glide.load.p279p.C3675g;
import com.bumptech.glide.load.p279p.C3697r;
import java.io.InputStream;
import java.net.URL;

/* renamed from: com.bumptech.glide.load.p.y.e */
/* loaded from: classes.dex */
public class C3732e implements AbstractC3689n<URL, InputStream> {

    /* renamed from: a */
    private final AbstractC3689n<C3675g, InputStream> f14520a;

    /* renamed from: com.bumptech.glide.load.p.y.e$a */
    /* loaded from: classes.dex */
    public static class C3733a implements AbstractC3691o<URL, InputStream> {
        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<URL, InputStream> mo13260b(C3697r c3697r) {
            return new C3732e(c3697r.mo13316d(C3675g.class, InputStream.class));
        }
    }

    public C3732e(AbstractC3689n<C3675g, InputStream> abstractC3689n) {
        this.f14520a = abstractC3689n;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<InputStream> mo13256b(URL url, int i, int i2, C3524j c3524j) {
        return this.f14520a.mo13256b(new C3675g(url), i, i2, c3524j);
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: d */
    public boolean mo13255a(URL url) {
        return true;
    }
}
