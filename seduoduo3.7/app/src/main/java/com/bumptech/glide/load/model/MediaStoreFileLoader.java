package com.bumptech.glide.load.model;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.signature.ObjectKey;
import com.lody.virtual.client.hook.providers.MediaProviderHook;
import java.io.File;
import java.io.FileNotFoundException;

/* loaded from: classes.dex */
public final class MediaStoreFileLoader implements ModelLoader<Uri, File> {

    /* renamed from: a */
    public final Context f11848a;

    /* loaded from: classes.dex */
    public static final class Factory implements ModelLoaderFactory<Uri, File> {

        /* renamed from: a */
        public final Context f11849a;

        public Factory(Context context) {
            this.f11849a = context;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, File> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new MediaStoreFileLoader(this.f11849a);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }
    }

    public MediaStoreFileLoader(Context context) {
        this.f11848a = context;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<File> mo14525a(@NonNull Uri uri, int i, int i2, @NonNull Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(uri), new FilePathFetcher(this.f11848a, uri));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(@NonNull Uri uri) {
        return MediaStoreUtil.m32983b(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class FilePathFetcher implements DataFetcher<File> {

        /* renamed from: a */
        public static final String[] f11850a = {MediaProviderHook.COLUMN_NAME};

        /* renamed from: b */
        public final Context f11851b;

        /* renamed from: c */
        public final Uri f11852c;

        public FilePathFetcher(Context context, Uri uri) {
            this.f11851b = context;
            this.f11852c = uri;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        /* renamed from: a */
        public void mo14518a(@NonNull Priority priority, @NonNull DataFetcher.DataCallback<? super File> dataCallback) {
            Cursor query = this.f11851b.getContentResolver().query(this.f11852c, f11850a, null, null, null);
            String str = null;
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        str = query.getString(query.getColumnIndexOrThrow(MediaProviderHook.COLUMN_NAME));
                    }
                } finally {
                    query.close();
                }
            }
            if (TextUtils.isEmpty(str)) {
                dataCallback.mo32636a((Exception) new FileNotFoundException("Failed to find file path for: " + this.f11852c));
                return;
            }
            dataCallback.mo32635a((DataFetcher.DataCallback<? super File>) new File(str));
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        /* renamed from: b */
        public void mo14517b() {
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<File> mo14519a() {
            return File.class;
        }
    }
}
