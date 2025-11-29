package com.bumptech.glide.load.p250c;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p243a.FileDescriptorAssetPathFetcher;
import com.bumptech.glide.load.p243a.StreamAssetPathFetcher;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.p240f.ObjectKey;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.c.a */
/* loaded from: classes.dex */
public class AssetUriLoader<Data> implements ModelLoader<Uri, Data> {

    /* renamed from: a */
    private static final int f14089a = 22;

    /* renamed from: b */
    private final AssetManager f14090b;

    /* renamed from: c */
    private final AbstractC2810a<Data> f14091c;

    /* compiled from: AssetUriLoader.java */
    /* renamed from: com.bumptech.glide.load.c.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2810a<Data> {
        /* renamed from: a */
        DataFetcher<Data> mo10788a(AssetManager assetManager, String str);
    }

    public AssetUriLoader(AssetManager assetManager, AbstractC2810a<Data> aVar) {
        this.f14090b = assetManager;
        this.f14091c = aVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2845a<Data> mo10693a(Uri uri, int i, int i2, Options jVar) {
        return new ModelLoader.C2845a<>(new ObjectKey(uri), this.f14091c.mo10788a(this.f14090b, uri.toString().substring(f14089a)));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10694a(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    /* compiled from: AssetUriLoader.java */
    /* renamed from: com.bumptech.glide.load.c.a$c */
    /* loaded from: classes.dex */
    public static class C2812c implements AbstractC2810a<InputStream>, ModelLoaderFactory<Uri, InputStream> {

        /* renamed from: a */
        private final AssetManager f14093a;

        public C2812c(AssetManager assetManager) {
            this.f14093a = assetManager;
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo10692a(MultiModelLoaderFactory rVar) {
            return new AssetUriLoader(this.f14093a, this);
        }

        @Override // com.bumptech.glide.load.p250c.AssetUriLoader.AbstractC2810a
        /* renamed from: a */
        public DataFetcher<InputStream> mo10788a(AssetManager assetManager, String str) {
            return new StreamAssetPathFetcher(assetManager, str);
        }
    }

    /* compiled from: AssetUriLoader.java */
    /* renamed from: com.bumptech.glide.load.c.a$b */
    /* loaded from: classes.dex */
    public static class C2811b implements AbstractC2810a<ParcelFileDescriptor>, ModelLoaderFactory<Uri, ParcelFileDescriptor> {

        /* renamed from: a */
        private final AssetManager f14092a;

        public C2811b(AssetManager assetManager) {
            this.f14092a = assetManager;
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Uri, ParcelFileDescriptor> mo10692a(MultiModelLoaderFactory rVar) {
            return new AssetUriLoader(this.f14092a, this);
        }

        @Override // com.bumptech.glide.load.p250c.AssetUriLoader.AbstractC2810a
        /* renamed from: a */
        public DataFetcher<ParcelFileDescriptor> mo10788a(AssetManager assetManager, String str) {
            return new FileDescriptorAssetPathFetcher(assetManager, str);
        }
    }
}
