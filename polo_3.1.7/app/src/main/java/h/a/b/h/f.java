package h.a.b.h;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* compiled from: StandardDatabase.java */
/* loaded from: classes2.dex */
public class f implements a {

    /* renamed from: a  reason: collision with root package name */
    public final SQLiteDatabase f14726a;

    public f(SQLiteDatabase sQLiteDatabase) {
        this.f14726a = sQLiteDatabase;
    }

    @Override // h.a.b.h.a
    public Cursor a(String str, String[] strArr) {
        return this.f14726a.rawQuery(str, strArr);
    }

    @Override // h.a.b.h.a
    public c b(String str) {
        return new g(this.f14726a.compileStatement(str));
    }

    @Override // h.a.b.h.a
    public void c() {
        this.f14726a.setTransactionSuccessful();
    }

    @Override // h.a.b.h.a
    public boolean d() {
        return this.f14726a.isDbLockedByCurrentThread();
    }

    @Override // h.a.b.h.a
    public void e() {
        this.f14726a.endTransaction();
    }

    @Override // h.a.b.h.a
    public void a(String str) throws SQLException {
        this.f14726a.execSQL(str);
    }

    @Override // h.a.b.h.a
    public Object b() {
        return this.f14726a;
    }

    @Override // h.a.b.h.a
    public void a() {
        this.f14726a.beginTransaction();
    }
}
