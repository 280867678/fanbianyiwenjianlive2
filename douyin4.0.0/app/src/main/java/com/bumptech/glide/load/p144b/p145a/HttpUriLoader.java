package com.bumptech.glide.load.p144b.p145a;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.alipay.sdk.p113a.C1635b;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p144b.GlideUrl;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.load.p144b.ModelLoaderFactory;
import com.bumptech.glide.load.p144b.MultiModelLoaderFactory;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.b.a.c */
/* loaded from: classes.dex */
public class HttpUriLoader implements ModelLoader<Uri, InputStream> {

    /* renamed from: a */
    private static final Set<String> f13278a = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", C1635b.f11118a)));

    /* renamed from: b */
    private final ModelLoader<GlideUrl, InputStream> f13279b;

    public HttpUriLoader(ModelLoader<GlideUrl, InputStream> nVar) {
        this.f13279b = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<InputStream> mo11769a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        return this.f13279b.mo11769a(new GlideUrl(uri.toString()), i, i2, fVar);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull Uri uri) {
        return f13278a.contains(uri.getScheme());
    }

    /* compiled from: HttpUriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a.c$a */
    /* loaded from: classes.dex */
    public static class C2064a implements ModelLoaderFactory<Uri, InputStream> {
        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo11767a(MultiModelLoaderFactory rVar) {
            return new HttpUriLoader(rVar.m28299b(GlideUrl.class, InputStream.class));
        }
    }
}
