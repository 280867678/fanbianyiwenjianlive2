package tencent.p346kc;

import java.nio.ByteBuffer;
import tencent.p086c3.ObjectKey;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;

/* renamed from: tencent.kc.a */
/* loaded from: classes.dex */
public class BLModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f12778a;

    /* compiled from: BLModelLoader.java */
    /* renamed from: tencent.kc.a$a */
    /* loaded from: classes.dex */
    public static class C2886a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f12779b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f12780a;

        public C2886a() {
            if (f12779b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f12779b == null) {
                        f12779b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f12780a = f12779b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new BLModelLoader(this.f12780a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public BLModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f12778a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        return new ModelLoader.C3364a<>(new ObjectKey(str2), new BLStreamFetcher(this.f12778a, str2.substring(9)));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        return str.startsWith("BL210526:");
    }
}
