package com.bumptech.glide.load.p137b.p138a;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p137b.GlideUrl;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.load.p137b.ModelLoaderFactory;
import com.bumptech.glide.load.p137b.MultiModelLoaderFactory;
import java.io.InputStream;
import java.net.URL;

/* renamed from: com.bumptech.glide.load.b.a.g */
/* loaded from: classes.dex */
public class UrlLoader implements ModelLoader<URL, InputStream> {

    /* renamed from: a */
    private final ModelLoader<GlideUrl, InputStream> f11557a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull URL url) {
        return true;
    }

    public UrlLoader(ModelLoader<GlideUrl, InputStream> nVar) {
        this.f11557a = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<InputStream> mo9389a(@NonNull URL url, int i, int i2, @NonNull Options fVar) {
        return this.f11557a.mo9389a(new GlideUrl(url), i, i2, fVar);
    }

    /* compiled from: UrlLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a.g$a */
    /* loaded from: classes.dex */
    public static class C1787a implements ModelLoaderFactory<URL, InputStream> {
        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<URL, InputStream> mo9387a(MultiModelLoaderFactory rVar) {
            return new UrlLoader(rVar.m25166b(GlideUrl.class, InputStream.class));
        }
    }
}
