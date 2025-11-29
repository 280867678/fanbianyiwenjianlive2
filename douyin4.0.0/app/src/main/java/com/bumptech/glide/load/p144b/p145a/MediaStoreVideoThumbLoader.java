package com.bumptech.glide.load.p144b.p145a;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p142a.p143a.MediaStoreUtil;
import com.bumptech.glide.load.p142a.p143a.ThumbFetcher;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.load.p144b.ModelLoaderFactory;
import com.bumptech.glide.load.p144b.MultiModelLoaderFactory;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.p141d.ObjectKey;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.a.e */
/* loaded from: classes.dex */
public class MediaStoreVideoThumbLoader implements ModelLoader<Uri, InputStream> {

    /* renamed from: a */
    private final Context f13282a;

    public MediaStoreVideoThumbLoader(Context context) {
        this.f13282a = context.getApplicationContext();
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<InputStream> mo11769a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        if (!MediaStoreUtil.m28452a(i, i2) || !m28384a(fVar)) {
            return null;
        }
        return new ModelLoader.C2098a<>(new ObjectKey(uri), ThumbFetcher.m28445b(this.f13282a, uri));
    }

    /* renamed from: a */
    private boolean m28384a(Options fVar) {
        Long l = (Long) fVar.m27924a(VideoDecoder.f13912c);
        return l != null && l.longValue() == -1;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull Uri uri) {
        return MediaStoreUtil.m28450b(uri);
    }

    /* compiled from: MediaStoreVideoThumbLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a.e$a */
    /* loaded from: classes.dex */
    public static class C2066a implements ModelLoaderFactory<Uri, InputStream> {

        /* renamed from: a */
        private final Context f13283a;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        public C2066a(Context context) {
            this.f13283a = context;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo11767a(MultiModelLoaderFactory rVar) {
            return new MediaStoreVideoThumbLoader(this.f13283a);
        }
    }
}
