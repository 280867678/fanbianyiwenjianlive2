package tencent.p460o2;

import java.io.InputStream;
import java.net.URL;
import tencent.p212g2.Options;
import tencent.p429n2.GlideUrl;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;

/* renamed from: tencent.o2.e */
/* loaded from: classes.dex */
public class UrlLoader implements ModelLoader<URL, InputStream> {

    /* renamed from: a */
    public final ModelLoader<GlideUrl, InputStream> f15441a;

    /* compiled from: UrlLoader.java */
    /* renamed from: tencent.o2.e$a */
    /* loaded from: classes.dex */
    public static class C3651a implements ModelLoaderFactory<URL, InputStream> {
        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<URL, InputStream> mo97b(MultiModelLoaderFactory rVar) {
            return new UrlLoader(rVar.m6882c(GlideUrl.class, InputStream.class));
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public UrlLoader(ModelLoader<GlideUrl, InputStream> nVar) {
        this.f15441a = nVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<InputStream> mo99a(URL url, int i, int i2, Options oVar) {
        return this.f15441a.mo99a(new GlideUrl(url), i, i2, oVar);
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo98b(URL url) {
        return true;
    }
}
