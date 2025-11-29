package com.bumptech.glide.load.model.stream;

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
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import com.lody.virtual.client.hook.providers.MediaProviderHook;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class QMediaStoreUriLoader<DataT> implements ModelLoader<Uri, DataT> {

    /* renamed from: a */
    public final Context f11910a;

    /* renamed from: b */
    public final ModelLoader<File, DataT> f11911b;

    /* renamed from: c */
    public final ModelLoader<Uri, DataT> f11912c;

    /* renamed from: d */
    public final Class<DataT> f11913d;

    /* loaded from: classes.dex */
    private static abstract class Factory<DataT> implements ModelLoaderFactory<Uri, DataT> {

        /* renamed from: a */
        public final Context f11914a;

        /* renamed from: b */
        public final Class<DataT> f11915b;

        public Factory(Context context, Class<DataT> cls) {
            this.f11914a = context;
            this.f11915b = cls;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public final ModelLoader<Uri, DataT> mo14521a(@NonNull MultiModelLoaderFactory multiModelLoaderFactory) {
            return new QMediaStoreUriLoader(this.f11914a, multiModelLoaderFactory.m32630a(File.class, this.f11915b), multiModelLoaderFactory.m32630a(Uri.class, this.f11915b), this.f11915b);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public final void mo14522a() {
        }
    }

    /* loaded from: classes.dex */
    public static final class FileDescriptorFactory extends Factory<ParcelFileDescriptor> {
        public FileDescriptorFactory(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* loaded from: classes.dex */
    public static final class InputStreamFactory extends Factory<InputStream> {
        public InputStreamFactory(Context context) {
            super(context, InputStream.class);
        }
    }

    public QMediaStoreUriLoader(Context context, ModelLoader<File, DataT> modelLoader, ModelLoader<Uri, DataT> modelLoader2, Class<DataT> cls) {
        this.f11910a = context.getApplicationContext();
        this.f11911b = modelLoader;
        this.f11912c = modelLoader2;
        this.f11913d = cls;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<DataT> mo14525a(@NonNull Uri uri, int i, int i2, @NonNull Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(uri), new QMediaStoreUriFetcher(this.f11910a, this.f11911b, this.f11912c, uri, i, i2, options, this.f11913d));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(@NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && MediaStoreUtil.m32983b(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class QMediaStoreUriFetcher<DataT> implements DataFetcher<DataT> {

        /* renamed from: a */
        public static final String[] f11916a = {MediaProviderHook.COLUMN_NAME};

        /* renamed from: b */
        public final Context f11917b;

        /* renamed from: c */
        public final ModelLoader<File, DataT> f11918c;

        /* renamed from: d */
        public final ModelLoader<Uri, DataT> f11919d;

        /* renamed from: e */
        public final Uri f11920e;

        /* renamed from: f */
        public final int f11921f;

        /* renamed from: g */
        public final int f11922g;

        /* renamed from: h */
        public final Options f11923h;

        /* renamed from: i */
        public final Class<DataT> f11924i;

        /* renamed from: j */
        public volatile boolean f11925j;
        @Nullable

        /* renamed from: k */
        public volatile DataFetcher<DataT> f11926k;

        public QMediaStoreUriFetcher(Context context, ModelLoader<File, DataT> modelLoader, ModelLoader<Uri, DataT> modelLoader2, Uri uri, int i, int i2, Options options, Class<DataT> cls) {
            this.f11917b = context.getApplicationContext();
            this.f11918c = modelLoader;
            this.f11919d = modelLoader2;
            this.f11920e = uri;
            this.f11921f = i;
            this.f11922g = i2;
            this.f11923h = options;
            this.f11924i = cls;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        /* renamed from: a */
        public void mo14518a(@NonNull Priority priority, @NonNull DataFetcher.DataCallback<? super DataT> dataCallback) {
            try {
                DataFetcher<DataT> d = m32589d();
                if (d == null) {
                    dataCallback.mo32636a((Exception) new IllegalArgumentException("Failed to build fetcher for: " + this.f11920e));
                    return;
                }
                this.f11926k = d;
                if (this.f11925j) {
                    cancel();
                } else {
                    d.mo14518a(priority, dataCallback);
                }
            } catch (FileNotFoundException e) {
                dataCallback.mo32636a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        /* renamed from: b */
        public void mo14517b() {
            DataFetcher<DataT> dataFetcher = this.f11926k;
            if (dataFetcher != null) {
                dataFetcher.mo14517b();
            }
        }

        @Nullable
        /* renamed from: c */
        public final ModelLoader.LoadData<DataT> m32590c() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f11918c.mo14525a(m32591a(this.f11920e), this.f11921f, this.f11922g, this.f11923h);
            }
            return this.f11919d.mo14525a(m32588e() ? MediaStore.setRequireOriginal(this.f11920e) : this.f11920e, this.f11921f, this.f11922g, this.f11923h);
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
            this.f11925j = true;
            DataFetcher<DataT> dataFetcher = this.f11926k;
            if (dataFetcher != null) {
                dataFetcher.cancel();
            }
        }

        @Nullable
        /* renamed from: d */
        public final DataFetcher<DataT> m32589d() throws FileNotFoundException {
            ModelLoader.LoadData<DataT> c = m32590c();
            if (c != null) {
                return c.f11860c;
            }
            return null;
        }

        /* renamed from: e */
        public final boolean m32588e() {
            return this.f11917b.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<DataT> mo14519a() {
            return this.f11924i;
        }

        @NonNull
        /* renamed from: a */
        public final File m32591a(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                cursor = this.f11917b.getContentResolver().query(uri, f11916a, null, null, null);
                if (cursor == null || !cursor.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursor.getString(cursor.getColumnIndexOrThrow(MediaProviderHook.COLUMN_NAME));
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
    }
}
