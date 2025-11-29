package org.greenrobot.greendao.database;

import android.database.sqlite.SQLiteStatement;

/* renamed from: org.greenrobot.greendao.database.g */
/* loaded from: classes2.dex */
public class C7790g implements AbstractC7786c {

    /* renamed from: a */
    private final SQLiteStatement f27976a;

    public C7790g(SQLiteStatement sQLiteStatement) {
        this.f27976a = sQLiteStatement;
    }

    @Override // org.greenrobot.greendao.database.AbstractC7786c
    /* renamed from: a */
    public void mo26479a(int i, String str) {
        this.f27976a.bindString(i, str);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7786c
    /* renamed from: b */
    public void mo26480b(int i, long j) {
        this.f27976a.bindLong(i, j);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7786c
    /* renamed from: c */
    public void mo26481c() {
        this.f27976a.clearBindings();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7786c
    public void close() {
        this.f27976a.close();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7786c
    /* renamed from: d */
    public Object mo26483d() {
        return this.f27976a;
    }

    @Override // org.greenrobot.greendao.database.AbstractC7786c
    /* renamed from: e */
    public long mo26484e() {
        return this.f27976a.executeInsert();
    }
}
