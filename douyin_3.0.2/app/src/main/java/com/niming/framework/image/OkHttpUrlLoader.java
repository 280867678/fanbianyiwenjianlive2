package com.niming.framework.image;

import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p137b.GlideUrl;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.load.p137b.ModelLoaderFactory;
import com.bumptech.glide.load.p137b.MultiModelLoaderFactory;
import java.io.InputStream;
import okhttp3.AbstractC6431e;
import okhttp3.OkHttpClient;

/* renamed from: com.niming.framework.image.f */
/* loaded from: classes2.dex */
public class OkHttpUrlLoader implements ModelLoader<GlideUrl, InputStream> {

    /* renamed from: a */
    private final AbstractC6431e.AbstractC6432a f26573a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(GlideUrl gVar) {
        return true;
    }

    public OkHttpUrlLoader(AbstractC6431e.AbstractC6432a aVar) {
        this.f26573a = aVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<InputStream> mo9389a(GlideUrl gVar, int i, int i2, Options fVar) {
        return new ModelLoader.C1814a<>(gVar, new OkHttpStreamFetcher(this.f26573a, gVar));
    }

    /* compiled from: OkHttpUrlLoader.java */
    /* renamed from: com.niming.framework.image.f$a */
    /* loaded from: classes2.dex */
    public static class C4757a implements ModelLoaderFactory<GlideUrl, InputStream> {

        /* renamed from: a */
        private static volatile AbstractC6431e.AbstractC6432a f26574a;

        /* renamed from: b */
        private AbstractC6431e.AbstractC6432a f26575b;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        /* renamed from: b */
        private static AbstractC6431e.AbstractC6432a m9386b() {
            if (f26574a == null) {
                synchronized (C4757a.class) {
                    if (f26574a == null) {
                        f26574a = new OkHttpClient();
                    }
                }
            }
            return f26574a;
        }

        public C4757a() {
            this(m9386b());
        }

        public C4757a(AbstractC6431e.AbstractC6432a aVar) {
            this.f26575b = aVar;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<GlideUrl, InputStream> mo9387a(MultiModelLoaderFactory rVar) {
            return new OkHttpUrlLoader(this.f26575b);
        }
    }
}
