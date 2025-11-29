package org1.greenrobot.greendao.p530h;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* renamed from: h.a.b.h.f */
/* loaded from: classes2.dex */
public class StandardDatabase implements Database {

    /* renamed from: a */
    public final SQLiteDatabase f21022a;

    public StandardDatabase(SQLiteDatabase sQLiteDatabase) {
        this.f21022a = sQLiteDatabase;
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: a */
    public Cursor mo227a(String str, String[] strArr) {
        return this.f21022a.rawQuery(str, strArr);
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: b */
    public DatabaseStatement mo225b(String str) {
        return new StandardDatabaseStatement(this.f21022a.compileStatement(str));
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: c */
    public void mo224c() {
        this.f21022a.setTransactionSuccessful();
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: d */
    public boolean mo223d() {
        return this.f21022a.isDbLockedByCurrentThread();
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: e */
    public void mo222e() {
        this.f21022a.endTransaction();
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: a */
    public void mo228a(String str) throws SQLException {
        this.f21022a.execSQL(str);
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: b */
    public Object mo226b() {
        return this.f21022a;
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: a */
    public void mo229a() {
        this.f21022a.beginTransaction();
    }
}
