package tencent.p470oc;

import java.nio.ByteBuffer;
import tencent.p086c3.ObjectKey;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;

/* renamed from: tencent.oc.b */
/* loaded from: classes.dex */
public class KuaiGouModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f16372a;

    /* compiled from: KuaiGouModelLoader.java */
    /* renamed from: tencent.oc.b$a */
    /* loaded from: classes.dex */
    public static class C4104a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f16373b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f16374a;

        public C4104a() {
            if (f16373b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f16373b == null) {
                        f16373b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f16374a = f16373b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new KuaiGouModelLoader(this.f16374a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public KuaiGouModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f16372a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        return new ModelLoader.C3364a<>(new ObjectKey(str2), new KuaiGouStreamFetcher(this.f16372a, str2.substring(16)));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        return str.contains("KuaiGou20220413:");
    }
}
