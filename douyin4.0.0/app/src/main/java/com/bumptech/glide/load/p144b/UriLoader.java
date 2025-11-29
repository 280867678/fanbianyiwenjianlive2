package com.bumptech.glide.load.p144b;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p142a.AssetFileDescriptorLocalUriFetcher;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p142a.FileDescriptorLocalUriFetcher;
import com.bumptech.glide.load.p142a.StreamLocalUriFetcher;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.p141d.ObjectKey;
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
    private static final Set<String> f13393a = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", FirebaseAnalytics.C4375b.f24926N)));

    /* renamed from: b */
    private final AbstractC2116c<Data> f13394b;

    /* compiled from: UriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.w$c */
    /* loaded from: classes.dex */
    public interface AbstractC2116c<Data> {
        /* renamed from: a */
        DataFetcher<Data> mo28281a(Uri uri);
    }

    public UriLoader(AbstractC2116c<Data> cVar) {
        this.f13394b = cVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<Data> mo11769a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C2098a<>(new ObjectKey(uri), this.f13394b.mo28281a(uri));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull Uri uri) {
        return f13393a.contains(uri.getScheme());
    }

    /* compiled from: UriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.w$d */
    /* loaded from: classes.dex */
    public static class C2117d implements ModelLoaderFactory<Uri, InputStream>, AbstractC2116c<InputStream> {

        /* renamed from: a */
        private final ContentResolver f13397a;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        public C2117d(ContentResolver contentResolver) {
            this.f13397a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p144b.UriLoader.AbstractC2116c
        /* renamed from: a */
        public DataFetcher<InputStream> mo28281a(Uri uri) {
            return new StreamLocalUriFetcher(this.f13397a, uri);
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo11767a(MultiModelLoaderFactory rVar) {
            return new UriLoader(this);
        }
    }

    /* compiled from: UriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.w$b */
    /* loaded from: classes.dex */
    public static class C2115b implements ModelLoaderFactory<Uri, ParcelFileDescriptor>, AbstractC2116c<ParcelFileDescriptor> {

        /* renamed from: a */
        private final ContentResolver f13396a;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        public C2115b(ContentResolver contentResolver) {
            this.f13396a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p144b.UriLoader.AbstractC2116c
        /* renamed from: a */
        public DataFetcher<ParcelFileDescriptor> mo28281a(Uri uri) {
            return new FileDescriptorLocalUriFetcher(this.f13396a, uri);
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, ParcelFileDescriptor> mo11767a(MultiModelLoaderFactory rVar) {
            return new UriLoader(this);
        }
    }

    /* compiled from: UriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.w$a */
    /* loaded from: classes.dex */
    public static final class C2114a implements ModelLoaderFactory<Uri, AssetFileDescriptor>, AbstractC2116c<AssetFileDescriptor> {

        /* renamed from: a */
        private final ContentResolver f13395a;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        public C2114a(ContentResolver contentResolver) {
            this.f13395a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Uri, AssetFileDescriptor> mo11767a(MultiModelLoaderFactory rVar) {
            return new UriLoader(this);
        }

        @Override // com.bumptech.glide.load.p144b.UriLoader.AbstractC2116c
        /* renamed from: a */
        public DataFetcher<AssetFileDescriptor> mo28281a(Uri uri) {
            return new AssetFileDescriptorLocalUriFetcher(this.f13395a, uri);
        }
    }
}
