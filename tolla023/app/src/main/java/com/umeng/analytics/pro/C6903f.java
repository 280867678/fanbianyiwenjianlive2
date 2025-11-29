package com.umeng.analytics.pro;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6890e;

/* renamed from: com.umeng.analytics.pro.f */
/* loaded from: classes2.dex */
public class C6903f extends SQLiteOpenHelper {

    /* renamed from: b */
    private static Context f27355b;

    /* renamed from: a */
    private String f27356a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.f$a */
    /* loaded from: classes2.dex */
    public static class C6905a {

        /* renamed from: a */
        private static final C6903f f27357a = new C6903f(C6903f.f27355b, C6909h.m3806b(C6903f.f27355b), C6890e.f27289b, null, 2);

        private C6905a() {
        }
    }

    private C6903f(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, TextUtils.isEmpty(str) ? C6890e.f27289b : str, cursorFactory, i);
        this.f27356a = null;
        m3827a();
    }

    private C6903f(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        this(new C6876c(context, str), str2, cursorFactory, i);
    }

    /* renamed from: a */
    public static C6903f m3826a(Context context) {
        if (f27355b == null) {
            f27355b = context.getApplicationContext();
        }
        return C6905a.f27357a;
    }

    /* renamed from: a */
    private void m3825a(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f27356a = "create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: a */
    private void m3824a(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        } catch (SQLException unused) {
        }
    }

    /* renamed from: b */
    private void m3822b(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f27356a = "create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: c */
    private void m3821c(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f27356a = "create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: d */
    private void m3820d(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f27356a = "create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: e */
    private void m3819e(SQLiteDatabase sQLiteDatabase) {
        if (!C6909h.m3811a(sQLiteDatabase, C6890e.C6900d.f27330a, "__av")) {
            C6909h.m3810a(sQLiteDatabase, C6890e.C6900d.f27330a, "__sp", "TEXT");
            C6909h.m3810a(sQLiteDatabase, C6890e.C6900d.f27330a, "__pp", "TEXT");
            C6909h.m3810a(sQLiteDatabase, C6890e.C6900d.f27330a, "__av", "TEXT");
            C6909h.m3810a(sQLiteDatabase, C6890e.C6900d.f27330a, "__vc", "TEXT");
        }
        if (!C6909h.m3811a(sQLiteDatabase, C6890e.C6894b.f27304a, "__av")) {
            C6909h.m3810a(sQLiteDatabase, C6890e.C6894b.f27304a, "__av", "TEXT");
            C6909h.m3810a(sQLiteDatabase, C6890e.C6894b.f27304a, "__vc", "TEXT");
        }
        if (!C6909h.m3811a(sQLiteDatabase, C6890e.C6891a.f27293a, "__av")) {
            C6909h.m3810a(sQLiteDatabase, C6890e.C6891a.f27293a, "__av", "TEXT");
            C6909h.m3810a(sQLiteDatabase, C6890e.C6891a.f27293a, "__vc", "TEXT");
        }
    }

    /* renamed from: f */
    private void m3818f(SQLiteDatabase sQLiteDatabase) {
        m3824a(sQLiteDatabase, C6890e.C6900d.f27330a);
        m3824a(sQLiteDatabase, C6890e.C6894b.f27304a);
        m3824a(sQLiteDatabase, C6890e.C6891a.f27293a);
        m3827a();
    }

    /* renamed from: a */
    public void m3827a() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!C6909h.m3808a(C6890e.C6900d.f27330a, writableDatabase)) {
                m3821c(writableDatabase);
            }
            if (!C6909h.m3808a(C6890e.C6897c.f27317a, writableDatabase)) {
                m3820d(writableDatabase);
            }
            if (!C6909h.m3808a(C6890e.C6894b.f27304a, writableDatabase)) {
                m3822b(writableDatabase);
            }
            if (C6909h.m3808a(C6890e.C6891a.f27293a, writableDatabase)) {
                return;
            }
            m3825a(writableDatabase);
        } catch (Exception unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                m3821c(sQLiteDatabase);
                m3820d(sQLiteDatabase);
                m3822b(sQLiteDatabase);
                m3825a(sQLiteDatabase);
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Throwable th) {
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        } catch (SQLiteDatabaseCorruptException unused2) {
            C6909h.m3812a(f27355b);
            if (sQLiteDatabase == null) {
                return;
            }
        } catch (Throwable unused3) {
            if (sQLiteDatabase == null) {
                return;
            }
        }
        try {
            sQLiteDatabase.endTransaction();
        } catch (Throwable unused4) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i2 <= i || i != 1) {
            return;
        }
        try {
            try {
                m3819e(sQLiteDatabase);
            } catch (Exception unused) {
                m3818f(sQLiteDatabase);
            }
        } catch (Exception unused2) {
            m3819e(sQLiteDatabase);
        }
    }
}
