package g.a.a.h;

import android.database.sqlite.SQLiteStatement;

/* loaded from: classes.dex */
public class h implements c {

    /* renamed from: a  reason: collision with root package name */
    public final SQLiteStatement f3497a;

    public h(SQLiteStatement sQLiteStatement) {
        this.f3497a = sQLiteStatement;
    }

    @Override // g.a.a.h.c
    public long a() {
        return this.f3497a.simpleQueryForLong();
    }

    @Override // g.a.a.h.c
    public void b(int i, String str) {
        this.f3497a.bindString(i, str);
    }

    @Override // g.a.a.h.c
    public void c(int i, long j) {
        this.f3497a.bindLong(i, j);
    }

    @Override // g.a.a.h.c
    public void close() {
        this.f3497a.close();
    }

    @Override // g.a.a.h.c
    public void d() {
        this.f3497a.clearBindings();
    }

    @Override // g.a.a.h.c
    public Object e() {
        return this.f3497a;
    }

    @Override // g.a.a.h.c
    public void f() {
        this.f3497a.execute();
    }

    @Override // g.a.a.h.c
    public long g() {
        return this.f3497a.executeInsert();
    }
}
