package com.bumptech.glide.load.p137b;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p135a.AssetFileDescriptorLocalUriFetcher;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p135a.FileDescriptorLocalUriFetcher;
import com.bumptech.glide.load.p135a.StreamLocalUriFetcher;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.p134d.ObjectKey;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.b.w */
/* loaded from: classes.dex */
public class UriLoader<Data> implements ModelLoader<Uri, Data> {

    /* renamed from: a */
    private static final Set<String> f11649a = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", FirebaseAnalytics.C4012b.f22900N)));

    /* renamed from: b */
    private final AbstractC1832c<Data> f11650b;

    /* compiled from: UriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.w$c */
    /* loaded from: classes.dex */
    public interface AbstractC1832c<Data> {
        /* renamed from: a */
        DataFetcher<Data> mo25148a(Uri uri);
    }

    public UriLoader(AbstractC1832c<Data> cVar) {
        this.f11650b = cVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<Data> mo9389a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C1814a<>(new ObjectKey(uri), this.f11650b.mo25148a(uri));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull Uri uri) {
        return f11649a.contains(uri.getScheme());
    }

    /* compiled from: UriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.w$d */
    /* loaded from: classes.dex */
    public static class C1833d implements ModelLoaderFactory<Uri, InputStream>, AbstractC1832c<InputStream> {

        /* renamed from: a */
        private final ContentResolver f11653a;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        public C1833d(ContentResolver contentResolver) {
            this.f11653a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p137b.UriLoader.AbstractC1832c
        /* renamed from: a */
        public DataFetcher<InputStream> mo25148a(Uri uri) {
            return new StreamLocalUriFetcher(this.f11653a, uri);
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo9387a(MultiModelLoaderFactory rVar) {
            return new UriLoader(this);
        }
    }

    /* compiled from: UriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.w$b */
    /* loaded from: classes.dex */
    public static class C1831b implements ModelLoaderFactory<Uri, ParcelFileDescriptor>, AbstractC1832c<ParcelFileDescriptor> {

        /* renamed from: a */
        private final ContentResolver f11652a;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        public C1831b(ContentResolver contentResolver) {
            this.f11652a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p137b.UriLoader.AbstractC1832c
        /* renamed from: a */
        public DataFetcher<ParcelFileDescriptor> mo25148a(Uri uri) {
            return new FileDescriptorLocalUriFetcher(this.f11652a, uri);
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, ParcelFileDescriptor> mo9387a(MultiModelLoaderFactory rVar) {
            return new UriLoader(this);
        }
    }

    /* compiled from: UriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.w$a */
    /* loaded from: classes.dex */
    public static final class C1830a implements ModelLoaderFactory<Uri, AssetFileDescriptor>, AbstractC1832c<AssetFileDescriptor> {

        /* renamed from: a */
        private final ContentResolver f11651a;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        public C1830a(ContentResolver contentResolver) {
            this.f11651a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Uri, AssetFileDescriptor> mo9387a(MultiModelLoaderFactory rVar) {
            return new UriLoader(this);
        }

        @Override // com.bumptech.glide.load.p137b.UriLoader.AbstractC1832c
        /* renamed from: a */
        public DataFetcher<AssetFileDescriptor> mo25148a(Uri uri) {
            return new AssetFileDescriptorLocalUriFetcher(this.f11651a, uri);
        }
    }
}
