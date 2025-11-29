package com.amap.api.p215b.p216a;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: DynamicFileDBCreator.java */
/* renamed from: com.amap.api.b.a.aw */
/* loaded from: classes.dex */
public class C2253aw implements AbstractC2235ai {

    /* renamed from: a */
    private static C2253aw f11053a;

    @Override // com.amap.api.p215b.p216a.AbstractC2235ai
    /* renamed from: a */
    public String mo13550a() {
        return "dafile.db";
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

    /* renamed from: c */
    public static synchronized C2253aw m13546c() {
        C2253aw awVar;
        synchronized (C2253aw.class) {
            if (f11053a == null) {
                f11053a = new C2253aw();
            }
            awVar = f11053a;
        }
        return awVar;
    }

    private C2253aw() {
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2235ai
    /* renamed from: a */
    public void mo13549a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS file (_id integer primary key autoincrement, sname  varchar(20), fname varchar(100),md varchar(20),version varchar(20),dversion varchar(20),status varchar(20),reservedfield varchar(20));");
        } catch (Throwable th) {
            C2261ba.m13494a(th, "DynamicFileDBCreator", "onCreate");
        }
    }
}
