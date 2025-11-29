package org.greenrobot.greendao.database;

import net.sqlcipher.database.SQLiteStatement;

/* renamed from: org.greenrobot.greendao.database.e */
/* loaded from: classes2.dex */
public class C7788e implements AbstractC7786c {

    /* renamed from: a */
    private final SQLiteStatement f27974a;

    public C7788e(SQLiteStatement sQLiteStatement) {
        this.f27974a = sQLiteStatement;
    }

    @Override // org.greenrobot.greendao.database.AbstractC7786c
    /* renamed from: a */
    public void mo26479a(int i, String str) {
        this.f27974a.bindString(i, str);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7786c
    /* renamed from: b */
    public void mo26480b(int i, long j) {
        this.f27974a.bindLong(i, j);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7786c
    /* renamed from: c */
    public void mo26481c() {
        this.f27974a.clearBindings();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7786c
    public void close() {
        this.f27974a.close();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7786c
    /* renamed from: d */
    public Object mo26483d() {
        return this.f27974a;
    }

    @Override // org.greenrobot.greendao.database.AbstractC7786c
    /* renamed from: e */
    public long mo26484e() {
        return this.f27974a.executeInsert();
    }
}
