package com.p232b;

import android.database.sqlite.SQLiteDatabase;

/* renamed from: com.b.ce */
/* loaded from: classes.dex */
public class SdCardDbCreator implements AbstractC2673o {
    @Override // com.p232b.AbstractC2673o
    /* renamed from: a */
    public final String mo11615a() {
        return "alsn20170807.db";
    }

    @Override // com.p232b.AbstractC2673o
    /* renamed from: a */
    public final void mo11614a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS c (_id integer primary key autoincrement, a2 varchar(100), a4 varchar(2000), a3 LONG );");
        } catch (Throwable th) {
            C2607cm.m12093a(th, "SdCardDbCreator", "onCreate");
        }
    }
}
