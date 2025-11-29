package org.greenrobot.greendao.database;

import android.database.Cursor;
import net.sqlcipher.database.SQLiteDatabase;

/* renamed from: org.greenrobot.greendao.database.d */
/* loaded from: classes2.dex */
public class C7787d implements AbstractC7784a {

    /* renamed from: a */
    private final SQLiteDatabase f27973a;

    public C7787d(SQLiteDatabase sQLiteDatabase) {
        this.f27973a = sQLiteDatabase;
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: a */
    public void mo26465a() {
        this.f27973a.beginTransaction();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: b */
    public void mo26466b(String str) {
        this.f27973a.execSQL(str);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: c */
    public AbstractC7786c mo26467c(String str) {
        return new C7788e(this.f27973a.compileStatement(str));
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: d */
    public Object mo26468d() {
        return this.f27973a;
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: e */
    public void mo26469e() {
        this.f27973a.setTransactionSuccessful();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: f */
    public Cursor mo26470f(String str, String[] strArr) {
        return this.f27973a.rawQuery(str, strArr);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: g */
    public void mo26471g(String str, Object[] objArr) {
        this.f27973a.execSQL(str, objArr);
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: h */
    public boolean mo26472h() {
        return this.f27973a.isDbLockedByCurrentThread();
    }

    @Override // org.greenrobot.greendao.database.AbstractC7784a
    /* renamed from: i */
    public void mo26473i() {
        this.f27973a.endTransaction();
    }
}
