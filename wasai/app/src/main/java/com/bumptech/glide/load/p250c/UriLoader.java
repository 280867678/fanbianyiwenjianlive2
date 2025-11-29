package com.bumptech.glide.load.p250c;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p243a.AssetFileDescriptorLocalUriFetcher;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p243a.FileDescriptorLocalUriFetcher;
import com.bumptech.glide.load.p243a.StreamLocalUriFetcher;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.p240f.ObjectKey;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.c.w */
/* loaded from: classes.dex */
public class UriLoader<Data> implements ModelLoader<Uri, Data> {

    /* renamed from: a */
    private static final Set<String> f14185a = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* renamed from: b */
    private final AbstractC2863c<Data> f14186b;

    /* compiled from: UriLoader.java */
    /* renamed from: com.bumptech.glide.load.c.w$c */
    /* loaded from: classes.dex */
    public interface AbstractC2863c<Data> {
        /* renamed from: a */
        DataFetcher<Data> mo10697a(Uri uri);
    }

    public UriLoader(AbstractC2863c<Data> cVar) {
        this.f14186b = cVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2845a<Data> mo10693a(Uri uri, int i, int i2, Options jVar) {
        return new ModelLoader.C2845a<>(new ObjectKey(uri), this.f14186b.mo10697a(uri));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10694a(Uri uri) {
        return f14185a.contains(uri.getScheme());
    }

    /* compiled from: UriLoader.java */
    /* renamed from: com.bumptech.glide.load.c.w$d */
    /* loaded from: classes.dex */
    public static class C2864d implements ModelLoaderFactory<Uri, InputStream>, AbstractC2863c<InputStream> {

        /* renamed from: a */
        private final ContentResolver f14189a;

        public C2864d(ContentResolver contentResolver) {
            this.f14189a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p250c.UriLoader.AbstractC2863c
        /* renamed from: a */
        public DataFetcher<InputStream> mo10697a(Uri uri) {
            return new StreamLocalUriFetcher(this.f14189a, uri);
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo10692a(MultiModelLoaderFactory rVar) {
            return new UriLoader(this);
        }
    }

    /* compiled from: UriLoader.java */
    /* renamed from: com.bumptech.glide.load.c.w$b */
    /* loaded from: classes.dex */
    public static class C2862b implements ModelLoaderFactory<Uri, ParcelFileDescriptor>, AbstractC2863c<ParcelFileDescriptor> {

        /* renamed from: a */
        private final ContentResolver f14188a;

        public C2862b(ContentResolver contentResolver) {
            this.f14188a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p250c.UriLoader.AbstractC2863c
        /* renamed from: a */
        public DataFetcher<ParcelFileDescriptor> mo10697a(Uri uri) {
            return new FileDescriptorLocalUriFetcher(this.f14188a, uri);
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Uri, ParcelFileDescriptor> mo10692a(MultiModelLoaderFactory rVar) {
            return new UriLoader(this);
        }
    }

    /* compiled from: UriLoader.java */
    /* renamed from: com.bumptech.glide.load.c.w$a */
    /* loaded from: classes.dex */
    public static final class C2861a implements ModelLoaderFactory<Uri, AssetFileDescriptor>, AbstractC2863c<AssetFileDescriptor> {

        /* renamed from: a */
        private final ContentResolver f14187a;

        public C2861a(ContentResolver contentResolver) {
            this.f14187a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Uri, AssetFileDescriptor> mo10692a(MultiModelLoaderFactory rVar) {
            return new UriLoader(this);
        }

        @Override // com.bumptech.glide.load.p250c.UriLoader.AbstractC2863c
        /* renamed from: a */
        public DataFetcher<AssetFileDescriptor> mo10697a(Uri uri) {
            return new AssetFileDescriptorLocalUriFetcher(this.f14187a, uri);
        }
    }
}
