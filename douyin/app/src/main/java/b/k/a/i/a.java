package b.k.a.i;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import b.k.a.c;
import b.k.a.f;
import b.k.a.h;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

/* compiled from: FrameworkSQLiteDatabase.java */
/* loaded from: classes.dex */
class a implements c {
    private static final String[] p0 = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    private static final String[] q0 = new String[0];
    private final SQLiteDatabase o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FrameworkSQLiteDatabase.java */
    /* renamed from: b.k.a.i.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0086a implements SQLiteDatabase.CursorFactory {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f2556a;

        C0086a(f fVar) {
            this.f2556a = fVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f2556a.a(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    /* compiled from: FrameworkSQLiteDatabase.java */
    /* loaded from: classes.dex */
    class b implements SQLiteDatabase.CursorFactory {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f2558a;

        b(f fVar) {
            this.f2558a = fVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f2558a.a(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(SQLiteDatabase sQLiteDatabase) {
        this.o0 = sQLiteDatabase;
    }

    @Override // b.k.a.c
    public void C() {
        this.o0.beginTransaction();
    }

    @Override // b.k.a.c
    public List<Pair<String, String>> D() {
        return this.o0.getAttachedDbs();
    }

    @Override // b.k.a.c
    @RequiresApi(api = 16)
    public void E() {
        this.o0.disableWriteAheadLogging();
    }

    @Override // b.k.a.c
    public boolean F() {
        return this.o0.isDatabaseIntegrityOk();
    }

    @Override // b.k.a.c
    public long G() {
        return this.o0.getPageSize();
    }

    @Override // b.k.a.c
    public boolean H() {
        return this.o0.enableWriteAheadLogging();
    }

    @Override // b.k.a.c
    public void I() {
        this.o0.setTransactionSuccessful();
    }

    @Override // b.k.a.c
    public long J() {
        return this.o0.getMaximumSize();
    }

    @Override // b.k.a.c
    public void K() {
        this.o0.beginTransactionNonExclusive();
    }

    @Override // b.k.a.c
    public boolean L() {
        return this.o0.yieldIfContendedSafely();
    }

    @Override // b.k.a.c
    public boolean M() {
        return this.o0.isDbLockedByCurrentThread();
    }

    @Override // b.k.a.c
    public void N() {
        this.o0.endTransaction();
    }

    @Override // b.k.a.c
    public boolean O() {
        return this.o0.inTransaction();
    }

    @Override // b.k.a.c
    @RequiresApi(api = 16)
    public boolean P() {
        return this.o0.isWriteAheadLoggingEnabled();
    }

    @Override // b.k.a.c
    public void a(SQLiteTransactionListener sQLiteTransactionListener) {
        this.o0.beginTransactionWithListener(sQLiteTransactionListener);
    }

    @Override // b.k.a.c
    public void b(SQLiteTransactionListener sQLiteTransactionListener) {
        this.o0.beginTransactionWithListenerNonExclusive(sQLiteTransactionListener);
    }

    @Override // b.k.a.c
    public h c(String str) {
        return new e(this.o0.compileStatement(str));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.o0.close();
    }

    @Override // b.k.a.c
    public Cursor d(String str) {
        return a(new b.k.a.b(str));
    }

    @Override // b.k.a.c
    public void e(int i) {
        this.o0.setVersion(i);
    }

    @Override // b.k.a.c
    public boolean f(int i) {
        return this.o0.needUpgrade(i);
    }

    @Override // b.k.a.c
    public void g(int i) {
        this.o0.setMaxSqlCacheSize(i);
    }

    @Override // b.k.a.c
    public int getVersion() {
        return this.o0.getVersion();
    }

    @Override // b.k.a.c
    public boolean isOpen() {
        return this.o0.isOpen();
    }

    @Override // b.k.a.c
    public boolean isReadOnly() {
        return this.o0.isReadOnly();
    }

    @Override // b.k.a.c
    public boolean j(long j) {
        return this.o0.yieldIfContendedSafely(j);
    }

    @Override // b.k.a.c
    public long k(long j) {
        return this.o0.setMaximumSize(j);
    }

    @Override // b.k.a.c
    public void l(long j) {
        this.o0.setPageSize(j);
    }

    @Override // b.k.a.c
    public String t() {
        return this.o0.getPath();
    }

    @Override // b.k.a.c
    public Cursor a(String str, Object[] objArr) {
        return a(new b.k.a.b(str, objArr));
    }

    @Override // b.k.a.c
    public void b(String str) throws SQLException {
        this.o0.execSQL(str);
    }

    @Override // b.k.a.c
    public Cursor a(f fVar) {
        return this.o0.rawQueryWithFactory(new C0086a(fVar), fVar.c(), q0, null);
    }

    @Override // b.k.a.c
    public void b(String str, Object[] objArr) throws SQLException {
        this.o0.execSQL(str, objArr);
    }

    @Override // b.k.a.c
    @RequiresApi(api = 16)
    public void b(boolean z) {
        this.o0.setForeignKeyConstraintsEnabled(z);
    }

    @Override // b.k.a.c
    @RequiresApi(api = 16)
    public Cursor a(f fVar, CancellationSignal cancellationSignal) {
        return this.o0.rawQueryWithFactory(new b(fVar), fVar.c(), q0, null, cancellationSignal);
    }

    @Override // b.k.a.c
    public long a(String str, int i, ContentValues contentValues) throws SQLException {
        return this.o0.insertWithOnConflict(str, null, contentValues, i);
    }

    @Override // b.k.a.c
    public int a(String str, String str2, Object[] objArr) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM ");
        sb.append(str);
        if (TextUtils.isEmpty(str2)) {
            str3 = "";
        } else {
            str3 = " WHERE " + str2;
        }
        sb.append(str3);
        h c2 = c(sb.toString());
        b.k.a.b.a(c2, objArr);
        return c2.v();
    }

    @Override // b.k.a.c
    public int a(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
        if (contentValues == null || contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        StringBuilder sb = new StringBuilder(120);
        sb.append("UPDATE ");
        sb.append(p0[i]);
        sb.append(str);
        sb.append(" SET ");
        int size = contentValues.size();
        int length = objArr == null ? size : objArr.length + size;
        Object[] objArr2 = new Object[length];
        int i2 = 0;
        for (String str3 : contentValues.keySet()) {
            sb.append(i2 > 0 ? "," : "");
            sb.append(str3);
            i2++;
            objArr2[i2] = contentValues.get(str3);
            sb.append("=?");
        }
        if (objArr != null) {
            for (int i3 = size; i3 < length; i3++) {
                objArr2[i3] = objArr[i3 - size];
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(" WHERE ");
            sb.append(str2);
        }
        h c2 = c(sb.toString());
        b.k.a.b.a(c2, objArr2);
        return c2.v();
    }

    @Override // b.k.a.c
    public void a(Locale locale) {
        this.o0.setLocale(locale);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(SQLiteDatabase sQLiteDatabase) {
        return this.o0 == sQLiteDatabase;
    }
}
