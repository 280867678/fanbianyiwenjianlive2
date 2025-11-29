package com.bumptech.glide.load.p250c.p251a;

import android.net.Uri;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p250c.GlideUrl;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.load.p250c.ModelLoaderFactory;
import com.bumptech.glide.load.p250c.MultiModelLoaderFactory;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.c.a.b */
/* loaded from: classes.dex */
public class HttpUriLoader implements ModelLoader<Uri, InputStream> {

    /* renamed from: a */
    private static final Set<String> f14097a = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", HttpConstants.Scheme.HTTPS)));

    /* renamed from: b */
    private final ModelLoader<GlideUrl, InputStream> f14098b;

    public HttpUriLoader(ModelLoader<GlideUrl, InputStream> nVar) {
        this.f14098b = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2845a<InputStream> mo10693a(Uri uri, int i, int i2, Options jVar) {
        return this.f14098b.mo10693a(new GlideUrl(uri.toString()), i, i2, jVar);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10694a(Uri uri) {
        return f14097a.contains(uri.getScheme());
    }

    /* compiled from: HttpUriLoader.java */
    /* renamed from: com.bumptech.glide.load.c.a.b$a */
    /* loaded from: classes.dex */
    public static class C2814a implements ModelLoaderFactory<Uri, InputStream> {
        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo10692a(MultiModelLoaderFactory rVar) {
            return new HttpUriLoader(rVar.m10721a(GlideUrl.class, InputStream.class));
        }
    }
}
