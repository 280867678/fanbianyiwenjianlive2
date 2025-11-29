package com.umeng.analytics.pro;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.umeng.analytics.pro.UMDBConfig;

/* compiled from: UMDBCreater.java */
/* renamed from: com.umeng.analytics.pro.d */
/* loaded from: classes.dex */
public class C0625d extends SQLiteOpenHelper {

    /* renamed from: b */
    private static Context f3618b;

    /* renamed from: a */
    private String f3619a;

    /* compiled from: UMDBCreater.java */
    /* renamed from: com.umeng.analytics.pro.d$a */
    /* loaded from: classes.dex */
    public static class C0627a {

        /* renamed from: a */
        private static final C0625d f3620a = new C0625d(C0625d.f3618b, UMDBUtils.m11224b(C0625d.f3618b), UMDBConfig.f3552b, null, 2);

        private C0627a() {
        }
    }

    /* renamed from: a */
    public static C0625d m11244a(Context context) {
        if (f3618b == null) {
            f3618b = context.getApplicationContext();
        }
        return C0627a.f3620a;
    }

    /* renamed from: c */
    private void m11239c(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f3619a = "create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: d */
    private void m11238d(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f3619a = "create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: e */
    private void m11237e(SQLiteDatabase sQLiteDatabase) {
        if (!UMDBUtils.m11229a(sQLiteDatabase, UMDBConfig.C0622d.f3593a, "__av")) {
            UMDBUtils.m11228a(sQLiteDatabase, UMDBConfig.C0622d.f3593a, "__sp", "TEXT");
            UMDBUtils.m11228a(sQLiteDatabase, UMDBConfig.C0622d.f3593a, "__pp", "TEXT");
            UMDBUtils.m11228a(sQLiteDatabase, UMDBConfig.C0622d.f3593a, "__av", "TEXT");
            UMDBUtils.m11228a(sQLiteDatabase, UMDBConfig.C0622d.f3593a, "__vc", "TEXT");
        }
        if (!UMDBUtils.m11229a(sQLiteDatabase, UMDBConfig.C0616b.f3567a, "__av")) {
            UMDBUtils.m11228a(sQLiteDatabase, UMDBConfig.C0616b.f3567a, "__av", "TEXT");
            UMDBUtils.m11228a(sQLiteDatabase, UMDBConfig.C0616b.f3567a, "__vc", "TEXT");
        }
        if (!UMDBUtils.m11229a(sQLiteDatabase, UMDBConfig.C0613a.f3556a, "__av")) {
            UMDBUtils.m11228a(sQLiteDatabase, UMDBConfig.C0613a.f3556a, "__av", "TEXT");
            UMDBUtils.m11228a(sQLiteDatabase, UMDBConfig.C0613a.f3556a, "__vc", "TEXT");
        }
    }

    /* renamed from: f */
    private void m11236f(SQLiteDatabase sQLiteDatabase) {
        m11242a(sQLiteDatabase, UMDBConfig.C0622d.f3593a);
        m11242a(sQLiteDatabase, UMDBConfig.C0616b.f3567a);
        m11242a(sQLiteDatabase, UMDBConfig.C0613a.f3556a);
        m11245a();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                m11239c(sQLiteDatabase);
                m11238d(sQLiteDatabase);
                m11240b(sQLiteDatabase);
                m11243a(sQLiteDatabase);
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
            UMDBUtils.m11230a(f3618b);
            if (sQLiteDatabase == null) {
            }
        } catch (Throwable unused3) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i2 > i && i == 1) {
            try {
                try {
                    m11237e(sQLiteDatabase);
                } catch (Exception unused) {
                    m11236f(sQLiteDatabase);
                }
            } catch (Exception unused2) {
                m11237e(sQLiteDatabase);
            }
        }
    }

    private C0625d(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        this(new UMDBCreater(context, str), str2, cursorFactory, i);
    }

    /* renamed from: b */
    private void m11240b(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f3619a = "create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    private C0625d(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, TextUtils.isEmpty(str) ? UMDBConfig.f3552b : str, cursorFactory, i);
        this.f3619a = null;
        m11245a();
    }

    /* renamed from: a */
    public void m11245a() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!UMDBUtils.m11226a(UMDBConfig.C0622d.f3593a, writableDatabase)) {
                m11239c(writableDatabase);
            }
            if (!UMDBUtils.m11226a(UMDBConfig.C0619c.f3580a, writableDatabase)) {
                m11238d(writableDatabase);
            }
            if (!UMDBUtils.m11226a(UMDBConfig.C0616b.f3567a, writableDatabase)) {
                m11240b(writableDatabase);
            }
            if (!UMDBUtils.m11226a(UMDBConfig.C0613a.f3556a, writableDatabase)) {
                m11243a(writableDatabase);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m11243a(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f3619a = "create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: a */
    private void m11242a(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        } catch (SQLException unused) {
        }
    }
}
