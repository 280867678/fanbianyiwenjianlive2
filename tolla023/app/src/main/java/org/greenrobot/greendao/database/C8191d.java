package org.greenrobot.greendao.database;

import android.database.Cursor;
import net.sqlcipher.database.SQLiteDatabase;

/* renamed from: org.greenrobot.greendao.database.d */
/* loaded from: classes2.dex */
public class C8191d implements AbstractC8188a {

    /* renamed from: a */
    private final SQLiteDatabase f31720a;

    public C8191d(SQLiteDatabase sQLiteDatabase) {
        this.f31720a = sQLiteDatabase;
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: a */
    public void mo119a() {
        this.f31720a.beginTransaction();
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: b */
    public void mo118b(String str) {
        this.f31720a.execSQL(str);
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: c */
    public AbstractC8190c mo117c(String str) {
        return new C8192e(this.f31720a.compileStatement(str));
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: d */
    public Object mo116d() {
        return this.f31720a;
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: e */
    public void mo115e() {
        this.f31720a.setTransactionSuccessful();
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: f */
    public Cursor mo114f(String str, String[] strArr) {
        return this.f31720a.rawQuery(str, strArr);
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: g */
    public void mo113g(String str, Object[] objArr) {
        this.f31720a.execSQL(str, objArr);
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: h */
    public boolean mo112h() {
        return this.f31720a.isDbLockedByCurrentThread();
    }

    @Override // org.greenrobot.greendao.database.AbstractC8188a
    /* renamed from: i */
    public void mo111i() {
        this.f31720a.endTransaction();
    }
}
