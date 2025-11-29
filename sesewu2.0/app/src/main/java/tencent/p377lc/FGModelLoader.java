package tencent.p377lc;

import java.nio.ByteBuffer;
import tencent.p086c3.ObjectKey;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;

/* renamed from: tencent.lc.a */
/* loaded from: classes.dex */
public class FGModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f13262a;

    /* compiled from: FGModelLoader.java */
    /* renamed from: tencent.lc.a$a */
    /* loaded from: classes.dex */
    public static class C3074a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f13263b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f13264a;

        public C3074a() {
            if (f13263b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f13263b == null) {
                        f13263b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f13264a = f13263b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new FGModelLoader(this.f13264a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public FGModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f13262a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        return new ModelLoader.C3364a<>(new ObjectKey(str2), new FGStreamFetcher(this.f13262a, str2.substring(10)));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        return str.startsWith("FiftyGrey:");
    }
}
