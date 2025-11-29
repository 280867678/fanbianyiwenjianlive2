package com.bumptech.glide.load.p137b.p138a;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.alipay.sdk.p106a.C1423b;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p137b.GlideUrl;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.load.p137b.ModelLoaderFactory;
import com.bumptech.glide.load.p137b.MultiModelLoaderFactory;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.b.a.c */
/* loaded from: classes.dex */
public class HttpUriLoader implements ModelLoader<Uri, InputStream> {

    /* renamed from: a */
    private static final Set<String> f11534a = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", C1423b.f9588a)));

    /* renamed from: b */
    private final ModelLoader<GlideUrl, InputStream> f11535b;

    public HttpUriLoader(ModelLoader<GlideUrl, InputStream> nVar) {
        this.f11535b = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<InputStream> mo9389a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        return this.f11535b.mo9389a(new GlideUrl(uri.toString()), i, i2, fVar);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull Uri uri) {
        return f11534a.contains(uri.getScheme());
    }

    /* compiled from: HttpUriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a.c$a */
    /* loaded from: classes.dex */
    public static class C1780a implements ModelLoaderFactory<Uri, InputStream> {
        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo9387a(MultiModelLoaderFactory rVar) {
            return new HttpUriLoader(rVar.m25166b(GlideUrl.class, InputStream.class));
        }
    }
}
