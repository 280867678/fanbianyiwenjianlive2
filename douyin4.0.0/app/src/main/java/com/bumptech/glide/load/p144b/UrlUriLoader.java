package com.bumptech.glide.load.p144b;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.alipay.sdk.p113a.C1635b;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p144b.ModelLoader;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.b.x */
/* loaded from: classes.dex */
public class UrlUriLoader<Data> implements ModelLoader<Uri, Data> {

    /* renamed from: a */
    private static final Set<String> f13398a = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", C1635b.f11118a)));

    /* renamed from: b */
    private final ModelLoader<GlideUrl, Data> f13399b;

    public UrlUriLoader(ModelLoader<GlideUrl, Data> nVar) {
        this.f13399b = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<Data> mo11769a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        return this.f13399b.mo11769a(new GlideUrl(uri.toString()), i, i2, fVar);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull Uri uri) {
        return f13398a.contains(uri.getScheme());
    }

    /* compiled from: UrlUriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.x$a */
    /* loaded from: classes.dex */
    public static class C2118a implements ModelLoaderFactory<Uri, InputStream> {
        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo11767a(MultiModelLoaderFactory rVar) {
            return new UrlUriLoader(rVar.m28299b(GlideUrl.class, InputStream.class));
        }
    }
}
