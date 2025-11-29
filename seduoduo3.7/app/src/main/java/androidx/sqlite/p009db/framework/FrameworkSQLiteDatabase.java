package androidx.sqlite.p009db.framework;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.sqlite.p009db.SimpleSQLiteQuery;
import androidx.sqlite.p009db.SupportSQLiteDatabase;
import androidx.sqlite.p009db.SupportSQLiteQuery;
import androidx.sqlite.p009db.SupportSQLiteStatement;
import java.io.IOException;
import java.util.List;

/* renamed from: androidx.sqlite.db.framework.FrameworkSQLiteDatabase */
/* loaded from: classes.dex */
public class FrameworkSQLiteDatabase implements SupportSQLiteDatabase {

    /* renamed from: a */
    public static final String[] f5813a = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: b */
    public static final String[] f5814b = new String[0];

    /* renamed from: c */
    public final SQLiteDatabase f5815c;

    public FrameworkSQLiteDatabase(SQLiteDatabase sQLiteDatabase) {
        this.f5815c = sQLiteDatabase;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: F */
    public String mo36751F() {
        return this.f5815c.getPath();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: I */
    public void mo36750I() {
        this.f5815c.beginTransaction();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: J */
    public List<Pair<String, String>> mo36749J() {
        return this.f5815c.getAttachedDbs();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: K */
    public void mo36748K() {
        this.f5815c.setTransactionSuccessful();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: L */
    public void mo36747L() {
        this.f5815c.beginTransactionNonExclusive();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: M */
    public void mo36746M() {
        this.f5815c.endTransaction();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: N */
    public boolean mo36745N() {
        return this.f5815c.inTransaction();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: O */
    public boolean mo36744O() {
        return this.f5815c.isWriteAheadLoggingEnabled();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: a */
    public Cursor mo36742a(final SupportSQLiteQuery supportSQLiteQuery) {
        return this.f5815c.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: androidx.sqlite.db.framework.FrameworkSQLiteDatabase.1
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                supportSQLiteQuery.mo36752a(new FrameworkSQLiteProgram(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, supportSQLiteQuery.mo36753a(), f5814b, null);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: c */
    public void mo36740c(String str) throws SQLException {
        this.f5815c.execSQL(str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5815c.close();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: d */
    public SupportSQLiteStatement mo36739d(String str) {
        return new FrameworkSQLiteStatement(this.f5815c.compileStatement(str));
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    public boolean isOpen() {
        return this.f5815c.isOpen();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    public Cursor query(String str) {
        return mo36742a(new SimpleSQLiteQuery(str));
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
    /* renamed from: a */
    public Cursor mo36741a(final SupportSQLiteQuery supportSQLiteQuery, CancellationSignal cancellationSignal) {
        return this.f5815c.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: androidx.sqlite.db.framework.FrameworkSQLiteDatabase.2
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                supportSQLiteQuery.mo36752a(new FrameworkSQLiteProgram(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, supportSQLiteQuery.mo36753a(), f5814b, null, cancellationSignal);
    }

    /* renamed from: a */
    public boolean m36743a(SQLiteDatabase sQLiteDatabase) {
        return this.f5815c == sQLiteDatabase;
    }
}
