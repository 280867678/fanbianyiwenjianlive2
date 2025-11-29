package tencent.p718wc;

import java.nio.ByteBuffer;
import tencent.p086c3.ObjectKey;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;

/* renamed from: tencent.wc.b */
/* loaded from: classes.dex */
public class TianMeiFakeModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f23692a;

    /* compiled from: TianMeiFakeModelLoader.java */
    /* renamed from: tencent.wc.b$a */
    /* loaded from: classes.dex */
    public static class C6185a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f23693b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f23694a;

        public C6185a() {
            if (f23693b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f23693b == null) {
                        f23693b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f23694a = f23693b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new TianMeiFakeModelLoader(this.f23694a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public TianMeiFakeModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f23692a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        return new ModelLoader.C3364a<>(new ObjectKey(str2), new TianMeiFakeStreamFetcher(this.f23692a, str2.substring(20)));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        return str.startsWith("TianMeiFake20211213:");
    }
}
