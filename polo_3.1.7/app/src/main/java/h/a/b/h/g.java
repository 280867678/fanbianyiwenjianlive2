package h.a.b.h;

import android.database.sqlite.SQLiteStatement;

/* compiled from: StandardDatabaseStatement.java */
/* loaded from: classes2.dex */
public class g implements c {

    /* renamed from: a  reason: collision with root package name */
    public final SQLiteStatement f14727a;

    public g(SQLiteStatement sQLiteStatement) {
        this.f14727a = sQLiteStatement;
    }

    @Override // h.a.b.h.c
    public void a(int i2, String str) {
        this.f14727a.bindString(i2, str);
    }

    @Override // h.a.b.h.c
    public Object b() {
        return this.f14727a;
    }

    @Override // h.a.b.h.c
    public long c() {
        return this.f14727a.executeInsert();
    }

    @Override // h.a.b.h.c
    public void close() {
        this.f14727a.close();
    }

    @Override // h.a.b.h.c
    public void execute() {
        this.f14727a.execute();
    }

    @Override // h.a.b.h.c
    public void a(int i2, long j) {
        this.f14727a.bindLong(i2, j);
    }

    @Override // h.a.b.h.c
    public void a() {
        this.f14727a.clearBindings();
    }
}
