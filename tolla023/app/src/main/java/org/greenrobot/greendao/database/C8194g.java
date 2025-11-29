package org.greenrobot.greendao.database;

import android.database.sqlite.SQLiteStatement;

/* renamed from: org.greenrobot.greendao.database.g */
/* loaded from: classes2.dex */
public class C8194g implements AbstractC8190c {

    /* renamed from: a */
    private final SQLiteStatement f31723a;

    public C8194g(SQLiteStatement sQLiteStatement) {
        this.f31723a = sQLiteStatement;
    }

    @Override // org.greenrobot.greendao.database.AbstractC8190c
    /* renamed from: a */
    public void mo110a(int i, String str) {
        this.f31723a.bindString(i, str);
    }

    @Override // org.greenrobot.greendao.database.AbstractC8190c
    /* renamed from: b */
    public void mo109b(int i, long j) {
        this.f31723a.bindLong(i, j);
    }

    @Override // org.greenrobot.greendao.database.AbstractC8190c
    /* renamed from: c */
    public void mo108c() {
        this.f31723a.clearBindings();
    }

    @Override // org.greenrobot.greendao.database.AbstractC8190c
    public void close() {
        this.f31723a.close();
    }

    @Override // org.greenrobot.greendao.database.AbstractC8190c
    /* renamed from: d */
    public Object mo107d() {
        return this.f31723a;
    }

    @Override // org.greenrobot.greendao.database.AbstractC8190c
    /* renamed from: e */
    public long mo106e() {
        return this.f31723a.executeInsert();
    }
}
