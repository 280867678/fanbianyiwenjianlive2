package com.amap.api.p213a.p214a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: com.amap.api.a.a.hh */
/* loaded from: classes.dex */
public class DB extends SQLiteOpenHelper {

    /* renamed from: b */
    private static boolean f10049b = true;

    /* renamed from: c */
    private static boolean f10050c = false;

    /* renamed from: a */
    private DBCreator f10051a;

    public DB(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i, DBCreator hdVar) {
        super(context, str, cursorFactory, i);
        this.f10051a = hdVar;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.f10051a.mo14672a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.f10051a.mo14671a(sQLiteDatabase, i, i2);
    }
}
