package com.bumptech.glide.load.p144b;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p142a.FileDescriptorAssetPathFetcher;
import com.bumptech.glide.load.p142a.StreamAssetPathFetcher;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.p141d.ObjectKey;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.a */
/* loaded from: classes.dex */
public class AssetUriLoader<Data> implements ModelLoader<Uri, Data> {

    /* renamed from: a */
    private static final String f13266a = "android_asset";

    /* renamed from: b */
    private static final String f13267b = "file:///android_asset/";

    /* renamed from: c */
    private static final int f13268c = 22;

    /* renamed from: d */
    private final AssetManager f13269d;

    /* renamed from: e */
    private final AbstractC2060a<Data> f13270e;

    /* compiled from: AssetUriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2060a<Data> {
        /* renamed from: a */
        DataFetcher<Data> mo28391a(AssetManager assetManager, String str);
    }

    public AssetUriLoader(AssetManager assetManager, AbstractC2060a<Data> aVar) {
        this.f13269d = assetManager;
        this.f13270e = aVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<Data> mo11769a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C2098a<>(new ObjectKey(uri), this.f13270e.mo28391a(this.f13269d, uri.toString().substring(f13268c)));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && f13266a.equals(uri.getPathSegments().get(0));
    }

    /* compiled from: AssetUriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a$c */
    /* loaded from: classes.dex */
    public static class C2062c implements AbstractC2060a<InputStream>, ModelLoaderFactory<Uri, InputStream> {

        /* renamed from: a */
        private final AssetManager f13272a;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        public C2062c(AssetManager assetManager) {
            this.f13272a = assetManager;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo11767a(MultiModelLoaderFactory rVar) {
            return new AssetUriLoader(this.f13272a, this);
        }

        @Override // com.bumptech.glide.load.p144b.AssetUriLoader.AbstractC2060a
        /* renamed from: a */
        public DataFetcher<InputStream> mo28391a(AssetManager assetManager, String str) {
            return new StreamAssetPathFetcher(assetManager, str);
        }
    }

    /* compiled from: AssetUriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a$b */
    /* loaded from: classes.dex */
    public static class C2061b implements AbstractC2060a<ParcelFileDescriptor>, ModelLoaderFactory<Uri, ParcelFileDescriptor> {

        /* renamed from: a */
        private final AssetManager f13271a;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        public C2061b(AssetManager assetManager) {
            this.f13271a = assetManager;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, ParcelFileDescriptor> mo11767a(MultiModelLoaderFactory rVar) {
            return new AssetUriLoader(this.f13271a, this);
        }

        @Override // com.bumptech.glide.load.p144b.AssetUriLoader.AbstractC2060a
        /* renamed from: a */
        public DataFetcher<ParcelFileDescriptor> mo28391a(AssetManager assetManager, String str) {
            return new FileDescriptorAssetPathFetcher(assetManager, str);
        }
    }
}
