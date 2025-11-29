package org1.greenrobot.greendao.p530h;

import android.database.Cursor;
import android.database.SQLException;
import net.sqlcipher.database.SQLiteDatabase;

/* renamed from: h.a.b.h.d */
/* loaded from: classes2.dex */
public class EncryptedDatabase implements Database {

    /* renamed from: a */
    public final SQLiteDatabase f21020a;

    public EncryptedDatabase(SQLiteDatabase sQLiteDatabase) {
        this.f21020a = sQLiteDatabase;
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: a */
    public Cursor mo227a(String str, String[] strArr) {
        return this.f21020a.rawQuery(str, strArr);
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: b */
    public DatabaseStatement mo225b(String str) {
        return new EncryptedDatabaseStatement(this.f21020a.compileStatement(str));
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: c */
    public void mo224c() {
        this.f21020a.setTransactionSuccessful();
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: d */
    public boolean mo223d() {
        return this.f21020a.isDbLockedByCurrentThread();
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: e */
    public void mo222e() {
        this.f21020a.endTransaction();
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: a */
    public void mo228a(String str) throws SQLException {
        this.f21020a.execSQL(str);
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: b */
    public Object mo226b() {
        return this.f21020a;
    }

    @Override // p522h.p523a.p528b.p530h.Database
    /* renamed from: a */
    public void mo229a() {
        this.f21020a.beginTransaction();
    }
}
