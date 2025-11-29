package tencent.p429n2;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import tencent.p086c3.ObjectKey;
import tencent.p212g2.Options;
import tencent.p243h2.DataFetcher;
import tencent.p243h2.FileDescriptorAssetPathFetcher;
import tencent.p243h2.StreamAssetPathFetcher;
import tencent.p429n2.ModelLoader;

/* renamed from: tencent.n2.a */
/* loaded from: classes.dex */
public class AssetUriLoader<Data> implements ModelLoader<Uri, Data> {

    /* renamed from: a */
    public final AssetManager f14180a;

    /* renamed from: b */
    public final AbstractC3335a<Data> f14181b;

    /* compiled from: AssetUriLoader.java */
    /* renamed from: tencent.n2.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3335a<Data> {
        /* renamed from: a */
        DataFetcher<Data> mo6903a(AssetManager assetManager, String str);
    }

    /* compiled from: AssetUriLoader.java */
    /* renamed from: tencent.n2.a$b */
    /* loaded from: classes.dex */
    public static class C3336b implements ModelLoaderFactory<Uri, ParcelFileDescriptor>, AbstractC3335a<ParcelFileDescriptor> {

        /* renamed from: a */
        public final AssetManager f14182a;

        public C3336b(AssetManager assetManager) {
            this.f14182a = assetManager;
        }

        @Override // tencent.p429n2.AssetUriLoader.AbstractC3335a
        /* renamed from: a */
        public DataFetcher<ParcelFileDescriptor> mo6903a(AssetManager assetManager, String str) {
            return new FileDescriptorAssetPathFetcher(assetManager, str);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<Uri, ParcelFileDescriptor> mo97b(MultiModelLoaderFactory rVar) {
            return new AssetUriLoader(this.f14182a, this);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    /* compiled from: AssetUriLoader.java */
    /* renamed from: tencent.n2.a$c */
    /* loaded from: classes.dex */
    public static class C3337c implements ModelLoaderFactory<Uri, InputStream>, AbstractC3335a<InputStream> {

        /* renamed from: a */
        public final AssetManager f14183a;

        public C3337c(AssetManager assetManager) {
            this.f14183a = assetManager;
        }

        @Override // tencent.p429n2.AssetUriLoader.AbstractC3335a
        /* renamed from: a */
        public DataFetcher<InputStream> mo6903a(AssetManager assetManager, String str) {
            return new StreamAssetPathFetcher(assetManager, str);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<Uri, InputStream> mo97b(MultiModelLoaderFactory rVar) {
            return new AssetUriLoader(this.f14183a, this);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public AssetUriLoader(AssetManager assetManager, AbstractC3335a<Data> aVar) {
        this.f14180a = assetManager;
        this.f14181b = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a mo99a(Uri uri, int i, int i2, Options oVar) {
        Uri uri2 = uri;
        return new ModelLoader.C3364a(new ObjectKey(uri2), this.f14181b.mo6903a(this.f14180a, uri2.toString().substring(22)));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(Uri uri) {
        Uri uri2 = uri;
        return "file".equals(uri2.getScheme()) && !uri2.getPathSegments().isEmpty() && "android_asset".equals(uri2.getPathSegments().get(0));
    }
}
