package g.a.a.h;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* loaded from: classes.dex */
public class g implements a {

    /* renamed from: a  reason: collision with root package name */
    public final SQLiteDatabase f3496a;

    public g(SQLiteDatabase sQLiteDatabase) {
        this.f3496a = sQLiteDatabase;
    }

    @Override // g.a.a.h.a
    public boolean a() {
        return this.f3496a.isDbLockedByCurrentThread();
    }

    @Override // g.a.a.h.a
    public void b() {
        this.f3496a.endTransaction();
    }

    @Override // g.a.a.h.a
    public void c() {
        this.f3496a.beginTransaction();
    }

    @Override // g.a.a.h.a
    public void close() {
        this.f3496a.close();
    }

    @Override // g.a.a.h.a
    public void d(String str) {
        this.f3496a.execSQL(str);
    }

    @Override // g.a.a.h.a
    public void e() {
        this.f3496a.setTransactionSuccessful();
    }

    @Override // g.a.a.h.a
    public Cursor f(String str, String[] strArr) {
        return this.f3496a.rawQuery(str, strArr);
    }

    @Override // g.a.a.h.a
    public c g(String str) {
        return new h(this.f3496a.compileStatement(str));
    }

    @Override // g.a.a.h.a
    public Object h() {
        return this.f3496a;
    }
}
