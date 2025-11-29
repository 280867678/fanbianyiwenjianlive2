package org.greenrobot.greendao.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* renamed from: org.greenrobot.greendao.database.f */
/* loaded from: classes2.dex */
public class C8193f implements AbstractC8188a {

    /* renamed from: a */
    private final SQLiteDatabase f31722a;

    public C8193f(SQLiteDatabase sQLiteDatabase) {
        this.f31722a = sQLiteDatabase;
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: a */
    public void mo119a() {
        this.f31722a.beginTransaction();
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: b */
    public void mo118b(String str) {
        this.f31722a.execSQL(str);
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: c */
    public AbstractC8190c mo117c(String str) {
        return new C8194g(this.f31722a.compileStatement(str));
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: d */
    public Object mo116d() {
        return this.f31722a;
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: e */
    public void mo115e() {
        this.f31722a.setTransactionSuccessful();
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: f */
    public Cursor mo114f(String str, String[] strArr) {
        return this.f31722a.rawQuery(str, strArr);
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: g */
    public void mo113g(String str, Object[] objArr) {
        this.f31722a.execSQL(str, objArr);
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: h */
    public boolean mo112h() {
        return this.f31722a.isDbLockedByCurrentThread();
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: i */
    public void mo111i() {
        this.f31722a.endTransaction();
    }
}
