package tencent.p429n2;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import tencent.p085c2.Priority;
import tencent.p086c3.ObjectKey;
import tencent.p212g2.DataSource;
import tencent.p212g2.Options;
import tencent.p243h2.DataFetcher;
import tencent.p429n2.ModelLoader;
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;

/* renamed from: tencent.n2.k */
/* loaded from: classes.dex */
public final class MediaStoreFileLoader implements ModelLoader<Uri, File> {

    /* renamed from: a */
    public final Context f14212a;

    /* compiled from: MediaStoreFileLoader.java */
    /* renamed from: tencent.n2.k$a */
    /* loaded from: classes.dex */
    public static final class C3360a implements ModelLoaderFactory<Uri, File> {

        /* renamed from: a */
        public final Context f14213a;

        public C3360a(Context context) {
            this.f14213a = context;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<Uri, File> mo97b(MultiModelLoaderFactory rVar) {
            return new MediaStoreFileLoader(this.f14213a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    /* compiled from: MediaStoreFileLoader.java */
    /* renamed from: tencent.n2.k$b */
    /* loaded from: classes.dex */
    public static class C3361b implements DataFetcher<File> {

        /* renamed from: c */
        public static final String[] f14214c = {"_data"};

        /* renamed from: a */
        public final Context f14215a;

        /* renamed from: b */
        public final Uri f14216b;

        public C3361b(Context context, Uri uri) {
            this.f14215a = context;
            this.f14216b = uri;
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: a */
        public Class<File> mo102a() {
            return File.class;
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: b */
        public void mo101b() {
        }

        @Override // tencent.p243h2.DataFetcher
        public void cancel() {
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: e */
        public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super File> aVar) {
            Cursor query = this.f14215a.getContentResolver().query(this.f14216b, f14214c, null, null, null);
            String str = null;
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        str = query.getString(query.getColumnIndexOrThrow("_data"));
                    }
                } finally {
                    query.close();
                }
            }
            if (TextUtils.isEmpty(str)) {
                StringBuilder T = outline.m3646T("Failed to find file path for: ");
                T.append(this.f14216b);
                aVar.mo6887c(new FileNotFoundException(T.toString()));
                return;
            }
            aVar.mo6886d(new File(str));
        }

        @Override // tencent.p243h2.DataFetcher
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    public MediaStoreFileLoader(Context context) {
        this.f14212a = context;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<File> mo99a(Uri uri, int i, int i2, Options oVar) {
        Uri uri2 = uri;
        return new ModelLoader.C3364a<>(new ObjectKey(uri2), new C3361b(this.f14212a, uri2));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(Uri uri) {
        return C5708a.m2894g0(uri);
    }
}
