package com.amap.api.p215b.p216a;

import android.database.sqlite.SQLiteDatabase;
import com.huawei.hms.aaid.HmsInstanceIdEx;

/* compiled from: LogDBCreator.java */
/* renamed from: com.amap.api.b.a.an */
/* loaded from: classes.dex */
public class C2240an implements AbstractC2235ai {
    @Override // com.amap.api.p215b.p216a.AbstractC2235ai
    /* renamed from: a */
    public String mo13550a() {
        return "logdb.db";
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2235ai
    /* renamed from: a */
    public void mo13548a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2235ai
    /* renamed from: b */
    public int mo13547b() {
        return 1;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2235ai
    /* renamed from: a */
    public void mo13549a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS a (_id integer primary key autoincrement, a1  varchar(20), a2 varchar(10),a3 varchar(50),a4 varchar(100),a5 varchar(20),a6 integer);");
            sQLiteDatabase.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (_id integer primary key autoincrement,b1 varchar(40), b2 integer,b3  integer,a1  varchar(20));", HmsInstanceIdEx.f15351a));
            sQLiteDatabase.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (_id integer primary key autoincrement,b1 varchar(40), b2 integer,b3  integer,a1  varchar(20));", "c"));
            sQLiteDatabase.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (_id integer primary key autoincrement,b1 varchar(40), b2 integer,b3  integer,a1  varchar(20));", "d"));
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS e (_id integer primary key autoincrement,c1 integer,c2 integer,c3 integer);");
        } catch (Throwable th) {
            C2222ab.m13687a(th, "DB", "onCreate");
        }
    }
}
