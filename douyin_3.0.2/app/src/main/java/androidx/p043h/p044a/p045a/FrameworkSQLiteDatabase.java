package androidx.p043h.p044a.p045a;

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
import androidx.p043h.p044a.SimpleSQLiteQuery;
import androidx.p043h.p044a.SupportSQLiteDatabase;
import androidx.p043h.p044a.SupportSQLiteQuery;
import androidx.p043h.p044a.SupportSQLiteStatement;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

/* renamed from: androidx.h.a.a.a */
/* loaded from: classes.dex */
class FrameworkSQLiteDatabase implements SupportSQLiteDatabase {

    /* renamed from: a */
    private static final String[] f5423a = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: b */
    private static final String[] f5424b = new String[0];

    /* renamed from: c */
    private final SQLiteDatabase f5425c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FrameworkSQLiteDatabase(SQLiteDatabase sQLiteDatabase) {
        this.f5425c = sQLiteDatabase;
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: a */
    public SupportSQLiteStatement mo33604a(String str) {
        return new FrameworkSQLiteStatement(this.f5425c.compileStatement(str));
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: a */
    public void mo33610a() {
        this.f5425c.beginTransaction();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: b */
    public void mo33597b() {
        this.f5425c.beginTransactionNonExclusive();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: a */
    public void mo33607a(SQLiteTransactionListener sQLiteTransactionListener) {
        this.f5425c.beginTransactionWithListener(sQLiteTransactionListener);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: b */
    public void mo33594b(SQLiteTransactionListener sQLiteTransactionListener) {
        this.f5425c.beginTransactionWithListenerNonExclusive(sQLiteTransactionListener);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: c */
    public void mo33591c() {
        this.f5425c.endTransaction();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: d */
    public void mo33587d() {
        this.f5425c.setTransactionSuccessful();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: e */
    public boolean mo33586e() {
        return this.f5425c.inTransaction();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: f */
    public boolean mo33585f() {
        return this.f5425c.isDbLockedByCurrentThread();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: g */
    public boolean mo33584g() {
        return this.f5425c.yieldIfContendedSafely();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: a */
    public boolean mo33608a(long j) {
        return this.f5425c.yieldIfContendedSafely(j);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: h */
    public int mo33583h() {
        return this.f5425c.getVersion();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: a */
    public void mo33609a(int i) {
        this.f5425c.setVersion(i);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: i */
    public long mo33582i() {
        return this.f5425c.getMaximumSize();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: b */
    public long mo33595b(long j) {
        return this.f5425c.setMaximumSize(j);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: j */
    public long mo33581j() {
        return this.f5425c.getPageSize();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: c */
    public void mo33589c(long j) {
        this.f5425c.setPageSize(j);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: b */
    public Cursor mo33593b(String str) {
        return mo33606a(new SimpleSQLiteQuery(str));
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: a */
    public Cursor mo33600a(String str, Object[] objArr) {
        return mo33606a(new SimpleSQLiteQuery(str, objArr));
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: a */
    public Cursor mo33606a(final SupportSQLiteQuery fVar) {
        return this.f5425c.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: androidx.h.a.a.a.1
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                fVar.mo31885a(new FrameworkSQLiteProgram(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, fVar.mo31881b(), f5424b, null);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    @RequiresApi(api = 16)
    /* renamed from: a */
    public Cursor mo33605a(final SupportSQLiteQuery fVar, CancellationSignal cancellationSignal) {
        return this.f5425c.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: androidx.h.a.a.a.2
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                fVar.mo31885a(new FrameworkSQLiteProgram(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, fVar.mo31881b(), f5424b, null, cancellationSignal);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: a */
    public long mo33603a(String str, int i, ContentValues contentValues) throws SQLException {
        return this.f5425c.insertWithOnConflict(str, null, contentValues, i);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: a */
    public int mo33601a(String str, String str2, Object[] objArr) {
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
        SupportSQLiteStatement a = mo33604a(sb.toString());
        SimpleSQLiteQuery.m33611a(a, objArr);
        return a.mo33547b();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: a */
    public int mo33602a(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
        if (contentValues == null || contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        StringBuilder sb = new StringBuilder(120);
        sb.append("UPDATE ");
        sb.append(f5423a[i]);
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
        SupportSQLiteStatement a = mo33604a(sb.toString());
        SimpleSQLiteQuery.m33611a(a, objArr2);
        return a.mo33547b();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: c */
    public void mo33588c(String str) throws SQLException {
        this.f5425c.execSQL(str);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: b */
    public void mo33592b(String str, Object[] objArr) throws SQLException {
        this.f5425c.execSQL(str, objArr);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: k */
    public boolean mo33580k() {
        return this.f5425c.isReadOnly();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: l */
    public boolean mo33579l() {
        return this.f5425c.isOpen();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: b */
    public boolean mo33596b(int i) {
        return this.f5425c.needUpgrade(i);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: m */
    public String mo33578m() {
        return this.f5425c.getPath();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: a */
    public void mo33599a(Locale locale) {
        this.f5425c.setLocale(locale);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: c */
    public void mo33590c(int i) {
        this.f5425c.setMaxSqlCacheSize(i);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    @RequiresApi(api = 16)
    /* renamed from: a */
    public void mo33598a(boolean z) {
        this.f5425c.setForeignKeyConstraintsEnabled(z);
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: n */
    public boolean mo33577n() {
        return this.f5425c.enableWriteAheadLogging();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    @RequiresApi(api = 16)
    /* renamed from: o */
    public void mo33576o() {
        this.f5425c.disableWriteAheadLogging();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    @RequiresApi(api = 16)
    /* renamed from: p */
    public boolean mo33575p() {
        return this.f5425c.isWriteAheadLoggingEnabled();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: q */
    public List<Pair<String, String>> mo33574q() {
        return this.f5425c.getAttachedDbs();
    }

    @Override // androidx.p043h.p044a.SupportSQLiteDatabase
    /* renamed from: r */
    public boolean mo33573r() {
        return this.f5425c.isDatabaseIntegrityOk();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5425c.close();
    }
}
