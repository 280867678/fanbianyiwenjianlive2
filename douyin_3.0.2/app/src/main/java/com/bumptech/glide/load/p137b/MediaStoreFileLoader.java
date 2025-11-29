package com.bumptech.glide.load.p137b;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p135a.p136a.MediaStoreUtil;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.p134d.ObjectKey;
import java.io.File;
import java.io.FileNotFoundException;

/* renamed from: com.bumptech.glide.load.b.k */
/* loaded from: classes.dex */
public final class MediaStoreFileLoader implements ModelLoader<Uri, File> {

    /* renamed from: a */
    private final Context f11599a;

    public MediaStoreFileLoader(Context context) {
        this.f11599a = context;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<File> mo9389a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C1814a<>(new ObjectKey(uri), new C1811b(this.f11599a, uri));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull Uri uri) {
        return MediaStoreUtil.m25318a(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MediaStoreFileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.k$b */
    /* loaded from: classes.dex */
    public static class C1811b implements DataFetcher<File> {

        /* renamed from: a */
        private static final String[] f11601a = {"_data"};

        /* renamed from: b */
        private final Context f11602b;

        /* renamed from: c */
        private final Uri f11603c;

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: b */
        public void mo9395b() {
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: c */
        public void mo9394c() {
        }

        C1811b(Context context, Uri uri) {
            this.f11602b = context;
            this.f11603c = uri;
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: a */
        public void mo9396a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC1760a<? super File> aVar) {
            Cursor query = this.f11602b.getContentResolver().query(this.f11603c, f11601a, null, null, null);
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
                aVar.mo24793a((Exception) new FileNotFoundException("Failed to find file path for: " + this.f11603c));
                return;
            }
            aVar.mo24792a((DataFetcher.AbstractC1760a<? super File>) new File(str));
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<File> mo9397a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo9393d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: MediaStoreFileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.k$a */
    /* loaded from: classes.dex */
    public static final class C1810a implements ModelLoaderFactory<Uri, File> {

        /* renamed from: a */
        private final Context f11600a;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        public C1810a(Context context) {
            this.f11600a = context;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, File> mo9387a(MultiModelLoaderFactory rVar) {
            return new MediaStoreFileLoader(this.f11600a);
        }
    }
}
