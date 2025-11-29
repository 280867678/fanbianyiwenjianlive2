package com.bumptech.glide.load.p137b;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.alipay.sdk.p106a.C1423b;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p137b.ModelLoader;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.b.x */
/* loaded from: classes.dex */
public class UrlUriLoader<Data> implements ModelLoader<Uri, Data> {

    /* renamed from: a */
    private static final Set<String> f11654a = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", C1423b.f9588a)));

    /* renamed from: b */
    private final ModelLoader<GlideUrl, Data> f11655b;

    public UrlUriLoader(ModelLoader<GlideUrl, Data> nVar) {
        this.f11655b = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<Data> mo9389a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        return this.f11655b.mo9389a(new GlideUrl(uri.toString()), i, i2, fVar);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull Uri uri) {
        return f11654a.contains(uri.getScheme());
    }

    /* compiled from: UrlUriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.x$a */
    /* loaded from: classes.dex */
    public static class C1834a implements ModelLoaderFactory<Uri, InputStream> {
        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo9387a(MultiModelLoaderFactory rVar) {
            return new UrlUriLoader(rVar.m25166b(GlideUrl.class, InputStream.class));
        }
    }
}
