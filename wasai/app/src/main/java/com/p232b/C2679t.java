package com.p232b;

import android.database.sqlite.SQLiteDatabase;
import com.huawei.hms.aaid.HmsInstanceIdEx;

/* compiled from: LogDBCreator.java */
/* renamed from: com.b.t */
/* loaded from: classes.dex */
public class C2679t implements AbstractC2673o {
    @Override // com.p232b.AbstractC2673o
    /* renamed from: a */
    public final String mo11615a() {
        return "logdb.db";
    }

    @Override // com.p232b.AbstractC2673o
    /* renamed from: a */
    public final void mo11614a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS a (_id integer primary key autoincrement, a1  varchar(20), a2 varchar(10),a3 varchar(50),a4 varchar(100),a5 varchar(20),a6 integer);");
            sQLiteDatabase.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (_id integer primary key autoincrement,b1 varchar(40), b2 integer,b3  integer,a1  varchar(20));", HmsInstanceIdEx.f15351a));
            sQLiteDatabase.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (_id integer primary key autoincrement,b1 varchar(40), b2 integer,b3  integer,a1  varchar(20));", "c"));
            sQLiteDatabase.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (_id integer primary key autoincrement,b1 varchar(40), b2 integer,b3  integer,a1  varchar(20));", "d"));
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS e (_id integer primary key autoincrement,c1 integer,c2 integer,c3 integer);");
        } catch (Throwable th) {
            C2660h.m11693a(th, "DB", "onCreate");
        }
    }
}
