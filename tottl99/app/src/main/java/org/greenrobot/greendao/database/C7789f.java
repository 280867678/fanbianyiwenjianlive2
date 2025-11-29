package org.greenrobot.greendao.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* renamed from: org.greenrobot.greendao.database.f */
/* loaded from: classes2.dex */
public class C7789f implements AbstractC7784a {

    /* renamed from: a */
    private final SQLiteDatabase f27975a;

    public C7789f(SQLiteDatabase sQLiteDatabase) {
        this.f27975a = sQLiteDatabase;
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: a */
    public void mo26465a() {
        this.f27975a.beginTransaction();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: b */
    public void mo26466b(String str) {
        this.f27975a.execSQL(str);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: c */
    public AbstractC7786c mo26467c(String str) {
        return new C7790g(this.f27975a.compileStatement(str));
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: d */
    public Object mo26468d() {
        return this.f27975a;
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: e */
    public void mo26469e() {
        this.f27975a.setTransactionSuccessful();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: f */
    public Cursor mo26470f(String str, String[] strArr) {
        return this.f27975a.rawQuery(str, strArr);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: g */
    public void mo26471g(String str, Object[] objArr) {
        this.f27975a.execSQL(str, objArr);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: h */
    public boolean mo26472h() {
        return this.f27975a.isDbLockedByCurrentThread();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: i */
    public void mo26473i() {
        this.f27975a.endTransaction();
    }
}
