package org.greenrobot.greendao.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* renamed from: org.greenrobot.greendao.database.f */
/* loaded from: classes2.dex */
public class C7817f implements AbstractC7812a {

    /* renamed from: a */
    private final SQLiteDatabase f30824a;

    public C7817f(SQLiteDatabase sQLiteDatabase) {
        this.f30824a = sQLiteDatabase;
    }

    @Override // org.greenrobot.greendao.database.AbstractC7812a
    /* renamed from: a */
    public void mo119a() {
        this.f30824a.beginTransaction();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7812a
    /* renamed from: b */
    public void mo118b(String str) {
        this.f30824a.execSQL(str);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7812a
    /* renamed from: c */
    public AbstractC7814c mo117c(String str) {
        return new C7818g(this.f30824a.compileStatement(str));
    }

    @Override // org.greenrobot.greendao.database.AbstractC7812a
    /* renamed from: d */
    public Object mo116d() {
        return this.f30824a;
    }

    @Override // org.greenrobot.greendao.database.AbstractC7812a
    /* renamed from: e */
    public void mo115e() {
        this.f30824a.setTransactionSuccessful();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7812a
    /* renamed from: f */
    public Cursor mo114f(String str, String[] strArr) {
        return this.f30824a.rawQuery(str, strArr);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7812a
    /* renamed from: g */
    public void mo113g(String str, Object[] objArr) {
        this.f30824a.execSQL(str, objArr);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7812a
    /* renamed from: h */
    public boolean mo112h() {
        return this.f30824a.isDbLockedByCurrentThread();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7812a
    /* renamed from: i */
    public void mo111i() {
        this.f30824a.endTransaction();
    }
}
