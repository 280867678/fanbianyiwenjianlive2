package com.bumptech.glide.load.p144b.p145a;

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
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p142a.p143a.MediaStoreUtil;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.load.p144b.ModelLoaderFactory;
import com.bumptech.glide.load.p144b.MultiModelLoaderFactory;
import com.bumptech.glide.p141d.ObjectKey;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

@RequiresApi(29)
/* renamed from: com.bumptech.glide.load.b.a.f */
/* loaded from: classes.dex */
public final class QMediaStoreUriLoader<DataT> implements ModelLoader<Uri, DataT> {

    /* renamed from: a */
    private final Context f13284a;

    /* renamed from: b */
    private final ModelLoader<File, DataT> f13285b;

    /* renamed from: c */
    private final ModelLoader<Uri, DataT> f13286c;

    /* renamed from: d */
    private final Class<DataT> f13287d;

    QMediaStoreUriLoader(Context context, ModelLoader<File, DataT> nVar, ModelLoader<Uri, DataT> nVar2, Class<DataT> cls) {
        this.f13284a = context.getApplicationContext();
        this.f13285b = nVar;
        this.f13286c = nVar2;
        this.f13287d = cls;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<DataT> mo11769a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C2098a<>(new ObjectKey(uri), new C2070d(this.f13284a, this.f13285b, this.f13286c, uri, i, i2, fVar, this.f13287d));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && MediaStoreUtil.m28451a(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: QMediaStoreUriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a.f$d */
    /* loaded from: classes.dex */
    public static final class C2070d<DataT> implements DataFetcher<DataT> {

        /* renamed from: a */
        private static final String[] f13290a = {"_data"};

        /* renamed from: b */
        private final Context f13291b;

        /* renamed from: c */
        private final ModelLoader<File, DataT> f13292c;

        /* renamed from: d */
        private final ModelLoader<Uri, DataT> f13293d;

        /* renamed from: e */
        private final Uri f13294e;

        /* renamed from: f */
        private final int f13295f;

        /* renamed from: g */
        private final int f13296g;

        /* renamed from: h */
        private final Options f13297h;

        /* renamed from: i */
        private final Class<DataT> f13298i;

        /* renamed from: j */
        private volatile boolean f13299j;
        @Nullable

        /* renamed from: k */
        private volatile DataFetcher<DataT> f13300k;

        C2070d(Context context, ModelLoader<File, DataT> nVar, ModelLoader<Uri, DataT> nVar2, Uri uri, int i, int i2, Options fVar, Class<DataT> cls) {
            this.f13291b = context.getApplicationContext();
            this.f13292c = nVar;
            this.f13293d = nVar2;
            this.f13294e = uri;
            this.f13295f = i;
            this.f13296g = i2;
            this.f13297h = fVar;
            this.f13298i = cls;
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: a */
        public void mo11776a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC2044a<? super DataT> aVar) {
            try {
                DataFetcher<DataT> e = m28380e();
                if (e == null) {
                    aVar.mo27926a((Exception) new IllegalArgumentException("Failed to build fetcher for: " + this.f13294e));
                    return;
                }
                this.f13300k = e;
                if (this.f13299j) {
                    mo11774c();
                } else {
                    e.mo11776a(priority, aVar);
                }
            } catch (FileNotFoundException e2) {
                aVar.mo27926a((Exception) e2);
            }
        }

        @Nullable
        /* renamed from: e */
        private DataFetcher<DataT> m28380e() throws FileNotFoundException {
            ModelLoader.C2098a<DataT> f = m28379f();
            if (f != null) {
                return f.f13357c;
            }
            return null;
        }

        @Nullable
        /* renamed from: f */
        private ModelLoader.C2098a<DataT> m28379f() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f13292c.mo11769a(m28381a(this.f13294e), this.f13295f, this.f13296g, this.f13297h);
            }
            return this.f13293d.mo11769a(m28378g() ? MediaStore.setRequireOriginal(this.f13294e) : this.f13294e, this.f13295f, this.f13296g, this.f13297h);
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: b */
        public void mo11775b() {
            DataFetcher<DataT> dVar = this.f13300k;
            if (dVar != null) {
                dVar.mo11775b();
            }
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: c */
        public void mo11774c() {
            this.f13299j = true;
            DataFetcher<DataT> dVar = this.f13300k;
            if (dVar != null) {
                dVar.mo11774c();
            }
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<DataT> mo11777a() {
            return this.f13298i;
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo11773d() {
            return DataSource.LOCAL;
        }

        @NonNull
        /* renamed from: a */
        private File m28381a(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                cursor = this.f13291b.getContentResolver().query(uri, f13290a, null, null, null);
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
        private boolean m28378g() {
            return this.f13291b.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    @RequiresApi(29)
    /* renamed from: com.bumptech.glide.load.b.a.f$c */
    /* loaded from: classes.dex */
    public static final class C2069c extends AbstractC2067a<InputStream> {
        public C2069c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    @RequiresApi(29)
    /* renamed from: com.bumptech.glide.load.b.a.f$b */
    /* loaded from: classes.dex */
    public static final class C2068b extends AbstractC2067a<ParcelFileDescriptor> {
        public C2068b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* renamed from: com.bumptech.glide.load.b.a.f$a */
    /* loaded from: classes.dex */
    private static abstract class AbstractC2067a<DataT> implements ModelLoaderFactory<Uri, DataT> {

        /* renamed from: a */
        private final Context f13288a;

        /* renamed from: b */
        private final Class<DataT> f13289b;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public final void mo11768a() {
        }

        AbstractC2067a(Context context, Class<DataT> cls) {
            this.f13288a = context;
            this.f13289b = cls;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public final ModelLoader<Uri, DataT> mo11767a(@NonNull MultiModelLoaderFactory rVar) {
            return new QMediaStoreUriLoader(this.f13288a, rVar.m28299b(File.class, this.f13289b), rVar.m28299b(Uri.class, this.f13289b), this.f13289b);
        }
    }
}
