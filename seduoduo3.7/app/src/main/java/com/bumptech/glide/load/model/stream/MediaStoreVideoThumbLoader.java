package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import com.bumptech.glide.load.data.mediastore.ThumbFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.signature.ObjectKey;
import java.io.InputStream;

/* loaded from: classes.dex */
public class MediaStoreVideoThumbLoader implements ModelLoader<Uri, InputStream> {

    /* renamed from: a */
    public final Context f11908a;

    /* loaded from: classes.dex */
    public static class Factory implements ModelLoaderFactory<Uri, InputStream> {

        /* renamed from: a */
        public final Context f11909a;

        public Factory(Context context) {
            this.f11909a = context;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new MediaStoreVideoThumbLoader(this.f11909a);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }
    }

    public MediaStoreVideoThumbLoader(Context context) {
        this.f11908a = context.getApplicationContext();
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<InputStream> mo14525a(@NonNull Uri uri, int i, int i2, @NonNull Options options) {
        if (!MediaStoreUtil.m32985a(i, i2) || !m32594a(options)) {
            return null;
        }
        return new ModelLoader.LoadData<>(new ObjectKey(uri), ThumbFetcher.m32978b(this.f11908a, uri));
    }

    /* renamed from: a */
    public final boolean m32594a(Options options) {
        Long l = (Long) options.m33019a(VideoDecoder.f12042a);
        return l != null && l.longValue() == -1;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(@NonNull Uri uri) {
        return MediaStoreUtil.m32982c(uri);
    }
}
