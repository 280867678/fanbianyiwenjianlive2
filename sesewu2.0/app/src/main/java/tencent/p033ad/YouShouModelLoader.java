package tencent.p033ad;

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

/* renamed from: tencent.ad.a */
/* loaded from: classes.dex */
public class YouShouModelLoader implements ModelLoader<String, ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f5461a;

    /* compiled from: YouShouModelLoader.java */
    /* renamed from: tencent.ad.a$a */
    /* loaded from: classes.dex */
    public static class C0870a implements ModelLoaderFactory<String, ByteBuffer> {

        /* renamed from: b */
        public static volatile AbstractC2791i.AbstractC2792a f5462b;

        /* renamed from: a */
        public AbstractC2791i.AbstractC2792a f5463a;

        public C0870a() {
            if (f5462b == null) {
                synchronized (OkHttpUrlLoader.C1827a.class) {
                    if (f5462b == null) {
                        f5462b = RetrofitClient.f20599b;
                    }
                }
            }
            this.f5463a = f5462b;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new YouShouModelLoader(this.f5463a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public YouShouModelLoader(AbstractC2791i.AbstractC2792a aVar) {
        this.f5461a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(String str, int i, int i2, Options oVar) {
        String str2 = str;
        ObjectKey bVar = new ObjectKey(str2);
        AbstractC2791i.AbstractC2792a aVar = this.f5461a;
        C5964j.m2153e(str2, "packedUrl");
        String substring = str2.substring(14);
        C5964j.m2154d(substring, "this as java.lang.String).substring(startIndex)");
        return new ModelLoader.C3364a<>(bVar, new YouShouStreamFetcher(aVar, substring));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(String str) {
        String str2 = str;
        C5964j.m2153e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return C0969e.m9850b(str2, "YOUSHOU211110:", false, 2);
    }
}
