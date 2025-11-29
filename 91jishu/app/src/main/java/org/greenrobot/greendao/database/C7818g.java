package org.greenrobot.greendao.database;

import android.database.sqlite.SQLiteStatement;

/* renamed from: org.greenrobot.greendao.database.g */
/* loaded from: classes2.dex */
public class C7818g implements AbstractC7814c {

    /* renamed from: a */
    private final SQLiteStatement f30825a;

    public C7818g(SQLiteStatement sQLiteStatement) {
        this.f30825a = sQLiteStatement;
    }

    @Override // org.greenrobot.greendao.database.AbstractC7814c
    /* renamed from: a */
    public void mo110a(int i, String str) {
        this.f30825a.bindString(i, str);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7814c
    /* renamed from: b */
    public void mo109b(int i, long j) {
        this.f30825a.bindLong(i, j);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7814c
    /* renamed from: c */
    public void mo108c() {
        this.f30825a.clearBindings();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7814c
    public void close() {
        this.f30825a.close();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7814c
    /* renamed from: d */
    public Object mo107d() {
        return this.f30825a;
    }

    @Override // org.greenrobot.greendao.database.AbstractC7814c
    /* renamed from: e */
    public long mo106e() {
        return this.f30825a.executeInsert();
    }
}
