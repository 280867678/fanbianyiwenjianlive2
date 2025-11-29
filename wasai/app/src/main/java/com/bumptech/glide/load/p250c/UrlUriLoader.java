package com.bumptech.glide.load.p250c;

import android.net.Uri;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.c.x */
/* loaded from: classes.dex */
public class UrlUriLoader<Data> implements ModelLoader<Uri, Data> {

    /* renamed from: a */
    private static final Set<String> f14190a = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", HttpConstants.Scheme.HTTPS)));

    /* renamed from: b */
    private final ModelLoader<GlideUrl, Data> f14191b;

    public UrlUriLoader(ModelLoader<GlideUrl, Data> nVar) {
        this.f14191b = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2845a<Data> mo10693a(Uri uri, int i, int i2, Options jVar) {
        return this.f14191b.mo10693a(new GlideUrl(uri.toString()), i, i2, jVar);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10694a(Uri uri) {
        return f14190a.contains(uri.getScheme());
    }

    /* compiled from: UrlUriLoader.java */
    /* renamed from: com.bumptech.glide.load.c.x$a */
    /* loaded from: classes.dex */
    public static class C2865a implements ModelLoaderFactory<Uri, InputStream> {
        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo10692a(MultiModelLoaderFactory rVar) {
            return new UrlUriLoader(rVar.m10721a(GlideUrl.class, InputStream.class));
        }
    }
}
