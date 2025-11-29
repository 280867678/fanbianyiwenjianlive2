package com.amap.api.p213a.p214a;

import android.database.sqlite.SQLiteDatabase;
import com.huawei.hms.aaid.HmsInstanceIdEx;

/* renamed from: com.amap.api.a.a.hj */
/* loaded from: classes.dex */
public class LogDBCreator implements DBCreator {
    @Override // com.amap.api.p213a.p214a.DBCreator
    /* renamed from: a */
    public void mo14671a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    @Override // com.amap.api.p213a.p214a.DBCreator
    /* renamed from: b */
    public String mo14670b() {
        return "logdb.db";
    }

    @Override // com.amap.api.p213a.p214a.DBCreator
    /* renamed from: c */
    public int mo14669c() {
        return 1;
    }

    @Override // com.amap.api.p213a.p214a.DBCreator
    /* renamed from: a */
    public void mo14672a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS a (_id integer primary key autoincrement, a1  varchar(20), a2 varchar(10),a3 varchar(50),a4 varchar(100),a5 varchar(20),a6 integer);");
            sQLiteDatabase.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (_id integer primary key autoincrement,b1 varchar(40), b2 integer,b3  integer,a1  varchar(20));", HmsInstanceIdEx.f15351a));
            sQLiteDatabase.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (_id integer primary key autoincrement,b1 varchar(40), b2 integer,b3  integer,a1  varchar(20));", "c"));
            sQLiteDatabase.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s (_id integer primary key autoincrement,b1 varchar(40), b2 integer,b3  integer,a1  varchar(20));", "d"));
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS e (_id integer primary key autoincrement,c1 integer,c2 integer,c3 integer);");
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "DB", "onCreate");
        }
    }
}
