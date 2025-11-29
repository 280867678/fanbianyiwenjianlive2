package androidx.p046h.p047a.p048a;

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
import androidx.p046h.p047a.SimpleSQLiteQuery;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.p046h.p047a.SupportSQLiteQuery;
import androidx.p046h.p047a.SupportSQLiteStatement;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

/* renamed from: androidx.h.a.a.a */
/* loaded from: classes.dex */
class FrameworkSQLiteDatabase implements SupportSQLiteDatabase {

    /* renamed from: a */
    private static final String[] f6870a = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: b */
    private static final String[] f6871b = new String[0];

    /* renamed from: c */
    private final SQLiteDatabase f6872c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FrameworkSQLiteDatabase(SQLiteDatabase sQLiteDatabase) {
        this.f6872c = sQLiteDatabase;
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: a */
    public SupportSQLiteStatement mo37280a(String str) {
        return new FrameworkSQLiteStatement(this.f6872c.compileStatement(str));
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: a */
    public void mo37286a() {
        this.f6872c.beginTransaction();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: b */
    public void mo37273b() {
        this.f6872c.beginTransactionNonExclusive();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: a */
    public void mo37283a(SQLiteTransactionListener sQLiteTransactionListener) {
        this.f6872c.beginTransactionWithListener(sQLiteTransactionListener);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: b */
    public void mo37270b(SQLiteTransactionListener sQLiteTransactionListener) {
        this.f6872c.beginTransactionWithListenerNonExclusive(sQLiteTransactionListener);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: c */
    public void mo37267c() {
        this.f6872c.endTransaction();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: d */
    public void mo37263d() {
        this.f6872c.setTransactionSuccessful();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: e */
    public boolean mo37262e() {
        return this.f6872c.inTransaction();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: f */
    public boolean mo37261f() {
        return this.f6872c.isDbLockedByCurrentThread();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: g */
    public boolean mo37260g() {
        return this.f6872c.yieldIfContendedSafely();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: a */
    public boolean mo37284a(long j) {
        return this.f6872c.yieldIfContendedSafely(j);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: h */
    public int mo37259h() {
        return this.f6872c.getVersion();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: a */
    public void mo37285a(int i) {
        this.f6872c.setVersion(i);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: i */
    public long mo37258i() {
        return this.f6872c.getMaximumSize();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: b */
    public long mo37271b(long j) {
        return this.f6872c.setMaximumSize(j);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: j */
    public long mo37257j() {
        return this.f6872c.getPageSize();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: c */
    public void mo37265c(long j) {
        this.f6872c.setPageSize(j);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: b */
    public Cursor mo37269b(String str) {
        return mo37282a(new SimpleSQLiteQuery(str));
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: a */
    public Cursor mo37276a(String str, Object[] objArr) {
        return mo37282a(new SimpleSQLiteQuery(str, objArr));
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: a */
    public Cursor mo37282a(final SupportSQLiteQuery fVar) {
        return this.f6872c.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: androidx.h.a.a.a.1
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                fVar.mo35882a(new FrameworkSQLiteProgram(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, fVar.mo35878b(), f6871b, null);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    @RequiresApi(api = 16)
    /* renamed from: a */
    public Cursor mo37281a(final SupportSQLiteQuery fVar, CancellationSignal cancellationSignal) {
        return this.f6872c.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: androidx.h.a.a.a.2
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                fVar.mo35882a(new FrameworkSQLiteProgram(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, fVar.mo35878b(), f6871b, null, cancellationSignal);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: a */
    public long mo37279a(String str, int i, ContentValues contentValues) throws SQLException {
        return this.f6872c.insertWithOnConflict(str, null, contentValues, i);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: a */
    public int mo37277a(String str, String str2, Object[] objArr) {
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
        SupportSQLiteStatement a = mo37280a(sb.toString());
        SimpleSQLiteQuery.m37287a(a, objArr);
        return a.mo37228b();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: a */
    public int mo37278a(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
        if (contentValues == null || contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        StringBuilder sb = new StringBuilder(120);
        sb.append("UPDATE ");
        sb.append(f6870a[i]);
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
        SupportSQLiteStatement a = mo37280a(sb.toString());
        SimpleSQLiteQuery.m37287a(a, objArr2);
        return a.mo37228b();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: c */
    public void mo37264c(String str) throws SQLException {
        this.f6872c.execSQL(str);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: b */
    public void mo37268b(String str, Object[] objArr) throws SQLException {
        this.f6872c.execSQL(str, objArr);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: k */
    public boolean mo37256k() {
        return this.f6872c.isReadOnly();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: l */
    public boolean mo37255l() {
        return this.f6872c.isOpen();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: b */
    public boolean mo37272b(int i) {
        return this.f6872c.needUpgrade(i);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: m */
    public String mo37254m() {
        return this.f6872c.getPath();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: a */
    public void mo37275a(Locale locale) {
        this.f6872c.setLocale(locale);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: c */
    public void mo37266c(int i) {
        this.f6872c.setMaxSqlCacheSize(i);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    @RequiresApi(api = 16)
    /* renamed from: a */
    public void mo37274a(boolean z) {
        this.f6872c.setForeignKeyConstraintsEnabled(z);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: n */
    public boolean mo37253n() {
        return this.f6872c.enableWriteAheadLogging();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    @RequiresApi(api = 16)
    /* renamed from: o */
    public void mo37252o() {
        this.f6872c.disableWriteAheadLogging();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    @RequiresApi(api = 16)
    /* renamed from: p */
    public boolean mo37251p() {
        return this.f6872c.isWriteAheadLoggingEnabled();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: q */
    public List<Pair<String, String>> mo37250q() {
        return this.f6872c.getAttachedDbs();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteDatabase
    /* renamed from: r */
    public boolean mo37249r() {
        return this.f6872c.isDatabaseIntegrityOk();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f6872c.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m37294a(SQLiteDatabase sQLiteDatabase) {
        return this.f6872c == sQLiteDatabase;
    }
}
