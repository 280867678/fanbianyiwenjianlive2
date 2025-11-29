package tencent.p284ic;

import java.nio.ByteBuffer;
import tencent.p086c3.ObjectKey;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;

/* renamed from: tencent.ic.a */
/* loaded from: classes.dex */
public class BangBangTangModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f10808a;

    /* compiled from: BangBangTangModelLoader.java */
    /* renamed from: tencent.ic.a$a */
    /* loaded from: classes.dex */
    public static class C2389a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f10809b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f10810a;

        public C2389a() {
            if (f10809b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f10809b == null) {
                        f10809b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f10810a = f10809b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new BangBangTangModelLoader(this.f10810a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public BangBangTangModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f10808a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        return new ModelLoader.C3364a<>(new ObjectKey(str2), new BangbangTangStreamFetcher(this.f10808a, str2.substring(19)));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        return str.contains("BangBangTang220406:");
    }
}
