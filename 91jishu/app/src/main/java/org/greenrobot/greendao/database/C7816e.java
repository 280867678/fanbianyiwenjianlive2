package org.greenrobot.greendao.database;

import net.sqlcipher.database.SQLiteStatement;

/* renamed from: org.greenrobot.greendao.database.e */
/* loaded from: classes2.dex */
public class C7816e implements AbstractC7814c {

    /* renamed from: a */
    private final SQLiteStatement f30823a;

    public C7816e(SQLiteStatement sQLiteStatement) {
        this.f30823a = sQLiteStatement;
    }

    @Override // org.greenrobot.greendao.database.AbstractC7814c
    /* renamed from: a */
    public void mo110a(int i, String str) {
        this.f30823a.bindString(i, str);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7814c
    /* renamed from: b */
    public void mo109b(int i, long j) {
        this.f30823a.bindLong(i, j);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7814c
    /* renamed from: c */
    public void mo108c() {
        this.f30823a.clearBindings();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7814c
    public void close() {
        this.f30823a.close();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7814c
    /* renamed from: d */
    public Object mo107d() {
        return this.f30823a;
    }

    @Override // org.greenrobot.greendao.database.AbstractC7814c
    /* renamed from: e */
    public long mo106e() {
        return this.f30823a.executeInsert();
    }
}
