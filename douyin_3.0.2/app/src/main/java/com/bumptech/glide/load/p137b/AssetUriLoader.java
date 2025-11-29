package com.bumptech.glide.load.p137b;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p135a.FileDescriptorAssetPathFetcher;
import com.bumptech.glide.load.p135a.StreamAssetPathFetcher;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.p134d.ObjectKey;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.a */
/* loaded from: classes.dex */
public class AssetUriLoader<Data> implements ModelLoader<Uri, Data> {

    /* renamed from: a */
    private static final String f11522a = "android_asset";

    /* renamed from: b */
    private static final String f11523b = "file:///android_asset/";

    /* renamed from: c */
    private static final int f11524c = 22;

    /* renamed from: d */
    private final AssetManager f11525d;

    /* renamed from: e */
    private final AbstractC1776a<Data> f11526e;

    /* compiled from: AssetUriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1776a<Data> {
        /* renamed from: a */
        DataFetcher<Data> mo25258a(AssetManager assetManager, String str);
    }

    public AssetUriLoader(AssetManager assetManager, AbstractC1776a<Data> aVar) {
        this.f11525d = assetManager;
        this.f11526e = aVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<Data> mo9389a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C1814a<>(new ObjectKey(uri), this.f11526e.mo25258a(this.f11525d, uri.toString().substring(f11524c)));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && f11522a.equals(uri.getPathSegments().get(0));
    }

    /* compiled from: AssetUriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a$c */
    /* loaded from: classes.dex */
    public static class C1778c implements AbstractC1776a<InputStream>, ModelLoaderFactory<Uri, InputStream> {

        /* renamed from: a */
        private final AssetManager f11528a;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        public C1778c(AssetManager assetManager) {
            this.f11528a = assetManager;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, InputStream> mo9387a(MultiModelLoaderFactory rVar) {
            return new AssetUriLoader(this.f11528a, this);
        }

        @Override // com.bumptech.glide.load.p137b.AssetUriLoader.AbstractC1776a
        /* renamed from: a */
        public DataFetcher<InputStream> mo25258a(AssetManager assetManager, String str) {
            return new StreamAssetPathFetcher(assetManager, str);
        }
    }

    /* compiled from: AssetUriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a$b */
    /* loaded from: classes.dex */
    public static class C1777b implements AbstractC1776a<ParcelFileDescriptor>, ModelLoaderFactory<Uri, ParcelFileDescriptor> {

        /* renamed from: a */
        private final AssetManager f11527a;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        public C1777b(AssetManager assetManager) {
            this.f11527a = assetManager;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, ParcelFileDescriptor> mo9387a(MultiModelLoaderFactory rVar) {
            return new AssetUriLoader(this.f11527a, this);
        }

        @Override // com.bumptech.glide.load.p137b.AssetUriLoader.AbstractC1776a
        /* renamed from: a */
        public DataFetcher<ParcelFileDescriptor> mo25258a(AssetManager assetManager, String str) {
            return new FileDescriptorAssetPathFetcher(assetManager, str);
        }
    }
}
