package tencent.p749xc;

import java.nio.ByteBuffer;
import tencent.p086c3.ObjectKey;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;

/* renamed from: tencent.xc.b */
/* loaded from: classes.dex */
public class XiaoHuangShuModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f25394a;

    /* compiled from: XiaoHuangShuModelLoader.java */
    /* renamed from: tencent.xc.b$a */
    /* loaded from: classes.dex */
    public static class C6752a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f25395b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f25396a;

        public C6752a() {
            if (f25395b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f25395b == null) {
                        f25395b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f25396a = f25395b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new XiaoHuangShuModelLoader(this.f25396a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public XiaoHuangShuModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f25394a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        return new ModelLoader.C3364a<>(new ObjectKey(str2), new XiaoHuangShuStreamFetcher(this.f25394a, str2.substring(19)));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        return str.contains("XiaoHuangShu220117:");
    }
}
