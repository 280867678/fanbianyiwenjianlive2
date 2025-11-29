package com.bumptech.glide.load.k;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.j.d;
import com.bumptech.glide.load.k.n;
import com.bumptech.glide.n.e;
import java.io.File;
import java.io.FileNotFoundException;

/* compiled from: MediaStoreFileLoader.java */
/* loaded from: classes.dex */
public final class k implements n<Uri, File> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f3957a;

    /* compiled from: MediaStoreFileLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements o<Uri, File> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f3958a;

        public a(Context context) {
            this.f3958a = context;
        }

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<Uri, File> a(r rVar) {
            return new k(this.f3958a);
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }
    }

    public k(Context context) {
        this.f3957a = context;
    }

    public n.a<File> a(@NonNull Uri uri, int i, int i2, @NonNull f fVar) {
        return new n.a<>(new e(uri), new b(this.f3957a, uri));
    }

    public boolean a(@NonNull Uri uri) {
        return com.bumptech.glide.load.j.p.b.b(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MediaStoreFileLoader.java */
    /* loaded from: classes.dex */
    public static class b implements d<File> {
        private static final String[] q0 = {"_data"};
        private final Context o0;
        private final Uri p0;

        b(Context context, Uri uri) {
            this.o0 = context;
            this.p0 = uri;
        }

        @Override // com.bumptech.glide.load.j.d
        public void a(@NonNull Priority priority, @NonNull d.a<? super File> aVar) {
            Cursor query = this.o0.getContentResolver().query(this.p0, q0, null, null, null);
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
                aVar.a((Exception) new FileNotFoundException("Failed to find file path for: " + this.p0));
                return;
            }
            aVar.a((d.a<? super File>) new File(str));
        }

        @Override // com.bumptech.glide.load.j.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.j.d
        @NonNull
        public DataSource c() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.j.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.j.d
        @NonNull
        public Class<File> a() {
            return File.class;
        }
    }
}
