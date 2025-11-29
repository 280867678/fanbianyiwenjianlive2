package com.bumptech.glide.load.p283p;

import android.net.Uri;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.p.x */
/* loaded from: classes.dex */
public class C3810x<Data> implements AbstractC3780n<Uri, Data> {

    /* renamed from: a */
    private static final Set<String> f14673a = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* renamed from: b */
    private final AbstractC3780n<C3766g, Data> f14674b;

    /* renamed from: com.bumptech.glide.load.p.x$a */
    /* loaded from: classes.dex */
    public static class C3811a implements AbstractC3782o<Uri, InputStream> {
        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Uri, InputStream> mo8349b(C3788r c3788r) {
            return new C3810x(c3788r.m14497d(C3766g.class, InputStream.class));
        }
    }

    public C3810x(AbstractC3780n<C3766g, Data> abstractC3780n) {
        this.f14674b = abstractC3780n;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<Data> mo8352b(Uri uri, int i, int i2, C3615j c3615j) {
        return this.f14674b.mo8352b(new C3766g(uri.toString()), i, i2, c3615j);
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: d */
    public boolean mo8353a(Uri uri) {
        return f14673a.contains(uri.getScheme());
    }
}
