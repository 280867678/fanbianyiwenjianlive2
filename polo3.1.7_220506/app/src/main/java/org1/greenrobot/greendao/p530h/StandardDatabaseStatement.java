package org1.greenrobot.greendao.p530h;

import android.database.sqlite.SQLiteStatement;

/* renamed from: h.a.b.h.g */
/* loaded from: classes2.dex */
public class StandardDatabaseStatement implements DatabaseStatement {

    /* renamed from: a */
    public final SQLiteStatement f21023a;

    public StandardDatabaseStatement(SQLiteStatement sQLiteStatement) {
        this.f21023a = sQLiteStatement;
    }

    @Override // p522h.p523a.p528b.p530h.DatabaseStatement
    /* renamed from: a */
    public void mo219a(int i, String str) {
        this.f21023a.bindString(i, str);
    }

    @Override // p522h.p523a.p528b.p530h.DatabaseStatement
    /* renamed from: b */
    public Object mo218b() {
        return this.f21023a;
    }

    @Override // p522h.p523a.p528b.p530h.DatabaseStatement
    /* renamed from: c */
    public long mo217c() {
        return this.f21023a.executeInsert();
    }

    @Override // p522h.p523a.p528b.p530h.DatabaseStatement
    public void close() {
        this.f21023a.close();
    }

    @Override // p522h.p523a.p528b.p530h.DatabaseStatement
    public void execute() {
        this.f21023a.execute();
    }

    @Override // p522h.p523a.p528b.p530h.DatabaseStatement
    /* renamed from: a */
    public void mo220a(int i, long j) {
        this.f21023a.bindLong(i, j);
    }

    @Override // p522h.p523a.p528b.p530h.DatabaseStatement
    /* renamed from: a */
    public void mo221a() {
        this.f21023a.clearBindings();
    }
}
