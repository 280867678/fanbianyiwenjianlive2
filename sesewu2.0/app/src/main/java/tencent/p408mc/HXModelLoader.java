package tencent.p408mc;

import java.nio.ByteBuffer;
import tencent.p086c3.ObjectKey;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;

/* renamed from: tencent.mc.a */
/* loaded from: classes.dex */
public class HXModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f13724a;

    /* compiled from: HXModelLoader.java */
    /* renamed from: tencent.mc.a$a */
    /* loaded from: classes.dex */
    public static class C3229a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f13725b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f13726a;

        public C3229a() {
            if (f13725b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f13725b == null) {
                        f13725b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f13726a = f13725b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new HXModelLoader(this.f13726a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public HXModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f13724a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        return new ModelLoader.C3364a<>(new ObjectKey(str2), new HXStreamFetcher(this.f13724a, str2.substring(9)));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        return str.contains("HX210625:");
    }
}
