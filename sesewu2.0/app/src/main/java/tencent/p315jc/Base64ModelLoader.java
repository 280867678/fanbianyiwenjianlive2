package tencent.p315jc;

import java.nio.ByteBuffer;
import tencent.p086c3.ObjectKey;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;

/* renamed from: tencent.jc.b */
/* loaded from: classes.dex */
public class Base64ModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f11765a;

    /* compiled from: Base64ModelLoader.java */
    /* renamed from: tencent.jc.b$a */
    /* loaded from: classes.dex */
    public static class C2641a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f11766b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f11767a;

        public C2641a() {
            if (f11766b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f11766b == null) {
                        f11766b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f11767a = f11766b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new Base64ModelLoader(this.f11767a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public Base64ModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f11765a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        return new ModelLoader.C3364a<>(new ObjectKey(str2), new Base64StreamFetcher(this.f11765a, str2.substring(15)));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        return str.contains("BASE6420211125:");
    }
}
