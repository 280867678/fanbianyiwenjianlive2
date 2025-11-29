package com.bumptech.glide.load.k.y;

import android.net.Uri;
import androidx.annotation.NonNull;
import c.a.b.c.b;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.k.g;
import com.bumptech.glide.load.k.n;
import com.bumptech.glide.load.k.o;
import com.bumptech.glide.load.k.r;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: HttpUriLoader.java */
/* loaded from: classes.dex */
public class c implements n<Uri, InputStream> {

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f4005b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", b.f2582a)));

    /* renamed from: a  reason: collision with root package name */
    private final n<g, InputStream> f4006a;

    /* compiled from: HttpUriLoader.java */
    /* loaded from: classes.dex */
    public static class a implements o<Uri, InputStream> {
        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<Uri, InputStream> a(r rVar) {
            return new c(rVar.a(g.class, InputStream.class));
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }
    }

    public c(n<g, InputStream> nVar) {
        this.f4006a = nVar;
    }

    public n.a<InputStream> a(@NonNull Uri uri, int i, int i2, @NonNull f fVar) {
        return this.f4006a.a(new g(uri.toString()), i, i2, fVar);
    }

    public boolean a(@NonNull Uri uri) {
        return f4005b.contains(uri.getScheme());
    }
}
