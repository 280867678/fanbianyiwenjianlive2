package tencent.p366l1;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.CancellationSignal;
import android.util.Pair;
import java.util.List;
import tencent.p335k1.SimpleSQLiteQuery;
import tencent.p335k1.SupportSQLiteDatabase;
import tencent.p335k1.SupportSQLiteQuery;

/* renamed from: tencent.l1.a */
/* loaded from: classes.dex */
public class FrameworkSQLiteDatabase implements SupportSQLiteDatabase {

    /* renamed from: b */
    public static final String[] f13030b = new String[0];

    /* renamed from: a */
    public final SQLiteDatabase f13031a;

    /* compiled from: FrameworkSQLiteDatabase.java */
    /* renamed from: tencent.l1.a$a */
    /* loaded from: classes.dex */
    public class C3016a implements SQLiteDatabase.CursorFactory {

        /* renamed from: a */
        public final /* synthetic */ SupportSQLiteQuery f13032a;

        public C3016a(FrameworkSQLiteDatabase aVar, SupportSQLiteQuery eVar) {
            this.f13032a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f13032a.mo7551q(new FrameworkSQLiteProgram(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    /* compiled from: FrameworkSQLiteDatabase.java */
    /* renamed from: tencent.l1.a$b */
    /* loaded from: classes.dex */
    public class C3017b implements SQLiteDatabase.CursorFactory {

        /* renamed from: a */
        public final /* synthetic */ SupportSQLiteQuery f13033a;

        public C3017b(FrameworkSQLiteDatabase aVar, SupportSQLiteQuery eVar) {
            this.f13033a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f13033a.mo7551q(new FrameworkSQLiteProgram(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public FrameworkSQLiteDatabase(SQLiteDatabase sQLiteDatabase) {
        this.f13031a = sQLiteDatabase;
    }

    @Override // tencent.p335k1.SupportSQLiteDatabase
    /* renamed from: C */
    public Cursor mo7278C(SupportSQLiteQuery eVar, CancellationSignal cancellationSignal) {
        return this.f13031a.rawQueryWithFactory(new C3017b(this, eVar), eVar.mo7552b(), f13030b, null, cancellationSignal);
    }

    @Override // tencent.p335k1.SupportSQLiteDatabase
    /* renamed from: D */
    public boolean mo7277D() {
        return this.f13031a.inTransaction();
    }

    @Override // tencent.p335k1.SupportSQLiteDatabase
    /* renamed from: M */
    public boolean mo7276M() {
        return this.f13031a.isWriteAheadLoggingEnabled();
    }

    @Override // tencent.p335k1.SupportSQLiteDatabase
    /* renamed from: R */
    public void mo7275R() {
        this.f13031a.setTransactionSuccessful();
    }

    @Override // tencent.p335k1.SupportSQLiteDatabase
    /* renamed from: V */
    public void mo7274V() {
        this.f13031a.beginTransactionNonExclusive();
    }

    /* renamed from: b */
    public List<Pair<String, String>> m7273b() {
        return this.f13031a.getAttachedDbs();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f13031a.close();
    }

    @Override // tencent.p335k1.SupportSQLiteDatabase
    /* renamed from: e */
    public void mo7272e() {
        this.f13031a.endTransaction();
    }

    @Override // tencent.p335k1.SupportSQLiteDatabase
    /* renamed from: e0 */
    public Cursor mo7271e0(String str) {
        return mo7267r(new SimpleSQLiteQuery(str));
    }

    @Override // tencent.p335k1.SupportSQLiteDatabase
    /* renamed from: g */
    public void mo7270g() {
        this.f13031a.beginTransaction();
    }

    public boolean isOpen() {
        return this.f13031a.isOpen();
    }

    @Override // tencent.p335k1.SupportSQLiteDatabase
    /* renamed from: n */
    public void mo7269n(String str) {
        this.f13031a.execSQL(str);
    }

    /* renamed from: q */
    public String m7268q() {
        return this.f13031a.getPath();
    }

    @Override // tencent.p335k1.SupportSQLiteDatabase
    /* renamed from: r */
    public Cursor mo7267r(SupportSQLiteQuery eVar) {
        return this.f13031a.rawQueryWithFactory(new C3016a(this, eVar), eVar.mo7552b(), f13030b, null);
    }
}
