package com.umeng.analytics.pro;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;

/* compiled from: UMDBCreater.java */
/* renamed from: com.umeng.analytics.pro.d */
/* loaded from: classes2.dex */
public class C4960d extends SQLiteOpenHelper {

    /* renamed from: a */
    public static Context f34080a;

    /* renamed from: b */
    public String f34081b;

    /* compiled from: UMDBCreater.java */
    /* renamed from: com.umeng.analytics.pro.d$a */
    /* loaded from: classes2.dex */
    private static class C4962a {

        /* renamed from: a */
        public static final C4960d f34082a = new C4960d(C4960d.f34080a, UMDBUtils.m7339b(C4960d.f34080a), "ua.db", null, 2);
    }

    /* renamed from: a */
    public static C4960d m7357a(Context context) {
        if (f34080a == null) {
            f34080a = context.getApplicationContext();
        }
        return C4962a.f34082a;
    }

    /* renamed from: c */
    public final void m7352c(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f34081b = "create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL(this.f34081b);
        } catch (SQLException unused) {
        }
    }

    /* renamed from: d */
    public final void m7351d(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f34081b = "create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL(this.f34081b);
        } catch (SQLException unused) {
        }
    }

    /* renamed from: e */
    public final void m7350e(SQLiteDatabase sQLiteDatabase) {
        if (!UMDBUtils.m7342a(sQLiteDatabase, "__sd", "__av")) {
            UMDBUtils.m7341a(sQLiteDatabase, "__sd", "__sp", "TEXT");
            UMDBUtils.m7341a(sQLiteDatabase, "__sd", "__pp", "TEXT");
            UMDBUtils.m7341a(sQLiteDatabase, "__sd", "__av", "TEXT");
            UMDBUtils.m7341a(sQLiteDatabase, "__sd", "__vc", "TEXT");
        }
        if (!UMDBUtils.m7342a(sQLiteDatabase, "__et", "__av")) {
            UMDBUtils.m7341a(sQLiteDatabase, "__et", "__av", "TEXT");
            UMDBUtils.m7341a(sQLiteDatabase, "__et", "__vc", "TEXT");
        }
        if (!UMDBUtils.m7342a(sQLiteDatabase, "__er", "__av")) {
            UMDBUtils.m7341a(sQLiteDatabase, "__er", "__av", "TEXT");
            UMDBUtils.m7341a(sQLiteDatabase, "__er", "__vc", "TEXT");
        }
    }

    /* renamed from: f */
    public final void m7349f(SQLiteDatabase sQLiteDatabase) {
        m7355a(sQLiteDatabase, "__sd");
        m7355a(sQLiteDatabase, "__et");
        m7355a(sQLiteDatabase, "__er");
        m7358a();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                m7352c(sQLiteDatabase);
                m7351d(sQLiteDatabase);
                m7353b(sQLiteDatabase);
                m7356a(sQLiteDatabase);
                sQLiteDatabase.setTransactionSuccessful();
            } finally {
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (SQLiteDatabaseCorruptException unused2) {
            UMDBUtils.m7343a(f34080a);
            if (sQLiteDatabase == null) {
            }
        } catch (Throwable unused3) {
            if (sQLiteDatabase == null) {
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i2 > i && i == 1) {
            try {
                try {
                    m7350e(sQLiteDatabase);
                } catch (Exception unused) {
                    m7349f(sQLiteDatabase);
                }
            } catch (Exception unused2) {
                m7350e(sQLiteDatabase);
            }
        }
    }

    public C4960d(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        this(new UMDBCreater(context, str), str2, cursorFactory, i);
    }

    /* renamed from: b */
    public final void m7353b(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f34081b = "create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL(this.f34081b);
        } catch (SQLException unused) {
        }
    }

    public C4960d(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, TextUtils.isEmpty(str) ? "ua.db" : str, cursorFactory, i);
        this.f34081b = null;
        m7358a();
    }

    /* renamed from: a */
    public void m7358a() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!UMDBUtils.m7340a("__sd", writableDatabase)) {
                m7352c(writableDatabase);
            }
            if (!UMDBUtils.m7340a("__is", writableDatabase)) {
                m7351d(writableDatabase);
            }
            if (!UMDBUtils.m7340a("__et", writableDatabase)) {
                m7353b(writableDatabase);
            }
            if (!UMDBUtils.m7340a("__er", writableDatabase)) {
                m7356a(writableDatabase);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final void m7356a(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f34081b = "create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL(this.f34081b);
        } catch (SQLException unused) {
        }
    }

    /* renamed from: a */
    public final void m7355a(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        } catch (SQLException unused) {
        }
    }
}
