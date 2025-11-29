package h.a.b.h;

import android.database.Cursor;
import android.database.SQLException;
import net.sqlcipher.database.SQLiteDatabase;

/* compiled from: EncryptedDatabase.java */
/* loaded from: classes2.dex */
public class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final SQLiteDatabase f14724a;

    public d(SQLiteDatabase sQLiteDatabase) {
        this.f14724a = sQLiteDatabase;
    }

    @Override // h.a.b.h.a
    public Cursor a(String str, String[] strArr) {
        return this.f14724a.rawQuery(str, strArr);
    }

    @Override // h.a.b.h.a
    public c b(String str) {
        return new e(this.f14724a.compileStatement(str));
    }

    @Override // h.a.b.h.a
    public void c() {
        this.f14724a.setTransactionSuccessful();
    }

    @Override // h.a.b.h.a
    public boolean d() {
        return this.f14724a.isDbLockedByCurrentThread();
    }

    @Override // h.a.b.h.a
    public void e() {
        this.f14724a.endTransaction();
    }

    @Override // h.a.b.h.a
    public void a(String str) throws SQLException {
        this.f14724a.execSQL(str);
    }

    @Override // h.a.b.h.a
    public Object b() {
        return this.f14724a;
    }

    @Override // h.a.b.h.a
    public void a() {
        this.f14724a.beginTransaction();
    }
}
