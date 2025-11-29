package com.amap.api.p215b.p216a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* compiled from: DB.java */
/* renamed from: com.amap.api.b.a.am */
/* loaded from: classes.dex */
public class C2239am extends SQLiteOpenHelper {

    /* renamed from: b */
    private static boolean f11010b = true;

    /* renamed from: c */
    private static boolean f11011c = false;

    /* renamed from: a */
    private AbstractC2235ai f11012a;

    public C2239am(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i, AbstractC2235ai aiVar) {
        super(context, str, cursorFactory, i);
        this.f11012a = aiVar;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.f11012a.mo13549a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.f11012a.mo13548a(sQLiteDatabase, i, i2);
    }
}
