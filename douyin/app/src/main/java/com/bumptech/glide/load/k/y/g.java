package com.bumptech.glide.load.k.y;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.k.n;
import com.bumptech.glide.load.k.o;
import com.bumptech.glide.load.k.r;
import java.io.InputStream;
import java.net.URL;

/* compiled from: UrlLoader.java */
/* loaded from: classes.dex */
public class g implements n<URL, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final n<com.bumptech.glide.load.k.g, InputStream> f4017a;

    /* compiled from: UrlLoader.java */
    /* loaded from: classes.dex */
    public static class a implements o<URL, InputStream> {
        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<URL, InputStream> a(r rVar) {
            return new g(rVar.a(com.bumptech.glide.load.k.g.class, InputStream.class));
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }
    }

    public g(n<com.bumptech.glide.load.k.g, InputStream> nVar) {
        this.f4017a = nVar;
    }

    public boolean a(@NonNull URL url) {
        return true;
    }

    public n.a<InputStream> a(@NonNull URL url, int i, int i2, @NonNull f fVar) {
        return this.f4017a.a(new com.bumptech.glide.load.k.g(url), i, i2, fVar);
    }
}
