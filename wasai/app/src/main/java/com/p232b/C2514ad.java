package com.p232b;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: DynamicFileDBCreator.java */
/* renamed from: com.b.ad */
/* loaded from: classes.dex */
public final class C2514ad implements AbstractC2673o {

    /* renamed from: a */
    private static C2514ad f12406a;

    private C2514ad() {
    }

    /* renamed from: b */
    public static synchronized C2514ad m12570b() {
        C2514ad adVar;
        synchronized (C2514ad.class) {
            if (f12406a == null) {
                f12406a = new C2514ad();
            }
            adVar = f12406a;
        }
        return adVar;
    }

    @Override // com.p232b.AbstractC2673o
    /* renamed from: a */
    public final String mo11615a() {
        return "dafile.db";
    }

    @Override // com.p232b.AbstractC2673o
    /* renamed from: a */
    public final void mo11614a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS file (_id integer primary key autoincrement, sname  varchar(20), fname varchar(100),md varchar(20),version varchar(20),dversion varchar(20),status varchar(20),reservedfield varchar(20));");
        } catch (Throwable th) {
            C2660h.m11693a(th, "DynamicFileDBCreator", "onCreate");
        }
    }
}
