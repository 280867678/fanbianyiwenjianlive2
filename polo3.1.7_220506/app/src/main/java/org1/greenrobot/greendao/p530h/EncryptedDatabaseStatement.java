package org1.greenrobot.greendao.p530h;

import net.sqlcipher.database.SQLiteStatement;

/* renamed from: h.a.b.h.e */
/* loaded from: classes2.dex */
public class EncryptedDatabaseStatement implements DatabaseStatement {

    /* renamed from: a */
    public final SQLiteStatement f21021a;

    public EncryptedDatabaseStatement(SQLiteStatement sQLiteStatement) {
        this.f21021a = sQLiteStatement;
    }

    @Override // p522h.p523a.p528b.p530h.DatabaseStatement
    /* renamed from: a */
    public void mo219a(int i, String str) {
        this.f21021a.bindString(i, str);
    }

    @Override // p522h.p523a.p528b.p530h.DatabaseStatement
    /* renamed from: b */
    public Object mo218b() {
        return this.f21021a;
    }

    @Override // p522h.p523a.p528b.p530h.DatabaseStatement
    /* renamed from: c */
    public long mo217c() {
        return this.f21021a.executeInsert();
    }

    @Override // p522h.p523a.p528b.p530h.DatabaseStatement
    public void close() {
        this.f21021a.close();
    }

    @Override // p522h.p523a.p528b.p530h.DatabaseStatement
    public void execute() {
        this.f21021a.execute();
    }

    @Override // p522h.p523a.p528b.p530h.DatabaseStatement
    /* renamed from: a */
    public void mo220a(int i, long j) {
        this.f21021a.bindLong(i, j);
    }

    @Override // p522h.p523a.p528b.p530h.DatabaseStatement
    /* renamed from: a */
    public void mo221a() {
        this.f21021a.clearBindings();
    }
}
