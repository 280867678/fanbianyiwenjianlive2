package tencent.p429n2;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import tencent.p212g2.Options;
import tencent.p429n2.ModelLoader;

/* renamed from: tencent.n2.x */
/* loaded from: classes.dex */
public class UrlUriLoader<Data> implements ModelLoader<Uri, Data> {

    /* renamed from: b */
    public static final Set<String> f14263b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* renamed from: a */
    public final ModelLoader<GlideUrl, Data> f14264a;

    /* compiled from: UrlUriLoader.java */
    /* renamed from: tencent.n2.x$a */
    /* loaded from: classes.dex */
    public static class C3384a implements ModelLoaderFactory<Uri, InputStream> {
        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<Uri, InputStream> mo97b(MultiModelLoaderFactory rVar) {
            return new UrlUriLoader(rVar.m6882c(GlideUrl.class, InputStream.class));
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public UrlUriLoader(ModelLoader<GlideUrl, Data> nVar) {
        this.f14264a = nVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a mo99a(Uri uri, int i, int i2, Options oVar) {
        return this.f14264a.mo99a(new GlideUrl(uri.toString()), i, i2, oVar);
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(Uri uri) {
        return f14263b.contains(uri.getScheme());
    }
}
