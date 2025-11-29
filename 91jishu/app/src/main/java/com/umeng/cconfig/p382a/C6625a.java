package com.umeng.cconfig.p382a;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: com.umeng.cconfig.a.a */
/* loaded from: classes.dex */
public final class C6625a extends SQLiteOpenHelper {

    /* renamed from: b */
    private static Context f27576b;

    /* renamed from: a */
    private String f27577a;

    /* renamed from: com.umeng.cconfig.a.a$a */
    /* loaded from: classes.dex */
    static class C6626a {

        /* renamed from: a */
        private static final C6625a f27578a = new C6625a(C6625a.f27576b, (byte) 0);
    }

    private C6625a(Context context) {
        super(context, "cc.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.f27577a = null;
    }

    /* synthetic */ C6625a(Context context, byte b) {
        this(context);
    }

    /* renamed from: a */
    public static C6625a m3436a(Context context) {
        if (f27576b == null) {
            f27576b = context.getApplicationContext();
        }
        return C6626a.f27578a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f27577a = "create table if not exists __cc(id INTEGER primary key autoincrement, __ts TEXT, __c TEXT, __a TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __cc(id INTEGER primary key autoincrement, __ts TEXT, __c TEXT, __a TEXT)");
        } catch (SQLException unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
