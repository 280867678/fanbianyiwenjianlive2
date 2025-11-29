package com.bumptech.glide.load.p250c.p251a;

import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p243a.HttpUrlFetcher;
import com.bumptech.glide.load.p250c.GlideUrl;
import com.bumptech.glide.load.p250c.ModelCache;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.load.p250c.ModelLoaderFactory;
import com.bumptech.glide.load.p250c.MultiModelLoaderFactory;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.c.a.a */
/* loaded from: classes.dex */
public class HttpGlideUrlLoader implements ModelLoader<GlideUrl, InputStream> {

    /* renamed from: a */
    public static final Option<Integer> f14094a = Option.m10484a("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* renamed from: b */
    private final ModelCache<GlideUrl, GlideUrl> f14095b;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10694a(GlideUrl gVar) {
        return true;
    }

    public HttpGlideUrlLoader() {
        this(null);
    }

    public HttpGlideUrlLoader(ModelCache<GlideUrl, GlideUrl> mVar) {
        this.f14095b = mVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2845a<InputStream> mo10693a(GlideUrl gVar, int i, int i2, Options jVar) {
        ModelCache<GlideUrl, GlideUrl> mVar = this.f14095b;
        if (mVar != null) {
            GlideUrl a = mVar.m10742a(gVar, 0, 0);
            if (a == null) {
                this.f14095b.m10741a(gVar, 0, 0, gVar);
            } else {
                gVar = a;
            }
        }
        return new ModelLoader.C2845a<>(gVar, new HttpUrlFetcher(gVar, ((Integer) jVar.m10479a(f14094a)).intValue()));
    }

    /* compiled from: HttpGlideUrlLoader.java */
    /* renamed from: com.bumptech.glide.load.c.a.a$a */
    /* loaded from: classes.dex */
    public static class C2813a implements ModelLoaderFactory<GlideUrl, InputStream> {

        /* renamed from: a */
        private final ModelCache<GlideUrl, GlideUrl> f14096a = new ModelCache<>(500);

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<GlideUrl, InputStream> mo10692a(MultiModelLoaderFactory rVar) {
            return new HttpGlideUrlLoader(this.f14096a);
        }
    }
}
