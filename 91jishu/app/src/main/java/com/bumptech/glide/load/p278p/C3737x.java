package com.bumptech.glide.load.p278p;

import android.net.Uri;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.p.x */
/* loaded from: classes.dex */
public class C3737x<Data> implements AbstractC3707n<Uri, Data> {

    /* renamed from: a */
    private static final Set<String> f14500a = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* renamed from: b */
    private final AbstractC3707n<C3693g, Data> f14501b;

    /* renamed from: com.bumptech.glide.load.p.x$a */
    /* loaded from: classes.dex */
    public static class C3738a implements AbstractC3709o<Uri, InputStream> {
        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Uri, InputStream> mo7540b(C3715r c3715r) {
            return new C3737x(c3715r.m13586d(C3693g.class, InputStream.class));
        }
    }

    public C3737x(AbstractC3707n<C3693g, Data> abstractC3707n) {
        this.f14501b = abstractC3707n;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<Data> mo7543b(Uri uri, int i, int i2, C3542j c3542j) {
        return this.f14501b.mo7543b(new C3693g(uri.toString()), i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: d */
    public boolean mo7544a(Uri uri) {
        return f14500a.contains(uri.getScheme());
    }
}
