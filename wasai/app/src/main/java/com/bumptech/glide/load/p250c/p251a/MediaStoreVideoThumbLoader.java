package com.bumptech.glide.load.p250c.p251a;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p243a.p244a.MediaStoreUtil;
import com.bumptech.glide.load.p243a.p244a.ThumbFetcher;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.load.p250c.ModelLoaderFactory;
import com.bumptech.glide.load.p250c.MultiModelLoaderFactory;
import com.bumptech.glide.load.p252d.p253a.VideoDecoder;
import com.bumptech.glide.p240f.ObjectKey;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.c.a.d */
/* loaded from: classes.dex */
public class MediaStoreVideoThumbLoader implements ModelLoader<Uri, InputStream> {

    /* renamed from: a */
    private final Context f14101a;

    public MediaStoreVideoThumbLoader(Context context) {
        this.f14101a = context.getApplicationContext();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2845a<InputStream> mo10693a(Uri uri, int i, int i2, Options jVar) {
        if (!MediaStoreUtil.m11112a(i, i2) || !m10783a(jVar)) {
            return null;
        }
        return new ModelLoader.C2845a<>(new ObjectKey(uri), ThumbFetcher.m11105b(this.f14101a, uri));
    }

    /* renamed from: a */
    private boolean m10783a(Options jVar) {
        Long l = (Long) jVar.m10479a(VideoDecoder.f14265a);
        return l != null && l.longValue() == -1;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10694a(Uri uri) {
        return MediaStoreUtil.m11110b(uri);
    }

    /* compiled from: MediaStoreVideoThumbLoader.java */
    /* renamed from: com.bumptech.glide.load.c.a.d$a */
    /* loaded from: classes.dex */
    public static class C2816a implements ModelLoaderFactory<Uri, InputStream> {

        /* renamed from: a */
        private final Context f14102a;

        public C2816a(Context context) {
            this.f14102a = context;
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo10692a(MultiModelLoaderFactory rVar) {
            return new MediaStoreVideoThumbLoader(this.f14102a);
        }
    }
}
