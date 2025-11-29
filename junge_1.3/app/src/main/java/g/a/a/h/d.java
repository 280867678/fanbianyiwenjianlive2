package g.a.a.h;

import android.database.Cursor;
import net.sqlcipher.database.SQLiteDatabase;

/* loaded from: classes.dex */
public class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final SQLiteDatabase f3494a;

    public d(SQLiteDatabase sQLiteDatabase) {
        this.f3494a = sQLiteDatabase;
    }

    @Override // g.a.a.h.a
    public boolean a() {
        return this.f3494a.isDbLockedByCurrentThread();
    }

    @Override // g.a.a.h.a
    public void b() {
        this.f3494a.endTransaction();
    }

    @Override // g.a.a.h.a
    public void c() {
        this.f3494a.beginTransaction();
    }

    @Override // g.a.a.h.a
    public void close() {
        this.f3494a.close();
    }

    @Override // g.a.a.h.a
    public void d(String str) {
        this.f3494a.execSQL(str);
    }

    @Override // g.a.a.h.a
    public void e() {
        this.f3494a.setTransactionSuccessful();
    }

    @Override // g.a.a.h.a
    public Cursor f(String str, String[] strArr) {
        return this.f3494a.rawQuery(str, strArr);
    }

    @Override // g.a.a.h.a
    public c g(String str) {
        return new e(this.f3494a.compileStatement(str));
    }

    @Override // g.a.a.h.a
    public Object h() {
        return this.f3494a;
    }
}
