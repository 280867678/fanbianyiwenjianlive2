package androidx.room;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.room.z0;
import b.k.a.c;
import b.k.a.d;
import b.k.a.f;
import b.k.a.h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoClosingRoomOpenHelper.java */
/* loaded from: classes.dex */
public final class z0 implements d, c1 {
    @NonNull
    private final d o0;
    @NonNull
    private final a p0;
    @NonNull
    private final y0 q0;

    /* compiled from: AutoClosingRoomOpenHelper.java */
    /* loaded from: classes.dex */
    static final class a implements b.k.a.c {
        @NonNull
        private final y0 o0;

        a(@NonNull y0 y0Var) {
            this.o0 = y0Var;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ Object b(b.k.a.c cVar) {
            return null;
        }

        @Override // b.k.a.c
        public void C() {
            try {
                this.o0.e().C();
            } catch (Throwable th) {
                this.o0.b();
                throw th;
            }
        }

        @Override // b.k.a.c
        public List<Pair<String, String>> D() {
            return (List) this.o0.a(u.f1916a);
        }

        @Override // b.k.a.c
        public void E() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // b.k.a.c
        public boolean F() {
            return ((Boolean) this.o0.a(x0.f1928a)).booleanValue();
        }

        @Override // b.k.a.c
        public long G() {
            return ((Long) this.o0.a(w.f1925a)).longValue();
        }

        @Override // b.k.a.c
        public boolean H() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // b.k.a.c
        public void I() {
            b.k.a.c c2 = this.o0.c();
            if (c2 != null) {
                c2.I();
                return;
            }
            throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
        }

        @Override // b.k.a.c
        public long J() {
            return ((Long) this.o0.a(w0.f1926a)).longValue();
        }

        @Override // b.k.a.c
        public void K() {
            try {
                this.o0.e().K();
            } catch (Throwable th) {
                this.o0.b();
                throw th;
            }
        }

        @Override // b.k.a.c
        public boolean L() {
            return ((Boolean) this.o0.a(r0.f1902a)).booleanValue();
        }

        @Override // b.k.a.c
        public boolean M() {
            if (this.o0.c() == null) {
                return false;
            }
            return ((Boolean) this.o0.a(u0.f1917a)).booleanValue();
        }

        @Override // b.k.a.c
        public void N() {
            if (this.o0.c() != null) {
                try {
                    this.o0.c().N();
                } finally {
                    this.o0.b();
                }
            } else {
                throw new IllegalStateException("End transaction called but delegateDb is null");
            }
        }

        @Override // b.k.a.c
        public boolean O() {
            if (this.o0.c() == null) {
                return false;
            }
            return ((Boolean) this.o0.a(q0.f1897a)).booleanValue();
        }

        @Override // b.k.a.c
        @RequiresApi(api = 16)
        @SuppressLint({"UnsafeNewApiCall"})
        public boolean P() {
            return ((Boolean) this.o0.a(e.f1841a)).booleanValue();
        }

        void a() {
            this.o0.a(k.f1881a);
        }

        @Override // b.k.a.c
        public void b(SQLiteTransactionListener sQLiteTransactionListener) {
            try {
                this.o0.e().b(sQLiteTransactionListener);
            } catch (Throwable th) {
                this.o0.b();
                throw th;
            }
        }

        @Override // b.k.a.c
        public h c(String str) {
            return new b(str, this.o0);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.o0.a();
        }

        @Override // b.k.a.c
        public Cursor d(String str) {
            try {
                return new c(this.o0.e().d(str), this.o0);
            } catch (Throwable th) {
                this.o0.b();
                throw th;
            }
        }

        @Override // b.k.a.c
        public void e(final int i) {
            this.o0.a(new b.a.a.d.a() { // from class: androidx.room.n
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    return ((c) obj).e(i);
                }
            });
        }

        @Override // b.k.a.c
        public boolean f(final int i) {
            return ((Boolean) this.o0.a(new b.a.a.d.a() { // from class: androidx.room.d
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    Boolean valueOf;
                    valueOf = Boolean.valueOf(((c) obj).f(i));
                    return valueOf;
                }
            })).booleanValue();
        }

        @Override // b.k.a.c
        public void g(final int i) {
            this.o0.a(new b.a.a.d.a() { // from class: androidx.room.m
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    return ((c) obj).g(i);
                }
            });
        }

        @Override // b.k.a.c
        public int getVersion() {
            return ((Integer) this.o0.a(s0.f1909a)).intValue();
        }

        @Override // b.k.a.c
        public boolean isOpen() {
            b.k.a.c c2 = this.o0.c();
            if (c2 == null) {
                return false;
            }
            return c2.isOpen();
        }

        @Override // b.k.a.c
        public boolean isReadOnly() {
            return ((Boolean) this.o0.a(t.f1914a)).booleanValue();
        }

        @Override // b.k.a.c
        public boolean j(long j) {
            return ((Boolean) this.o0.a(r0.f1902a)).booleanValue();
        }

        @Override // b.k.a.c
        public long k(final long j) {
            return ((Long) this.o0.a(new b.a.a.d.a() { // from class: androidx.room.l
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    Long valueOf;
                    valueOf = Long.valueOf(((c) obj).k(j));
                    return valueOf;
                }
            })).longValue();
        }

        @Override // b.k.a.c
        public void l(final long j) {
            this.o0.a(new b.a.a.d.a() { // from class: androidx.room.f
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    return ((c) obj).l(j);
                }
            });
        }

        @Override // b.k.a.c
        public String t() {
            return (String) this.o0.a(v0.f1920a);
        }

        @Override // b.k.a.c
        public void a(SQLiteTransactionListener sQLiteTransactionListener) {
            try {
                this.o0.e().a(sQLiteTransactionListener);
            } catch (Throwable th) {
                this.o0.b();
                throw th;
            }
        }

        @Override // b.k.a.c
        public void b(final String str) throws SQLException {
            this.o0.a(new b.a.a.d.a() { // from class: androidx.room.q
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    return ((c) obj).b(str);
                }
            });
        }

        @Override // b.k.a.c
        public Cursor a(String str, Object[] objArr) {
            try {
                return new c(this.o0.e().a(str, objArr), this.o0);
            } catch (Throwable th) {
                this.o0.b();
                throw th;
            }
        }

        @Override // b.k.a.c
        public void b(final String str, final Object[] objArr) throws SQLException {
            this.o0.a(new b.a.a.d.a() { // from class: androidx.room.g
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    return ((c) obj).b(str, objArr);
                }
            });
        }

        @Override // b.k.a.c
        @RequiresApi(api = 16)
        @SuppressLint({"UnsafeNewApiCall"})
        public void b(final boolean z) {
            this.o0.a(new b.a.a.d.a() { // from class: androidx.room.i
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    return z0.a.a(z, (c) obj);
                }
            });
        }

        @Override // b.k.a.c
        public Cursor a(f fVar) {
            try {
                return new c(this.o0.e().a(fVar), this.o0);
            } catch (Throwable th) {
                this.o0.b();
                throw th;
            }
        }

        @Override // b.k.a.c
        @RequiresApi(api = 24)
        public Cursor a(f fVar, CancellationSignal cancellationSignal) {
            try {
                return new c(this.o0.e().a(fVar, cancellationSignal), this.o0);
            } catch (Throwable th) {
                this.o0.b();
                throw th;
            }
        }

        @Override // b.k.a.c
        public long a(final String str, final int i, final ContentValues contentValues) throws SQLException {
            return ((Long) this.o0.a(new b.a.a.d.a() { // from class: androidx.room.o
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    Long valueOf;
                    valueOf = Long.valueOf(((c) obj).a(str, i, contentValues));
                    return valueOf;
                }
            })).longValue();
        }

        @Override // b.k.a.c
        public int a(final String str, final String str2, final Object[] objArr) {
            return ((Integer) this.o0.a(new b.a.a.d.a() { // from class: androidx.room.p
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    Integer valueOf;
                    valueOf = Integer.valueOf(((c) obj).a(str, str2, objArr));
                    return valueOf;
                }
            })).intValue();
        }

        @Override // b.k.a.c
        public int a(final String str, final int i, final ContentValues contentValues, final String str2, final Object[] objArr) {
            return ((Integer) this.o0.a(new b.a.a.d.a() { // from class: androidx.room.h
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    Integer valueOf;
                    valueOf = Integer.valueOf(((c) obj).a(str, i, contentValues, str2, objArr));
                    return valueOf;
                }
            })).intValue();
        }

        @Override // b.k.a.c
        public void a(final Locale locale) {
            this.o0.a(new b.a.a.d.a() { // from class: androidx.room.j
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    return ((c) obj).a(locale);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ Object a(boolean z, b.k.a.c cVar) {
            if (Build.VERSION.SDK_INT < 16) {
                return null;
            }
            cVar.b(z);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ Boolean a(b.k.a.c cVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                return Boolean.valueOf(cVar.P());
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AutoClosingRoomOpenHelper.java */
    /* loaded from: classes.dex */
    public static class b implements h {
        private final String o0;
        private final ArrayList<Object> p0 = new ArrayList<>();
        private final y0 q0;

        b(String str, y0 y0Var) {
            this.o0 = str;
            this.q0 = y0Var;
        }

        private <T> T a(final b.a.a.d.a<h, T> aVar) {
            return (T) this.q0.a(new b.a.a.d.a() { // from class: androidx.room.s
                @Override // b.a.a.d.a
                public final Object a(Object obj) {
                    return z0.b.this.a(aVar, (c) obj);
                }
            });
        }

        @Override // b.k.a.h
        public void b() {
            a(r.f1901a);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // b.k.a.e
        public void d(int i) {
            a(i, (Object) null);
        }

        @Override // b.k.a.h
        public long u() {
            return ((Long) a(t0.f1915a)).longValue();
        }

        @Override // b.k.a.h
        public int v() {
            return ((Integer) a(androidx.room.a.f1800a)).intValue();
        }

        @Override // b.k.a.h
        public String w() {
            return (String) a(androidx.room.c.f1812a);
        }

        @Override // b.k.a.e
        public void x() {
            this.p0.clear();
        }

        @Override // b.k.a.h
        public long y() {
            return ((Long) a(v.f1919a)).longValue();
        }

        public /* synthetic */ Object a(b.a.a.d.a aVar, b.k.a.c cVar) {
            h c2 = cVar.c(this.o0);
            a(c2);
            return aVar.a(c2);
        }

        private void a(h hVar) {
            int i = 0;
            while (i < this.p0.size()) {
                int i2 = i + 1;
                Object obj = this.p0.get(i);
                if (obj == null) {
                    hVar.d(i2);
                } else if (obj instanceof Long) {
                    hVar.a(i2, ((Long) obj).longValue());
                } else if (obj instanceof Double) {
                    hVar.a(i2, ((Double) obj).doubleValue());
                } else if (obj instanceof String) {
                    hVar.a(i2, (String) obj);
                } else if (obj instanceof byte[]) {
                    hVar.a(i2, (byte[]) obj);
                }
                i = i2;
            }
        }

        private void a(int i, Object obj) {
            int i2 = i - 1;
            if (i2 >= this.p0.size()) {
                for (int size = this.p0.size(); size <= i2; size++) {
                    this.p0.add(null);
                }
            }
            this.p0.set(i2, obj);
        }

        @Override // b.k.a.e
        public void a(int i, long j) {
            a(i, Long.valueOf(j));
        }

        @Override // b.k.a.e
        public void a(int i, double d2) {
            a(i, Double.valueOf(d2));
        }

        @Override // b.k.a.e
        public void a(int i, String str) {
            a(i, (Object) str);
        }

        @Override // b.k.a.e
        public void a(int i, byte[] bArr) {
            a(i, (Object) bArr);
        }
    }

    /* compiled from: AutoClosingRoomOpenHelper.java */
    /* loaded from: classes.dex */
    private static final class c implements Cursor {
        private final Cursor o0;
        private final y0 p0;

        c(Cursor cursor, y0 y0Var) {
            this.o0 = cursor;
            this.p0 = y0Var;
        }

        @RequiresApi(api = 29)
        @SuppressLint({"UnsafeNewApiCall"})
        public void a(@NonNull ContentResolver contentResolver, @NonNull List<Uri> list) {
            this.o0.setNotificationUris(contentResolver, list);
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.o0.close();
            this.p0.b();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
            this.o0.copyStringToBuffer(i, charArrayBuffer);
        }

        @Override // android.database.Cursor
        @Deprecated
        public void deactivate() {
            this.o0.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i) {
            return this.o0.getBlob(i);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.o0.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.o0.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) throws IllegalArgumentException {
            return this.o0.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i) {
            return this.o0.getColumnName(i);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.o0.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.o0.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i) {
            return this.o0.getDouble(i);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.o0.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i) {
            return this.o0.getFloat(i);
        }

        @Override // android.database.Cursor
        public int getInt(int i) {
            return this.o0.getInt(i);
        }

        @Override // android.database.Cursor
        public long getLong(int i) {
            return this.o0.getLong(i);
        }

        @Override // android.database.Cursor
        @RequiresApi(api = 19)
        @SuppressLint({"UnsafeNewApiCall"})
        public Uri getNotificationUri() {
            return this.o0.getNotificationUri();
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.o0.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i) {
            return this.o0.getShort(i);
        }

        @Override // android.database.Cursor
        public String getString(int i) {
            return this.o0.getString(i);
        }

        @Override // android.database.Cursor
        public int getType(int i) {
            return this.o0.getType(i);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.o0.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.o0.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.o0.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.o0.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.o0.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.o0.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i) {
            return this.o0.isNull(i);
        }

        @Override // android.database.Cursor
        public boolean move(int i) {
            return this.o0.move(i);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.o0.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.o0.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.o0.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i) {
            return this.o0.moveToPosition(i);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.o0.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.o0.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.o0.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        @Deprecated
        public boolean requery() {
            return this.o0.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.o0.respond(bundle);
        }

        @Override // android.database.Cursor
        @RequiresApi(api = 23)
        @SuppressLint({"UnsafeNewApiCall"})
        public void setExtras(Bundle bundle) {
            this.o0.setExtras(bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.o0.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.o0.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.o0.unregisterDataSetObserver(dataSetObserver);
        }

        @Nullable
        @RequiresApi(api = 29)
        @SuppressLint({"UnsafeNewApiCall"})
        public List<Uri> a() {
            return this.o0.getNotificationUris();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z0(@NonNull d dVar, @NonNull y0 y0Var) {
        this.o0 = dVar;
        this.q0 = y0Var;
        y0Var.a(this.o0);
        this.p0 = new a(this.q0);
    }

    @Override // b.k.a.d
    @NonNull
    @RequiresApi(api = 24)
    public b.k.a.c A() {
        this.p0.a();
        return this.p0;
    }

    @Override // b.k.a.d
    @Nullable
    public String B() {
        return this.o0.B();
    }

    @Override // b.k.a.d
    @RequiresApi(api = 16)
    public void a(boolean z) {
        this.o0.a(z);
    }

    @NonNull
    b.k.a.c b() {
        return this.p0;
    }

    @Override // b.k.a.d, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.p0.close();
        } catch (IOException e) {
            androidx.room.c2.f.a((Exception) e);
        }
    }

    @Override // androidx.room.c1
    @NonNull
    public d getDelegate() {
        return this.o0;
    }

    @Override // b.k.a.d
    @NonNull
    @RequiresApi(api = 24)
    public b.k.a.c z() {
        this.p0.a();
        return this.p0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public y0 a() {
        return this.q0;
    }
}
