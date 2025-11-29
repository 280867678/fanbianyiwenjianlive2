package com.bumptech.glide.load.p137b.p138a;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p135a.p136a.MediaStoreUtil;
import com.bumptech.glide.load.p135a.p136a.ThumbFetcher;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.load.p137b.ModelLoaderFactory;
import com.bumptech.glide.load.p137b.MultiModelLoaderFactory;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.p134d.ObjectKey;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.a.e */
/* loaded from: classes.dex */
public class MediaStoreVideoThumbLoader implements ModelLoader<Uri, InputStream> {

    /* renamed from: a */
    private final Context f11538a;

    public MediaStoreVideoThumbLoader(Context context) {
        this.f11538a = context.getApplicationContext();
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<InputStream> mo9389a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        if (!MediaStoreUtil.m25319a(i, i2) || !m25251a(fVar)) {
            return null;
        }
        return new ModelLoader.C1814a<>(new ObjectKey(uri), ThumbFetcher.m25312b(this.f11538a, uri));
    }

    /* renamed from: a */
    private boolean m25251a(Options fVar) {
        Long l = (Long) fVar.m24791a(VideoDecoder.f12168c);
        return l != null && l.longValue() == -1;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull Uri uri) {
        return MediaStoreUtil.m25317b(uri);
    }

    /* compiled from: MediaStoreVideoThumbLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a.e$a */
    /* loaded from: classes.dex */
    public static class C1782a implements ModelLoaderFactory<Uri, InputStream> {

        /* renamed from: a */
        private final Context f11539a;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        public C1782a(Context context) {
            this.f11539a = context;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo9387a(MultiModelLoaderFactory rVar) {
            return new MediaStoreVideoThumbLoader(this.f11539a);
        }
    }
}
