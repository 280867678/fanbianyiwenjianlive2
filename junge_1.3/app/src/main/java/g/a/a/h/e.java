package g.a.a.h;

import net.sqlcipher.database.SQLiteStatement;

/* loaded from: classes.dex */
public class e implements c {

    /* renamed from: a  reason: collision with root package name */
    public final SQLiteStatement f3495a;

    public e(SQLiteStatement sQLiteStatement) {
        this.f3495a = sQLiteStatement;
    }

    @Override // g.a.a.h.c
    public long a() {
        return this.f3495a.simpleQueryForLong();
    }

    @Override // g.a.a.h.c
    public void b(int i, String str) {
        this.f3495a.bindString(i, str);
    }

    @Override // g.a.a.h.c
    public void c(int i, long j) {
        this.f3495a.bindLong(i, j);
    }

    @Override // g.a.a.h.c
    public void close() {
        this.f3495a.close();
    }

    @Override // g.a.a.h.c
    public void d() {
        this.f3495a.clearBindings();
    }

    @Override // g.a.a.h.c
    public Object e() {
        return this.f3495a;
    }

    @Override // g.a.a.h.c
    public void f() {
        this.f3495a.execute();
    }

    @Override // g.a.a.h.c
    public long g() {
        return this.f3495a.executeInsert();
    }
}
