package tencent.p811zc;

import java.nio.ByteBuffer;
import tencent.p086c3.ObjectKey;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;

/* renamed from: tencent.zc.c */
/* loaded from: classes.dex */
public class YaBoYuLeModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f27455a;

    /* compiled from: YaBoYuLeModelLoader.java */
    /* renamed from: tencent.zc.c$a */
    /* loaded from: classes.dex */
    public static class C7206a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f27456b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f27457a;

        public C7206a() {
            if (f27456b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f27456b == null) {
                        f27456b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f27457a = f27456b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new YaBoYuLeModelLoader(this.f27457a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public YaBoYuLeModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f27455a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        return new ModelLoader.C3364a<>(new ObjectKey(str2), new YaBoStreamFetcher(this.f27455a, str2.substring(9)));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        return str.startsWith("YABOYULE:");
    }
}
