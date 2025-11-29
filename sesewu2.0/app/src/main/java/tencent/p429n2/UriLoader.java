package tencent.p429n2;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import tencent.p086c3.ObjectKey;
import tencent.p212g2.Options;
import tencent.p243h2.AssetFileDescriptorLocalUriFetcher;
import tencent.p243h2.DataFetcher;
import tencent.p243h2.FileDescriptorLocalUriFetcher;
import tencent.p243h2.StreamLocalUriFetcher;
import tencent.p429n2.ModelLoader;

/* renamed from: tencent.n2.w */
/* loaded from: classes.dex */
public class UriLoader<Data> implements ModelLoader<Uri, Data> {

    /* renamed from: b */
    public static final Set<String> f14258b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* renamed from: a */
    public final AbstractC3382c<Data> f14259a;

    /* compiled from: UriLoader.java */
    /* renamed from: tencent.n2.w$a */
    /* loaded from: classes.dex */
    public static final class C3380a implements ModelLoaderFactory<Uri, AssetFileDescriptor>, AbstractC3382c<AssetFileDescriptor> {

        /* renamed from: a */
        public final ContentResolver f14260a;

        public C3380a(ContentResolver contentResolver) {
            this.f14260a = contentResolver;
        }

        @Override // tencent.p429n2.UriLoader.AbstractC3382c
        /* renamed from: a */
        public DataFetcher<AssetFileDescriptor> mo6877a(Uri uri) {
            return new AssetFileDescriptorLocalUriFetcher(this.f14260a, uri);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<Uri, AssetFileDescriptor> mo97b(MultiModelLoaderFactory rVar) {
            return new UriLoader(this);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    /* compiled from: UriLoader.java */
    /* renamed from: tencent.n2.w$b */
    /* loaded from: classes.dex */
    public static class C3381b implements ModelLoaderFactory<Uri, ParcelFileDescriptor>, AbstractC3382c<ParcelFileDescriptor> {

        /* renamed from: a */
        public final ContentResolver f14261a;

        public C3381b(ContentResolver contentResolver) {
            this.f14261a = contentResolver;
        }

        @Override // tencent.p429n2.UriLoader.AbstractC3382c
        /* renamed from: a */
        public DataFetcher<ParcelFileDescriptor> mo6877a(Uri uri) {
            return new FileDescriptorLocalUriFetcher(this.f14261a, uri);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<Uri, ParcelFileDescriptor> mo97b(MultiModelLoaderFactory rVar) {
            return new UriLoader(this);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    /* compiled from: UriLoader.java */
    /* renamed from: tencent.n2.w$c */
    /* loaded from: classes.dex */
    public interface AbstractC3382c<Data> {
        /* renamed from: a */
        DataFetcher<Data> mo6877a(Uri uri);
    }

    /* compiled from: UriLoader.java */
    /* renamed from: tencent.n2.w$d */
    /* loaded from: classes.dex */
    public static class C3383d implements ModelLoaderFactory<Uri, InputStream>, AbstractC3382c<InputStream> {

        /* renamed from: a */
        public final ContentResolver f14262a;

        public C3383d(ContentResolver contentResolver) {
            this.f14262a = contentResolver;
        }

        @Override // tencent.p429n2.UriLoader.AbstractC3382c
        /* renamed from: a */
        public DataFetcher<InputStream> mo6877a(Uri uri) {
            return new StreamLocalUriFetcher(this.f14262a, uri);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<Uri, InputStream> mo97b(MultiModelLoaderFactory rVar) {
            return new UriLoader(this);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public UriLoader(AbstractC3382c<Data> cVar) {
        this.f14259a = cVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a mo99a(Uri uri, int i, int i2, Options oVar) {
        Uri uri2 = uri;
        return new ModelLoader.C3364a(new ObjectKey(uri2), this.f14259a.mo6877a(uri2));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(Uri uri) {
        return f14258b.contains(uri.getScheme());
    }
}
