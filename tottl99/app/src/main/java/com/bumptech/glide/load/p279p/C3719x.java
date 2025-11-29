package com.bumptech.glide.load.p279p;

import android.net.Uri;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.p.x */
/* loaded from: classes.dex */
public class C3719x<Data> implements AbstractC3689n<Uri, Data> {

    /* renamed from: a */
    private static final Set<String> f14494a = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* renamed from: b */
    private final AbstractC3689n<C3675g, Data> f14495b;

    /* renamed from: com.bumptech.glide.load.p.x$a */
    /* loaded from: classes.dex */
    public static class C3720a implements AbstractC3691o<Uri, InputStream> {
        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Uri, InputStream> mo13260b(C3697r c3697r) {
            return new C3719x(c3697r.mo13316d(C3675g.class, InputStream.class));
        }
    }

    public C3719x(AbstractC3689n<C3675g, Data> abstractC3689n) {
        this.f14495b = abstractC3689n;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<Data> mo13256b(Uri uri, int i, int i2, C3524j c3524j) {
        return this.f14495b.mo13256b(new C3675g(uri.toString()), i, i2, c3524j);
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: d */
    public boolean mo13255a(Uri uri) {
        return f14494a.contains(uri.getScheme());
    }
}
