package com.bumptech.glide.load.p137b.p138a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p135a.HttpUrlFetcher;
import com.bumptech.glide.load.p137b.GlideUrl;
import com.bumptech.glide.load.p137b.ModelCache;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.load.p137b.ModelLoaderFactory;
import com.bumptech.glide.load.p137b.MultiModelLoaderFactory;
import com.google.android.exoplayer2.DefaultLoadControl;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.a.b */
/* loaded from: classes.dex */
public class HttpGlideUrlLoader implements ModelLoader<GlideUrl, InputStream> {

    /* renamed from: a */
    public static final Option<Integer> f11531a = Option.m25141a("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", Integer.valueOf((int) DefaultLoadControl.f15157c));
    @Nullable

    /* renamed from: b */
    private final ModelCache<GlideUrl, GlideUrl> f11532b;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull GlideUrl gVar) {
        return true;
    }

    public HttpGlideUrlLoader() {
        this(null);
    }

    public HttpGlideUrlLoader(@Nullable ModelCache<GlideUrl, GlideUrl> mVar) {
        this.f11532b = mVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<InputStream> mo9389a(@NonNull GlideUrl gVar, int i, int i2, @NonNull Options fVar) {
        ModelCache<GlideUrl, GlideUrl> mVar = this.f11532b;
        if (mVar != null) {
            GlideUrl a = mVar.m25194a(gVar, 0, 0);
            if (a == null) {
                this.f11532b.m25193a(gVar, 0, 0, gVar);
            } else {
                gVar = a;
            }
        }
        return new ModelLoader.C1814a<>(gVar, new HttpUrlFetcher(gVar, ((Integer) fVar.m24791a(f11531a)).intValue()));
    }

    /* compiled from: HttpGlideUrlLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a.b$a */
    /* loaded from: classes.dex */
    public static class C1779a implements ModelLoaderFactory<GlideUrl, InputStream> {

        /* renamed from: a */
        private final ModelCache<GlideUrl, GlideUrl> f11533a = new ModelCache<>(500);

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<GlideUrl, InputStream> mo9387a(MultiModelLoaderFactory rVar) {
            return new HttpGlideUrlLoader(this.f11533a);
        }
    }
}
