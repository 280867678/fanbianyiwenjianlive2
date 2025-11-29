package tencent.p501pc;

import java.nio.ByteBuffer;
import tencent.p086c3.ObjectKey;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;

/* renamed from: tencent.pc.a */
/* loaded from: classes.dex */
public class LSJModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f17184a;

    /* compiled from: LSJModelLoader.java */
    /* renamed from: tencent.pc.a$a */
    /* loaded from: classes.dex */
    public static class C4309a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f17185b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f17186a;

        public C4309a() {
            if (f17185b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f17185b == null) {
                        f17185b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f17186a = f17185b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new LSJModelLoader(this.f17186a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public LSJModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f17184a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        return new ModelLoader.C3364a<>(new ObjectKey(str2), new LSJStreamFetcher(this.f17184a, str2.substring(8)));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        return str.startsWith("LSJ_IMG:");
    }
}
