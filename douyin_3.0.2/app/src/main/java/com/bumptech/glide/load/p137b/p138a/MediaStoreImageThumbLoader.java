package com.bumptech.glide.load.p137b.p138a;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p135a.p136a.MediaStoreUtil;
import com.bumptech.glide.load.p135a.p136a.ThumbFetcher;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.load.p137b.ModelLoaderFactory;
import com.bumptech.glide.load.p137b.MultiModelLoaderFactory;
import com.bumptech.glide.p134d.ObjectKey;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.a.d */
/* loaded from: classes.dex */
public class MediaStoreImageThumbLoader implements ModelLoader<Uri, InputStream> {

    /* renamed from: a */
    private final Context f11536a;

    public MediaStoreImageThumbLoader(Context context) {
        this.f11536a = context.getApplicationContext();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<InputStream> mo9389a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        if (MediaStoreUtil.m25319a(i, i2)) {
            return new ModelLoader.C1814a<>(new ObjectKey(uri), ThumbFetcher.m25314a(this.f11536a, uri));
        }
        return null;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull Uri uri) {
        return MediaStoreUtil.m25316c(uri);
    }

    /* compiled from: MediaStoreImageThumbLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a.d$a */
    /* loaded from: classes.dex */
    public static class C1781a implements ModelLoaderFactory<Uri, InputStream> {

        /* renamed from: a */
        private final Context f11537a;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        public C1781a(Context context) {
            this.f11537a = context;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo9387a(MultiModelLoaderFactory rVar) {
            return new MediaStoreImageThumbLoader(this.f11537a);
        }
    }
}
