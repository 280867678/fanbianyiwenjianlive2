package com.umeng.cconfig.p387a;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: com.umeng.cconfig.a.a */
/* loaded from: classes2.dex */
public final class C6967a extends SQLiteOpenHelper {

    /* renamed from: b */
    private static Context f28334b;

    /* renamed from: a */
    private String f28335a;

    /* renamed from: com.umeng.cconfig.a.a$a */
    /* loaded from: classes2.dex */
    static class C6968a {

        /* renamed from: a */
        private static final C6967a f28336a = new C6967a(C6967a.f28334b, (byte) 0);
    }

    private C6967a(Context context) {
        super(context, "cc.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.f28335a = null;
    }

    /* synthetic */ C6967a(Context context, byte b) {
        this(context);
    }

    /* renamed from: a */
    public static C6967a m3565a(Context context) {
        if (f28334b == null) {
            f28334b = context.getApplicationContext();
        }
        return C6968a.f28336a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f28335a = "create table if not exists __cc(id INTEGER primary key autoincrement, __ts TEXT, __c TEXT, __a TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __cc(id INTEGER primary key autoincrement, __ts TEXT, __c TEXT, __a TEXT)");
        } catch (SQLException unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
