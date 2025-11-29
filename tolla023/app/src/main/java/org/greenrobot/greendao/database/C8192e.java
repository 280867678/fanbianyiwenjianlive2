package org.greenrobot.greendao.database;

import net.sqlcipher.database.SQLiteStatement;

/* renamed from: org.greenrobot.greendao.database.e */
/* loaded from: classes2.dex */
public class C8192e implements AbstractC8190c {

    /* renamed from: a */
    private final SQLiteStatement f31721a;

    public C8192e(SQLiteStatement sQLiteStatement) {
        this.f31721a = sQLiteStatement;
    }

    @Override // org.greenrobot.greendao.database.AbstractC8190c
    /* renamed from: a */
    public void mo110a(int i, String str) {
        this.f31721a.bindString(i, str);
    }

    @Override // org.greenrobot.greendao.database.AbstractC8190c
    /* renamed from: b */
    public void mo109b(int i, long j) {
        this.f31721a.bindLong(i, j);
    }

    @Override // org.greenrobot.greendao.database.AbstractC8190c
    /* renamed from: c */
    public void mo108c() {
        this.f31721a.clearBindings();
    }

    @Override // org.greenrobot.greendao.database.AbstractC8190c
    public void close() {
        this.f31721a.close();
    }

    @Override // org.greenrobot.greendao.database.AbstractC8190c
    /* renamed from: d */
    public Object mo107d() {
        return this.f31721a;
    }

    @Override // org.greenrobot.greendao.database.AbstractC8190c
    /* renamed from: e */
    public long mo106e() {
        return this.f31721a.executeInsert();
    }
}
