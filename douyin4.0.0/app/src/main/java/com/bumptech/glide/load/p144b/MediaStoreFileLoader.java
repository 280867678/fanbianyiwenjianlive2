package com.bumptech.glide.load.p144b;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p142a.p143a.MediaStoreUtil;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.p141d.ObjectKey;
import java.io.File;
import java.io.FileNotFoundException;

/* renamed from: com.bumptech.glide.load.b.k */
/* loaded from: classes.dex */
public final class MediaStoreFileLoader implements ModelLoader<Uri, File> {

    /* renamed from: a */
    private final Context f13343a;

    public MediaStoreFileLoader(Context context) {
        this.f13343a = context;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<File> mo11769a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C2098a<>(new ObjectKey(uri), new C2095b(this.f13343a, uri));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull Uri uri) {
        return MediaStoreUtil.m28451a(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MediaStoreFileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.k$b */
    /* loaded from: classes.dex */
    public static class C2095b implements DataFetcher<File> {

        /* renamed from: a */
        private static final String[] f13345a = {"_data"};

        /* renamed from: b */
        private final Context f13346b;

        /* renamed from: c */
        private final Uri f13347c;

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: b */
        public void mo11775b() {
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: c */
        public void mo11774c() {
        }

        C2095b(Context context, Uri uri) {
            this.f13346b = context;
            this.f13347c = uri;
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: a */
        public void mo11776a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC2044a<? super File> aVar) {
            Cursor query = this.f13346b.getContentResolver().query(this.f13347c, f13345a, null, null, null);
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
                aVar.mo27926a((Exception) new FileNotFoundException("Failed to find file path for: " + this.f13347c));
                return;
            }
            aVar.mo27925a((DataFetcher.AbstractC2044a<? super File>) new File(str));
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<File> mo11777a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo11773d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: MediaStoreFileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.k$a */
    /* loaded from: classes.dex */
    public static final class C2094a implements ModelLoaderFactory<Uri, File> {

        /* renamed from: a */
        private final Context f13344a;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        public C2094a(Context context) {
            this.f13344a = context;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Uri, File> mo11767a(MultiModelLoaderFactory rVar) {
            return new MediaStoreFileLoader(this.f13344a);
        }
    }
}
