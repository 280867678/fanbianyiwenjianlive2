package com.bumptech.glide.load.p144b.p145a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p142a.HttpUrlFetcher;
import com.bumptech.glide.load.p144b.GlideUrl;
import com.bumptech.glide.load.p144b.ModelCache;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.load.p144b.ModelLoaderFactory;
import com.bumptech.glide.load.p144b.MultiModelLoaderFactory;
import com.google.android.exoplayer2.DefaultLoadControl;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.a.b */
/* loaded from: classes.dex */
public class HttpGlideUrlLoader implements ModelLoader<GlideUrl, InputStream> {

    /* renamed from: a */
    public static final Option<Integer> f13275a = Option.m28274a("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", Integer.valueOf((int) DefaultLoadControl.f17183c));
    @Nullable

    /* renamed from: b */
    private final ModelCache<GlideUrl, GlideUrl> f13276b;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull GlideUrl gVar) {
        return true;
    }

    public HttpGlideUrlLoader() {
        this(null);
    }

    public HttpGlideUrlLoader(@Nullable ModelCache<GlideUrl, GlideUrl> mVar) {
        this.f13276b = mVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<InputStream> mo11769a(@NonNull GlideUrl gVar, int i, int i2, @NonNull Options fVar) {
        ModelCache<GlideUrl, GlideUrl> mVar = this.f13276b;
        if (mVar != null) {
            GlideUrl a = mVar.m28327a(gVar, 0, 0);
            if (a == null) {
                this.f13276b.m28326a(gVar, 0, 0, gVar);
            } else {
                gVar = a;
            }
        }
        return new ModelLoader.C2098a<>(gVar, new HttpUrlFetcher(gVar, ((Integer) fVar.m27924a(f13275a)).intValue()));
    }

    /* compiled from: HttpGlideUrlLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a.b$a */
    /* loaded from: classes.dex */
    public static class C2063a implements ModelLoaderFactory<GlideUrl, InputStream> {

        /* renamed from: a */
        private final ModelCache<GlideUrl, GlideUrl> f13277a = new ModelCache<>(500);

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<GlideUrl, InputStream> mo11767a(MultiModelLoaderFactory rVar) {
            return new HttpGlideUrlLoader(this.f13277a);
        }
    }
}
