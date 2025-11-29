package tencent.p460o2;

import android.content.Context;
import android.net.Uri;
import java.io.InputStream;
import tencent.p086c3.ObjectKey;
import tencent.p212g2.Options;
import tencent.p274i2.ThumbFetcher;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p522q2.VideoDecoder;
import tencent.p676v1.C5708a;

/* renamed from: tencent.o2.c */
/* loaded from: classes.dex */
public class MediaStoreVideoThumbLoader implements ModelLoader<Uri, InputStream> {

    /* renamed from: a */
    public final Context f15422a;

    /* compiled from: MediaStoreVideoThumbLoader.java */
    /* renamed from: tencent.o2.c$a */
    /* loaded from: classes.dex */
    public static class C3646a implements ModelLoaderFactory<Uri, InputStream> {

        /* renamed from: a */
        public final Context f15423a;

        public C3646a(Context context) {
            this.f15423a = context;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<Uri, InputStream> mo97b(MultiModelLoaderFactory rVar) {
            return new MediaStoreVideoThumbLoader(this.f15423a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public MediaStoreVideoThumbLoader(Context context) {
        this.f15422a = context.getApplicationContext();
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<InputStream> mo99a(Uri uri, int i, int i2, Options oVar) {
        Uri uri2 = uri;
        if (C5708a.m2890i0(i, i2)) {
            Long l = (Long) oVar.m8492c(VideoDecoder.f17572d);
            if (l != null && l.longValue() == -1) {
                ObjectKey bVar = new ObjectKey(uri2);
                Context context = this.f15422a;
                return new ModelLoader.C3364a<>(bVar, ThumbFetcher.m8209c(context, uri2, new ThumbFetcher.C2354b(context.getContentResolver())));
            }
        }
        return null;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(Uri uri) {
        Uri uri2 = uri;
        return C5708a.m2894g0(uri2) && uri2.getPathSegments().contains("video");
    }
}
