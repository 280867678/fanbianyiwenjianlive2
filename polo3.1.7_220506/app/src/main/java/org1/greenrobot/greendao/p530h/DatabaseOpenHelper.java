package org1.greenrobot.greendao.p530h;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: h.a.b.h.b */
/* loaded from: classes.dex */
public abstract class DatabaseOpenHelper extends SQLiteOpenHelper {

    /* compiled from: DatabaseOpenHelper.java */
    /* renamed from: h.a.b.h.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6267a {
    }

    public DatabaseOpenHelper(Context context, String str, int i) {
        this(context, str, null, i);
    }

    /* renamed from: a */
    public Database m233a(SQLiteDatabase sQLiteDatabase) {
        return new StandardDatabase(sQLiteDatabase);
    }

    /* renamed from: a */
    public abstract void mo232a(Database aVar);

    /* renamed from: a */
    public abstract void mo231a(Database aVar, int i, int i2);

    /* renamed from: b */
    public void m230b(Database aVar) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        mo232a(m233a(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        m230b(m233a(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        mo231a(m233a(sQLiteDatabase), i, i2);
    }

    public DatabaseOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
    }
}
