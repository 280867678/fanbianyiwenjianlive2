package tencent.p563rc;

import java.nio.ByteBuffer;
import tencent.p086c3.ObjectKey;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;

/* renamed from: tencent.rc.a */
/* loaded from: classes.dex */
public class MeiMengModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f19856a;

    /* compiled from: MeiMengModelLoader.java */
    /* renamed from: tencent.rc.a$a */
    /* loaded from: classes.dex */
    public static class C5147a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f19857b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f19858a;

        public C5147a() {
            if (f19857b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f19857b == null) {
                        f19857b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f19858a = f19857b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new MeiMengModelLoader(this.f19858a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public MeiMengModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f19856a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        return new ModelLoader.C3364a<>(new ObjectKey(str2), new MeiMengStreamFetcher(this.f19856a, str2.substring(8)));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        return str.startsWith("MEIMENG:");
    }
}
