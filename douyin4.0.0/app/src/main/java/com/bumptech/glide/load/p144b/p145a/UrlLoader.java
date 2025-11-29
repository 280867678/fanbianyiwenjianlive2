package com.bumptech.glide.load.p144b.p145a;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p144b.GlideUrl;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.load.p144b.ModelLoaderFactory;
import com.bumptech.glide.load.p144b.MultiModelLoaderFactory;
import java.io.InputStream;
import java.net.URL;

/* renamed from: com.bumptech.glide.load.b.a.g */
/* loaded from: classes.dex */
public class UrlLoader implements ModelLoader<URL, InputStream> {

    /* renamed from: a */
    private final ModelLoader<GlideUrl, InputStream> f13301a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull URL url) {
        return true;
    }

    public UrlLoader(ModelLoader<GlideUrl, InputStream> nVar) {
        this.f13301a = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<InputStream> mo11769a(@NonNull URL url, int i, int i2, @NonNull Options fVar) {
        return this.f13301a.mo11769a(new GlideUrl(url), i, i2, fVar);
    }

    /* compiled from: UrlLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a.g$a */
    /* loaded from: classes.dex */
    public static class C2071a implements ModelLoaderFactory<URL, InputStream> {
        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<URL, InputStream> mo11767a(MultiModelLoaderFactory rVar) {
            return new UrlLoader(rVar.m28299b(GlideUrl.class, InputStream.class));
        }
    }
}
