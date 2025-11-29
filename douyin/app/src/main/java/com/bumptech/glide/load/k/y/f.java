package com.bumptech.glide.load.k.y;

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
import com.bumptech.glide.load.j.d;
import com.bumptech.glide.load.k.n;
import com.bumptech.glide.load.k.o;
import com.bumptech.glide.load.k.r;
import com.bumptech.glide.n.e;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* compiled from: QMediaStoreUriLoader.java */
@RequiresApi(29)
/* loaded from: classes.dex */
public final class f<DataT> implements n<Uri, DataT> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f4011a;

    /* renamed from: b  reason: collision with root package name */
    private final n<File, DataT> f4012b;

    /* renamed from: c  reason: collision with root package name */
    private final n<Uri, DataT> f4013c;

    /* renamed from: d  reason: collision with root package name */
    private final Class<DataT> f4014d;

    /* compiled from: QMediaStoreUriLoader.java */
    /* loaded from: classes.dex */
    private static abstract class a<DataT> implements o<Uri, DataT> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f4015a;

        /* renamed from: b  reason: collision with root package name */
        private final Class<DataT> f4016b;

        a(Context context, Class<DataT> cls) {
            this.f4015a = context;
            this.f4016b = cls;
        }

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public final n<Uri, DataT> a(@NonNull r rVar) {
            return new f(this.f4015a, rVar.a(File.class, this.f4016b), rVar.a(Uri.class, this.f4016b), this.f4016b);
        }

        @Override // com.bumptech.glide.load.k.o
        public final void a() {
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    @RequiresApi(29)
    /* loaded from: classes.dex */
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    @RequiresApi(29)
    /* loaded from: classes.dex */
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    f(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Class<DataT> cls) {
        this.f4011a = context.getApplicationContext();
        this.f4012b = nVar;
        this.f4013c = nVar2;
        this.f4014d = cls;
    }

    public n.a<DataT> a(@NonNull Uri uri, int i, int i2, @NonNull com.bumptech.glide.load.f fVar) {
        return new n.a<>(new e(uri), new d(this.f4011a, this.f4012b, this.f4013c, uri, i, i2, fVar, this.f4014d));
    }

    public boolean a(@NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && com.bumptech.glide.load.j.p.b.b(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: QMediaStoreUriLoader.java */
    /* loaded from: classes.dex */
    public static final class d<DataT> implements com.bumptech.glide.load.j.d<DataT> {
        private static final String[] y0 = {"_data"};
        private final Context o0;
        private final n<File, DataT> p0;
        private final n<Uri, DataT> q0;
        private final Uri r0;
        private final int s0;
        private final int t0;
        private final com.bumptech.glide.load.f u0;
        private final Class<DataT> v0;
        private volatile boolean w0;
        @Nullable
        private volatile com.bumptech.glide.load.j.d<DataT> x0;

        d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Uri uri, int i, int i2, com.bumptech.glide.load.f fVar, Class<DataT> cls) {
            this.o0 = context.getApplicationContext();
            this.p0 = nVar;
            this.q0 = nVar2;
            this.r0 = uri;
            this.s0 = i;
            this.t0 = i2;
            this.u0 = fVar;
            this.v0 = cls;
        }

        @Nullable
        private n.a<DataT> d() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.p0.a(a(this.r0), this.s0, this.t0, this.u0);
            }
            return this.q0.a(f() ? MediaStore.setRequireOriginal(this.r0) : this.r0, this.s0, this.t0, this.u0);
        }

        @Nullable
        private com.bumptech.glide.load.j.d<DataT> e() throws FileNotFoundException {
            n.a<DataT> d2 = d();
            if (d2 != null) {
                return d2.f3967c;
            }
            return null;
        }

        private boolean f() {
            return this.o0.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        @Override // com.bumptech.glide.load.j.d
        public void a(@NonNull Priority priority, @NonNull d.a<? super DataT> aVar) {
            try {
                com.bumptech.glide.load.j.d<DataT> e = e();
                if (e == null) {
                    aVar.a((Exception) new IllegalArgumentException("Failed to build fetcher for: " + this.r0));
                    return;
                }
                this.x0 = e;
                if (this.w0) {
                    cancel();
                } else {
                    e.a(priority, aVar);
                }
            } catch (FileNotFoundException e2) {
                aVar.a((Exception) e2);
            }
        }

        @Override // com.bumptech.glide.load.j.d
        public void b() {
            com.bumptech.glide.load.j.d<DataT> dVar = this.x0;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.j.d
        @NonNull
        public DataSource c() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.j.d
        public void cancel() {
            this.w0 = true;
            com.bumptech.glide.load.j.d<DataT> dVar = this.x0;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.j.d
        @NonNull
        public Class<DataT> a() {
            return this.v0;
        }

        @NonNull
        private File a(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                cursor = this.o0.getContentResolver().query(uri, y0, null, null, null);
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
    }
}
