package com.p255hg.android.glide.p256a;

import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC19999e;
import okhttp3.C20164z;

/* renamed from: com.hg.android.glide.a.b */
/* loaded from: classes3.dex */
public class C7588b implements ModelLoader<GlideUrl, InputStream> {

    /* renamed from: a */
    private final AbstractC19999e.AbstractC20000a f25342a;

    /* renamed from: a */
    public boolean handles(@AbstractC0208af GlideUrl glideUrl) {
        return true;
    }

    public C7588b(@AbstractC0208af AbstractC19999e.AbstractC20000a aVar) {
        this.f25342a = aVar;
    }

    /* renamed from: a */
    public ModelLoader.LoadData<InputStream> buildLoadData(@AbstractC0208af GlideUrl glideUrl, int i, int i2, @AbstractC0208af Options options) {
        return new ModelLoader.LoadData<>(glideUrl, new C7587a(this.f25342a, glideUrl));
    }

    /* renamed from: com.hg.android.glide.a.b$a */
    /* loaded from: classes3.dex */
    public static class C7589a implements ModelLoaderFactory<GlideUrl, InputStream> {

        /* renamed from: a */
        private static volatile AbstractC19999e.AbstractC20000a f25343a;

        /* renamed from: b */
        private final AbstractC19999e.AbstractC20000a f25344b;

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public void teardown() {
        }

        /* renamed from: a */
        private static AbstractC19999e.AbstractC20000a m44532a() {
            if (f25343a == null) {
                synchronized (C7589a.class) {
                    if (f25343a == null) {
                        f25343a = new C20164z.C20166a().m7521d(30L, TimeUnit.SECONDS).m7524c(30L, TimeUnit.SECONDS).m7531b(30L, TimeUnit.SECONDS).m7525c();
                    }
                }
            }
            return f25343a;
        }

        public C7589a() {
            this(m44532a());
        }

        public C7589a(@AbstractC0208af AbstractC19999e.AbstractC20000a aVar) {
            this.f25344b = aVar;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        @AbstractC0208af
        public ModelLoader<GlideUrl, InputStream> build(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new C7588b(this.f25344b);
        }
    }
}
