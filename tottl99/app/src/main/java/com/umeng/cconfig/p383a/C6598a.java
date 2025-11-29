package com.umeng.cconfig.p383a;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: com.umeng.cconfig.a.a */
/* loaded from: classes.dex */
public final class C6598a extends SQLiteOpenHelper {

    /* renamed from: b */
    private static Context f24730b;

    /* renamed from: a */
    private String f24731a;

    /* renamed from: com.umeng.cconfig.a.a$a */
    /* loaded from: classes.dex */
    static class C6599a {

        /* renamed from: a */
        private static final C6598a f24732a = new C6598a(C6598a.f24730b, (byte) 0);
    }

    private C6598a(Context context) {
        super(context, "cc.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.f24731a = null;
    }

    /* synthetic */ C6598a(Context context, byte b) {
        this(context);
    }

    /* renamed from: a */
    public static C6598a m28828a(Context context) {
        if (f24730b == null) {
            f24730b = context.getApplicationContext();
        }
        return C6599a.f24732a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f24731a = "create table if not exists __cc(id INTEGER primary key autoincrement, __ts TEXT, __c TEXT, __a TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __cc(id INTEGER primary key autoincrement, __ts TEXT, __c TEXT, __a TEXT)");
        } catch (SQLException unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
