package h.a.b.h;

import net.sqlcipher.database.SQLiteStatement;

/* compiled from: EncryptedDatabaseStatement.java */
/* loaded from: classes2.dex */
public class e implements c {

    /* renamed from: a  reason: collision with root package name */
    public final SQLiteStatement f14725a;

    public e(SQLiteStatement sQLiteStatement) {
        this.f14725a = sQLiteStatement;
    }

    @Override // h.a.b.h.c
    public void a(int i2, String str) {
        this.f14725a.bindString(i2, str);
    }

    @Override // h.a.b.h.c
    public Object b() {
        return this.f14725a;
    }

    @Override // h.a.b.h.c
    public long c() {
        return this.f14725a.executeInsert();
    }

    @Override // h.a.b.h.c
    public void close() {
        this.f14725a.close();
    }

    @Override // h.a.b.h.c
    public void execute() {
        this.f14725a.execute();
    }

    @Override // h.a.b.h.c
    public void a(int i2, long j) {
        this.f14725a.bindLong(i2, j);
    }

    @Override // h.a.b.h.c
    public void a() {
        this.f14725a.clearBindings();
    }
}
