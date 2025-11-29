package tencent.p460o2;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import tencent.p085c2.Priority;
import tencent.p086c3.ObjectKey;
import tencent.p212g2.DataSource;
import tencent.p212g2.Options;
import tencent.p243h2.DataFetcher;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderFactory;
import tencent.p429n2.MultiModelLoaderFactory;
import tencent.p676v1.C5708a;

/* renamed from: tencent.o2.d */
/* loaded from: classes.dex */
public final class QMediaStoreUriLoader<DataT> implements ModelLoader<Uri, DataT> {

    /* renamed from: a */
    public final Context f15424a;

    /* renamed from: b */
    public final ModelLoader<File, DataT> f15425b;

    /* renamed from: c */
    public final ModelLoader<Uri, DataT> f15426c;

    /* renamed from: d */
    public final Class<DataT> f15427d;

    /* compiled from: QMediaStoreUriLoader.java */
    /* renamed from: tencent.o2.d$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3647a<DataT> implements ModelLoaderFactory<Uri, DataT> {

        /* renamed from: a */
        public final Context f15428a;

        /* renamed from: b */
        public final Class<DataT> f15429b;

        public AbstractC3647a(Context context, Class<DataT> cls) {
            this.f15428a = context;
            this.f15429b = cls;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public final ModelLoader<Uri, DataT> mo97b(MultiModelLoaderFactory rVar) {
            return new QMediaStoreUriLoader(this.f15428a, rVar.m6882c(File.class, this.f15429b), rVar.m6882c(Uri.class, this.f15429b), this.f15429b);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public final void mo96c() {
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* renamed from: tencent.o2.d$b */
    /* loaded from: classes.dex */
    public static final class C3648b extends AbstractC3647a<ParcelFileDescriptor> {
        public C3648b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* renamed from: tencent.o2.d$c */
    /* loaded from: classes.dex */
    public static final class C3649c extends AbstractC3647a<InputStream> {
        public C3649c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* renamed from: tencent.o2.d$d */
    /* loaded from: classes.dex */
    public static final class C3650d<DataT> implements DataFetcher<DataT> {

        /* renamed from: k */
        public static final String[] f15430k = {"_data"};

        /* renamed from: a */
        public final Context f15431a;

        /* renamed from: b */
        public final ModelLoader<File, DataT> f15432b;

        /* renamed from: c */
        public final ModelLoader<Uri, DataT> f15433c;

        /* renamed from: d */
        public final Uri f15434d;

        /* renamed from: e */
        public final int f15435e;

        /* renamed from: f */
        public final int f15436f;

        /* renamed from: g */
        public final Options f15437g;

        /* renamed from: h */
        public final Class<DataT> f15438h;

        /* renamed from: i */
        public volatile boolean f15439i;

        /* renamed from: j */
        public volatile DataFetcher<DataT> f15440j;

        public C3650d(Context context, ModelLoader<File, DataT> nVar, ModelLoader<Uri, DataT> nVar2, Uri uri, int i, int i2, Options oVar, Class<DataT> cls) {
            this.f15431a = context.getApplicationContext();
            this.f15432b = nVar;
            this.f15433c = nVar2;
            this.f15434d = uri;
            this.f15435e = i;
            this.f15436f = i2;
            this.f15437g = oVar;
            this.f15438h = cls;
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: a */
        public Class<DataT> mo102a() {
            return this.f15438h;
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: b */
        public void mo101b() {
            DataFetcher<DataT> dVar = this.f15440j;
            if (dVar != null) {
                dVar.mo101b();
            }
        }

        /* renamed from: c */
        public final DataFetcher<DataT> m6434c() {
            ModelLoader.C3364a<DataT> aVar;
            Throwable th;
            Cursor cursor = null;
            if (Environment.isExternalStorageLegacy()) {
                ModelLoader<File, DataT> nVar = this.f15432b;
                Uri uri = this.f15434d;
                try {
                    Cursor query = this.f15431a.getContentResolver().query(uri, f15430k, null, null, null);
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                String string = query.getString(query.getColumnIndexOrThrow("_data"));
                                if (!TextUtils.isEmpty(string)) {
                                    File file = new File(string);
                                    query.close();
                                    aVar = nVar.mo99a(file, this.f15435e, this.f15436f, this.f15437g);
                                } else {
                                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                aVar = this.f15433c.mo99a(this.f15431a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0 ? MediaStore.setRequireOriginal(this.f15434d) : this.f15434d, this.f15435e, this.f15436f, this.f15437g);
            }
            if (aVar != null) {
                return aVar.f14224c;
            }
            return null;
        }

        @Override // tencent.p243h2.DataFetcher
        public void cancel() {
            this.f15439i = true;
            DataFetcher<DataT> dVar = this.f15440j;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: e */
        public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super DataT> aVar) {
            try {
                DataFetcher<DataT> c = m6434c();
                if (c == null) {
                    aVar.mo6887c(new IllegalArgumentException("Failed to build fetcher for: " + this.f15434d));
                    return;
                }
                this.f15440j = c;
                if (this.f15439i) {
                    cancel();
                } else {
                    c.mo100e(gVar, aVar);
                }
            } catch (FileNotFoundException e) {
                aVar.mo6887c(e);
            }
        }

        @Override // tencent.p243h2.DataFetcher
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    public QMediaStoreUriLoader(Context context, ModelLoader<File, DataT> nVar, ModelLoader<Uri, DataT> nVar2, Class<DataT> cls) {
        this.f15424a = context.getApplicationContext();
        this.f15425b = nVar;
        this.f15426c = nVar2;
        this.f15427d = cls;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a mo99a(Uri uri, int i, int i2, Options oVar) {
        Uri uri2 = uri;
        return new ModelLoader.C3364a(new ObjectKey(uri2), new C3650d(this.f15424a, this.f15425b, this.f15426c, uri2, i, i2, oVar, this.f15427d));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && C5708a.m2894g0(uri);
    }
}
