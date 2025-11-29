package com.bumptech.glide.load.p137b.p138a;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p135a.p136a.MediaStoreUtil;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.load.p137b.ModelLoaderFactory;
import com.bumptech.glide.load.p137b.MultiModelLoaderFactory;
import com.bumptech.glide.p134d.ObjectKey;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

@RequiresApi(29)
/* renamed from: com.bumptech.glide.load.b.a.f */
/* loaded from: classes.dex */
public final class QMediaStoreUriLoader<DataT> implements ModelLoader<Uri, DataT> {

    /* renamed from: a */
    private final Context f11540a;

    /* renamed from: b */
    private final ModelLoader<File, DataT> f11541b;

    /* renamed from: c */
    private final ModelLoader<Uri, DataT> f11542c;

    /* renamed from: d */
    private final Class<DataT> f11543d;

    QMediaStoreUriLoader(Context context, ModelLoader<File, DataT> nVar, ModelLoader<Uri, DataT> nVar2, Class<DataT> cls) {
        this.f11540a = context.getApplicationContext();
        this.f11541b = nVar;
        this.f11542c = nVar2;
        this.f11543d = cls;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<DataT> mo9389a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C1814a<>(new ObjectKey(uri), new C1786d(this.f11540a, this.f11541b, this.f11542c, uri, i, i2, fVar, this.f11543d));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && MediaStoreUtil.m25318a(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: QMediaStoreUriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a.f$d */
    /* loaded from: classes.dex */
    public static final class C1786d<DataT> implements DataFetcher<DataT> {

        /* renamed from: a */
        private static final String[] f11546a = {"_data"};

        /* renamed from: b */
        private final Context f11547b;

        /* renamed from: c */
        private final ModelLoader<File, DataT> f11548c;

        /* renamed from: d */
        private final ModelLoader<Uri, DataT> f11549d;

        /* renamed from: e */
        private final Uri f11550e;

        /* renamed from: f */
        private final int f11551f;

        /* renamed from: g */
        private final int f11552g;

        /* renamed from: h */
        private final Options f11553h;

        /* renamed from: i */
        private final Class<DataT> f11554i;

        /* renamed from: j */
        private volatile boolean f11555j;
        @Nullable

        /* renamed from: k */
        private volatile DataFetcher<DataT> f11556k;

        C1786d(Context context, ModelLoader<File, DataT> nVar, ModelLoader<Uri, DataT> nVar2, Uri uri, int i, int i2, Options fVar, Class<DataT> cls) {
            this.f11547b = context.getApplicationContext();
            this.f11548c = nVar;
            this.f11549d = nVar2;
            this.f11550e = uri;
            this.f11551f = i;
            this.f11552g = i2;
            this.f11553h = fVar;
            this.f11554i = cls;
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: a */
        public void mo9396a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC1760a<? super DataT> aVar) {
            try {
                DataFetcher<DataT> e = m25247e();
                if (e == null) {
                    aVar.mo24793a((Exception) new IllegalArgumentException("Failed to build fetcher for: " + this.f11550e));
                    return;
                }
                this.f11556k = e;
                if (this.f11555j) {
                    mo9394c();
                } else {
                    e.mo9396a(priority, aVar);
                }
            } catch (FileNotFoundException e2) {
                aVar.mo24793a((Exception) e2);
            }
        }

        @Nullable
        /* renamed from: e */
        private DataFetcher<DataT> m25247e() throws FileNotFoundException {
            ModelLoader.C1814a<DataT> f = m25246f();
            if (f != null) {
                return f.f11613c;
            }
            return null;
        }

        @Nullable
        /* renamed from: f */
        private ModelLoader.C1814a<DataT> m25246f() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f11548c.mo9389a(m25248a(this.f11550e), this.f11551f, this.f11552g, this.f11553h);
            }
            return this.f11549d.mo9389a(m25245g() ? MediaStore.setRequireOriginal(this.f11550e) : this.f11550e, this.f11551f, this.f11552g, this.f11553h);
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: b */
        public void mo9395b() {
            DataFetcher<DataT> dVar = this.f11556k;
            if (dVar != null) {
                dVar.mo9395b();
            }
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: c */
        public void mo9394c() {
            this.f11555j = true;
            DataFetcher<DataT> dVar = this.f11556k;
            if (dVar != null) {
                dVar.mo9394c();
            }
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<DataT> mo9397a() {
            return this.f11554i;
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo9393d() {
            return DataSource.LOCAL;
        }

        @NonNull
        /* renamed from: a */
        private File m25248a(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                cursor = this.f11547b.getContentResolver().query(uri, f11546a, null, null, null);
                if (cursor == null || !cursor.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    return new File(string);
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }

        /* renamed from: g */
        private boolean m25245g() {
            return this.f11547b.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    @RequiresApi(29)
    /* renamed from: com.bumptech.glide.load.b.a.f$c */
    /* loaded from: classes.dex */
    public static final class C1785c extends AbstractC1783a<InputStream> {
        public C1785c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    @RequiresApi(29)
    /* renamed from: com.bumptech.glide.load.b.a.f$b */
    /* loaded from: classes.dex */
    public static final class C1784b extends AbstractC1783a<ParcelFileDescriptor> {
        public C1784b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a.f$a */
    /* loaded from: classes.dex */
    private static abstract class AbstractC1783a<DataT> implements ModelLoaderFactory<Uri, DataT> {

        /* renamed from: a */
        private final Context f11544a;

        /* renamed from: b */
        private final Class<DataT> f11545b;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public final void mo9388a() {
        }

        AbstractC1783a(Context context, Class<DataT> cls) {
            this.f11544a = context;
            this.f11545b = cls;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public final ModelLoader<Uri, DataT> mo9387a(@NonNull MultiModelLoaderFactory rVar) {
            return new QMediaStoreUriLoader(this.f11544a, rVar.m25166b(File.class, this.f11545b), rVar.m25166b(Uri.class, this.f11545b), this.f11545b);
        }
    }
}
