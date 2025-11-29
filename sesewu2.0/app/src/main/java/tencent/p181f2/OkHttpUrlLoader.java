package tencent.p181f2;

import java.io.InputStream;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.OkHttpClient;
import tencent.p429n2.GlideUrl;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;

/* renamed from: tencent.f2.c */
/* loaded from: classes.dex */
public class OkHttpUrlLoader implements ModelLoader<GlideUrl, InputStream> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f8747a;

    /* compiled from: OkHttpUrlLoader.java */
    /* renamed from: tencent.f2.c$a */
    /* loaded from: classes.dex */
    public static class C1827a implements ModelLoaderFactory<GlideUrl, InputStream> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f8748b;

        /* renamed from: a */
        public final AbstractC2791i.AbstractC2792a f8749a;

        public C1827a() {
            if (f8748b == null) {
                synchronized (C1827a.class) {
                    if (f8748b == null) {
                        f8748b = new OkHttpClient();
                    }
                }
            }
            this.f8749a = f8748b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<GlideUrl, InputStream> mo97b(MultiModelLoaderFactory rVar) {
            return new OkHttpUrlLoader(this.f8749a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public OkHttpUrlLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f8747a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<InputStream> mo99a(GlideUrl gVar, int i, int i2, Options oVar) {
        GlideUrl gVar2 = gVar;
        return new ModelLoader.C3364a<>(gVar2, new OkHttpStreamFetcher(this.f8747a, gVar2));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo98b(GlideUrl gVar) {
        return true;
    }
}
