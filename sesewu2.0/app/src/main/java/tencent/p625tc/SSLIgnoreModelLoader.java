package tencent.p625tc;

import java.io.InputStream;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.GlideUrl;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;

/* renamed from: tencent.tc.a */
/* loaded from: classes.dex */
public class SSLIgnoreModelLoader implements ModelLoader<GlideUrl, InputStream> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f20601a;

    /* compiled from: SSLIgnoreModelLoader.java */
    /* renamed from: tencent.tc.a$a */
    /* loaded from: classes.dex */
    public static class C5443a implements ModelLoaderFactory<GlideUrl, InputStream> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f20602b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f20603a;

        public C5443a() {
            if (f20602b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f20602b == null) {
                        f20602b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f20603a = f20602b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<GlideUrl, InputStream> mo97b(MultiModelLoaderFactory rVar) {
            return new SSLIgnoreModelLoader(this.f20603a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public SSLIgnoreModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f20601a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<InputStream> mo99a(GlideUrl gVar, int i, int i2, Options oVar) {
        GlideUrl gVar2 = gVar;
        return new ModelLoader.C3364a<>(gVar2, new SSLIgnoreStreamFetcher(this.f20601a, gVar2));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo98b(GlideUrl gVar) {
        return true;
    }
}
