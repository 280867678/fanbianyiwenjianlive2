package com.bumptech.glide.load.p250c.p251a;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p243a.p244a.MediaStoreUtil;
import com.bumptech.glide.load.p243a.p244a.ThumbFetcher;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.load.p250c.ModelLoaderFactory;
import com.bumptech.glide.load.p250c.MultiModelLoaderFactory;
import com.bumptech.glide.p240f.ObjectKey;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.c.a.c */
/* loaded from: classes.dex */
public class MediaStoreImageThumbLoader implements ModelLoader<Uri, InputStream> {

    /* renamed from: a */
    private final Context f14099a;

    public MediaStoreImageThumbLoader(Context context) {
        this.f14099a = context.getApplicationContext();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2845a<InputStream> mo10693a(Uri uri, int i, int i2, Options jVar) {
        if (MediaStoreUtil.m11112a(i, i2)) {
            return new ModelLoader.C2845a<>(new ObjectKey(uri), ThumbFetcher.m11107a(this.f14099a, uri));
        }
        return null;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10694a(Uri uri) {
        return MediaStoreUtil.m11109c(uri);
    }

    /* compiled from: MediaStoreImageThumbLoader.java */
    /* renamed from: com.bumptech.glide.load.c.a.c$a */
    /* loaded from: classes.dex */
    public static class C2815a implements ModelLoaderFactory<Uri, InputStream> {

        /* renamed from: a */
        private final Context f14100a;

        public C2815a(Context context) {
            this.f14100a = context;
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo10692a(MultiModelLoaderFactory rVar) {
            return new MediaStoreImageThumbLoader(this.f14100a);
        }
    }
}
