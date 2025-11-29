package com.bumptech.glide.load.k;

import android.net.Uri;
import androidx.annotation.NonNull;
import c.a.b.c.b;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.k.n;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: UrlUriLoader.java */
/* loaded from: classes.dex */
public class x<Data> implements n<Uri, Data> {

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f3998b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", b.f2582a)));

    /* renamed from: a  reason: collision with root package name */
    private final n<g, Data> f3999a;

    /* compiled from: UrlUriLoader.java */
    /* loaded from: classes.dex */
    public static class a implements o<Uri, InputStream> {
        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<Uri, InputStream> a(r rVar) {
            return new x(rVar.a(g.class, InputStream.class));
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }
    }

    public x(n<g, Data> nVar) {
        this.f3999a = nVar;
    }

    public n.a<Data> a(@NonNull Uri uri, int i, int i2, @NonNull f fVar) {
        return this.f3999a.a(new g(uri.toString()), i, i2, fVar);
    }

    public boolean a(@NonNull Uri uri) {
        return f3998b.contains(uri.getScheme());
    }
}
