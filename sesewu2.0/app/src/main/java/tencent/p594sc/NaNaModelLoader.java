package tencent.p594sc;

import java.nio.ByteBuffer;
import tencent.p086c3.ObjectKey;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;

/* renamed from: tencent.sc.b */
/* loaded from: classes.dex */
public class NaNaModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f20211a;

    /* compiled from: NaNaModelLoader.java */
    /* renamed from: tencent.sc.b$a */
    /* loaded from: classes.dex */
    public static class C5272a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f20212b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f20213a;

        public C5272a() {
            if (f20212b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f20212b == null) {
                        f20212b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f20213a = f20212b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new NaNaModelLoader(this.f20213a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public NaNaModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f20211a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        return new ModelLoader.C3364a<>(new ObjectKey(str2), new NaNaStreamFetcher(this.f20211a, str2.substring(11)));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        return str.contains("NaNa210624:");
    }
}
