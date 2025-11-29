package com.niming.framework.image;

import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p144b.GlideUrl;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.load.p144b.ModelLoaderFactory;
import com.bumptech.glide.load.p144b.MultiModelLoaderFactory;
import java.io.InputStream;
import okhttp3.AbstractC7499e;
import okhttp3.OkHttpClient;

/* renamed from: com.niming.framework.image.f */
/* loaded from: classes2.dex */
public class OkHttpUrlLoader implements ModelLoader<GlideUrl, InputStream> {

    /* renamed from: a */
    private final AbstractC7499e.AbstractC7500a f28783a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(GlideUrl gVar) {
        return true;
    }

    public OkHttpUrlLoader(AbstractC7499e.AbstractC7500a aVar) {
        this.f28783a = aVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<InputStream> mo11769a(GlideUrl gVar, int i, int i2, Options fVar) {
        return new ModelLoader.C2098a<>(gVar, new OkHttpStreamFetcher(this.f28783a, gVar));
    }

    /* compiled from: OkHttpUrlLoader.java */
    /* renamed from: com.niming.framework.image.f$a */
    /* loaded from: classes2.dex */
    public static class C5155a implements ModelLoaderFactory<GlideUrl, InputStream> {

        /* renamed from: a */
        private static volatile AbstractC7499e.AbstractC7500a f28784a;

        /* renamed from: b */
        private AbstractC7499e.AbstractC7500a f28785b;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        /* renamed from: b */
        private static AbstractC7499e.AbstractC7500a m11766b() {
            if (f28784a == null) {
                synchronized (C5155a.class) {
                    if (f28784a == null) {
                        f28784a = new OkHttpClient();
                    }
                }
            }
            return f28784a;
        }

        public C5155a() {
            this(m11766b());
        }

        public C5155a(AbstractC7499e.AbstractC7500a aVar) {
            this.f28785b = aVar;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<GlideUrl, InputStream> mo11767a(MultiModelLoaderFactory rVar) {
            return new OkHttpUrlLoader(this.f28785b);
        }
    }
}
