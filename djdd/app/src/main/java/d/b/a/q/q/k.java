package d.b.a.q.q;

import a.b.a.g0;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import d.b.a.i;
import d.b.a.q.o.d;
import d.b.a.q.q.n;
import d.b.a.v.d;
import java.io.File;
import java.io.FileNotFoundException;

/* compiled from: MediaStoreFileLoader.java */
/* loaded from: classes.dex */
public final class k implements n<Uri, File> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f6858a;

    /* compiled from: MediaStoreFileLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements o<Uri, File> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f6859a;

        public a(Context context) {
            this.f6859a = context;
        }

        @Override // d.b.a.q.q.o
        @g0
        public n<Uri, File> a(r rVar) {
            return new k(this.f6859a);
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    public k(Context context) {
        this.f6858a = context;
    }

    public n.a<File> a(@g0 Uri uri, int i2, int i3, @g0 d.b.a.q.k kVar) {
        return new n.a<>(new d(uri), new b(this.f6858a, uri));
    }

    public boolean a(@g0 Uri uri) {
        return d.b.a.q.o.o.b.b(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MediaStoreFileLoader.java */
    /* loaded from: classes.dex */
    public static class b implements d.b.a.q.o.d<File> {

        /* renamed from: c  reason: collision with root package name */
        private static final String[] f6860c = {"_data"};

        /* renamed from: a  reason: collision with root package name */
        private final Context f6861a;

        /* renamed from: b  reason: collision with root package name */
        private final Uri f6862b;

        b(Context context, Uri uri) {
            this.f6861a = context;
            this.f6862b = uri;
        }

        @Override // d.b.a.q.o.d
        public void a(@g0 i iVar, @g0 d.a<? super File> aVar) {
            Cursor query = this.f6861a.getContentResolver().query(this.f6862b, f6860c, null, null, null);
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
                aVar.a((Exception) new FileNotFoundException("Failed to find file path for: " + this.f6862b));
                return;
            }
            aVar.a((d.a<? super File>) new File(str));
        }

        @Override // d.b.a.q.o.d
        public void b() {
        }

        @Override // d.b.a.q.o.d
        @g0
        public d.b.a.q.a c() {
            return d.b.a.q.a.LOCAL;
        }

        @Override // d.b.a.q.o.d
        public void cancel() {
        }

        @Override // d.b.a.q.o.d
        @g0
        public Class<File> a() {
            return File.class;
        }
    }
}
