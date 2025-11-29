package tencent.p687vc;

import java.nio.ByteBuffer;
import tencent.p049at.C0969e;
import tencent.p086c3.ObjectKey;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p212g2.Options;
import tencent.p332jt.AbstractC2791i;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p624tb.RetrofitClient;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: tencent.vc.a */
/* loaded from: classes.dex */
public class RiYeModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f22563a;

    /* compiled from: RiYeModelLoader.java */
    /* renamed from: tencent.vc.a$a */
    /* loaded from: classes.dex */
    public static class C5855a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f22564b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f22565a;

        public C5855a() {
            if (f22564b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f22564b == null) {
                        f22564b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f22565a = f22564b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new RiYeModelLoader(this.f22565a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public RiYeModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f22563a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        ObjectKey bVar = new ObjectKey(str2);
        AbstractC2791i.AbstractC2792a aVar = this.f22563a;
        C5964j.m2153e(str2, "packedUrl");
        String substring = str2.substring(11);
        C5964j.m2154d(substring, "this as java.lang.String).substring(startIndex)");
        return new ModelLoader.C3364a<>(bVar, new RiYeStreamFetcher(aVar, substring));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        String str2 = str;
        C5964j.m2153e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return C0969e.m9850b(str2, "RIYE211114:", false, 2);
    }
}
