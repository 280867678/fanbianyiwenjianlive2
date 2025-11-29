package tencent.p656uc;

import java.nio.ByteBuffer;
import tencent.p086c3.ObjectKey;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;

/* renamed from: tencent.uc.b */
/* loaded from: classes.dex */
public class QKModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f21277a;

    /* compiled from: QKModelLoader.java */
    /* renamed from: tencent.uc.b$a */
    /* loaded from: classes.dex */
    public static class C5586a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f21278b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f21279a;

        public C5586a() {
            if (f21278b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f21278b == null) {
                        f21278b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f21279a = f21278b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new QKModelLoader(this.f21279a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public QKModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f21277a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        return new ModelLoader.C3364a<>(new ObjectKey(str2), new QKStreamFetcher(this.f21277a, str2.substring(11)));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        return str.startsWith("QK20210831:");
    }
}
