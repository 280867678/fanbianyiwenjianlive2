package com.amap.api.p213a.p214a;

import android.database.sqlite.SQLiteDatabase;

/* renamed from: com.amap.api.a.a.hs */
/* loaded from: classes.dex */
public class DynamicFileDBCreator implements DBCreator {

    /* renamed from: a */
    private static DynamicFileDBCreator f10097a;

    @Override // com.amap.api.p213a.p214a.DBCreator
    /* renamed from: a */
    public void mo14671a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    @Override // com.amap.api.p213a.p214a.DBCreator
    /* renamed from: b */
    public String mo14670b() {
        return "dafile.db";
    }

    @Override // com.amap.api.p213a.p214a.DBCreator
    /* renamed from: c */
    public int mo14669c() {
        return 1;
    }

    /* renamed from: a */
    public static synchronized DynamicFileDBCreator m14673a() {
        DynamicFileDBCreator hsVar;
        synchronized (DynamicFileDBCreator.class) {
            if (f10097a == null) {
                f10097a = new DynamicFileDBCreator();
            }
            hsVar = f10097a;
        }
        return hsVar;
    }

    private DynamicFileDBCreator() {
    }

    @Override // com.amap.api.p213a.p214a.DBCreator
    /* renamed from: a */
    public void mo14672a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS file (_id integer primary key autoincrement, sname  varchar(20), fname varchar(100),md varchar(20),version varchar(20),dversion varchar(20),status varchar(20),reservedfield varchar(20));");
        } catch (Throwable th) {
            C2127hw.m14617a(th, "DynamicFileDBCreator", "onCreate");
        }
    }
}
