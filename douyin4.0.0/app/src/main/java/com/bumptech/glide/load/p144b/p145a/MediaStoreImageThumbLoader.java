package com.bumptech.glide.load.p144b.p145a;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p142a.p143a.MediaStoreUtil;
import com.bumptech.glide.load.p142a.p143a.ThumbFetcher;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.load.p144b.ModelLoaderFactory;
import com.bumptech.glide.load.p144b.MultiModelLoaderFactory;
import com.bumptech.glide.p141d.ObjectKey;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.a.d */
/* loaded from: classes.dex */
public class MediaStoreImageThumbLoader implements ModelLoader<Uri, InputStream> {

    /* renamed from: a */
    private final Context f13280a;

    public MediaStoreImageThumbLoader(Context context) {
        this.f13280a = context.getApplicationContext();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<InputStream> mo11769a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        if (MediaStoreUtil.m28452a(i, i2)) {
            return new ModelLoader.C2098a<>(new ObjectKey(uri), ThumbFetcher.m28447a(this.f13280a, uri));
        }
        return null;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull Uri uri) {
        return MediaStoreUtil.m28449c(uri);
    }

    /* compiled from: MediaStoreImageThumbLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a.d$a */
    /* loaded from: classes.dex */
    public static class C2065a implements ModelLoaderFactory<Uri, InputStream> {

        /* renamed from: a */
        private final Context f13281a;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        public C2065a(Context context) {
            this.f13281a = context;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo11767a(MultiModelLoaderFactory rVar) {
            return new MediaStoreImageThumbLoader(this.f13281a);
        }
    }
}
