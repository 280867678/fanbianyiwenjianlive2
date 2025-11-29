package com.bumptech.glide.load.p250c;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p243a.p244a.MediaStoreUtil;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.p240f.ObjectKey;
import java.io.File;
import java.io.FileNotFoundException;

/* renamed from: com.bumptech.glide.load.c.k */
/* loaded from: classes.dex */
public final class MediaStoreFileLoader implements ModelLoader<Uri, File> {

    /* renamed from: a */
    private final Context f14138a;

    public MediaStoreFileLoader(Context context) {
        this.f14138a = context;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2845a<File> mo10693a(Uri uri, int i, int i2, Options jVar) {
        return new ModelLoader.C2845a<>(new ObjectKey(uri), new C2842b(this.f14138a, uri));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10694a(Uri uri) {
        return MediaStoreUtil.m11111a(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MediaStoreFileLoader.java */
    /* renamed from: com.bumptech.glide.load.c.k$b */
    /* loaded from: classes.dex */
    public static class C2842b implements DataFetcher<File> {

        /* renamed from: a */
        private static final String[] f14140a = {"_data"};

        /* renamed from: b */
        private final Context f14141b;

        /* renamed from: c */
        private final Uri f14142c;

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: b */
        public void mo10702b() {
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: c */
        public void mo10701c() {
        }

        C2842b(Context context, Uri uri) {
            this.f14141b = context;
            this.f14142c = uri;
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: a */
        public void mo10703a(Priority gVar, DataFetcher.AbstractC2739a<? super File> aVar) {
            Cursor query = this.f14141b.getContentResolver().query(this.f14142c, f14140a, null, null, null);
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
                aVar.mo10727a((Exception) new FileNotFoundException("Failed to find file path for: " + this.f14142c));
                return;
            }
            aVar.mo10726a((DataFetcher.AbstractC2739a<? super File>) new File(str));
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: a */
        public Class<File> mo10704a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: d */
        public DataSource mo10700d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: MediaStoreFileLoader.java */
    /* renamed from: com.bumptech.glide.load.c.k$a */
    /* loaded from: classes.dex */
    public static final class C2841a implements ModelLoaderFactory<Uri, File> {

        /* renamed from: a */
        private final Context f14139a;

        public C2841a(Context context) {
            this.f14139a = context;
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Uri, File> mo10692a(MultiModelLoaderFactory rVar) {
            return new MediaStoreFileLoader(this.f14139a);
        }
    }
}
