package tencent.p460o2;

import java.io.InputStream;
import java.util.Objects;
import java.util.Queue;
import tencent.p212g2.Option;
import tencent.p212g2.Options;
import tencent.p243h2.HttpUrlFetcher;
import tencent.p429n2.GlideUrl;
import tencent.p429n2.ModelCache;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;

/* renamed from: tencent.o2.a */
/* loaded from: classes.dex */
public class HttpGlideUrlLoader implements ModelLoader<GlideUrl, InputStream> {

    /* renamed from: b */
    public static final Option<Integer> f15417b = Option.m8493a("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* renamed from: a */
    public final ModelCache<GlideUrl, GlideUrl> f15418a;

    /* compiled from: HttpGlideUrlLoader.java */
    /* renamed from: tencent.o2.a$a */
    /* loaded from: classes.dex */
    public static class C3644a implements ModelLoaderFactory<GlideUrl, InputStream> {

        /* renamed from: a */
        public final ModelCache<GlideUrl, GlideUrl> f15419a = new ModelCache<>(500);

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<GlideUrl, InputStream> mo97b(MultiModelLoaderFactory rVar) {
            return new HttpGlideUrlLoader(this.f15419a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public HttpGlideUrlLoader(ModelCache<GlideUrl, GlideUrl> mVar) {
        this.f15418a = mVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<InputStream> mo99a(GlideUrl gVar, int i, int i2, Options oVar) {
        GlideUrl gVar2 = gVar;
        ModelCache<GlideUrl, GlideUrl> mVar = this.f15418a;
        if (mVar != null) {
            ModelCache.C3363b<GlideUrl> a = ModelCache.C3363b.m6888a(gVar2, 0, 0);
            GlideUrl a2 = mVar.f14217a.m9261a(a);
            Queue<ModelCache.C3363b<?>> queue = ModelCache.C3363b.f14218d;
            synchronized (queue) {
                queue.offer(a);
            }
            GlideUrl gVar3 = a2;
            if (gVar3 == null) {
                ModelCache<GlideUrl, GlideUrl> mVar2 = this.f15418a;
                Objects.requireNonNull(mVar2);
                mVar2.f14217a.m9260d(ModelCache.C3363b.m6888a(gVar2, 0, 0), gVar2);
            } else {
                gVar2 = gVar3;
            }
        }
        return new ModelLoader.C3364a<>(gVar2, new HttpUrlFetcher(gVar2, ((Integer) oVar.m8492c(f15417b)).intValue()));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo98b(GlideUrl gVar) {
        return true;
    }
}
