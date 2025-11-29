package com.bumptech.glide.load.p250c.p251a;

import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p250c.GlideUrl;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.load.p250c.ModelLoaderFactory;
import com.bumptech.glide.load.p250c.MultiModelLoaderFactory;
import java.io.InputStream;
import java.net.URL;

/* renamed from: com.bumptech.glide.load.c.a.e */
/* loaded from: classes.dex */
public class UrlLoader implements ModelLoader<URL, InputStream> {

    /* renamed from: a */
    private final ModelLoader<GlideUrl, InputStream> f14103a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10694a(URL url) {
        return true;
    }

    public UrlLoader(ModelLoader<GlideUrl, InputStream> nVar) {
        this.f14103a = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2845a<InputStream> mo10693a(URL url, int i, int i2, Options jVar) {
        return this.f14103a.mo10693a(new GlideUrl(url), i, i2, jVar);
    }

    /* compiled from: UrlLoader.java */
    /* renamed from: com.bumptech.glide.load.c.a.e$a */
    /* loaded from: classes.dex */
    public static class C2817a implements ModelLoaderFactory<URL, InputStream> {
        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<URL, InputStream> mo10692a(MultiModelLoaderFactory rVar) {
            return new UrlLoader(rVar.m10721a(GlideUrl.class, InputStream.class));
        }
    }
}
