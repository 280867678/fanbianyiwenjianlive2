package com.umeng.analytics.pro;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6548e;

/* renamed from: com.umeng.analytics.pro.f */
/* loaded from: classes.dex */
public class C6561f extends SQLiteOpenHelper {

    /* renamed from: b */
    private static Context f26597b;

    /* renamed from: a */
    private String f26598a;

    /* renamed from: com.umeng.analytics.pro.f$a */
    /* loaded from: classes.dex */
    public static class C6563a {

        /* renamed from: a */
        private static final C6561f f26599a = new C6561f(C6561f.f26597b, C6567h.m3677b(C6561f.f26597b), C6548e.f26531b, null, 2);

        private C6563a() {
        }
    }

    private C6561f(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, TextUtils.isEmpty(str) ? C6548e.f26531b : str, cursorFactory, i);
        this.f26598a = null;
        m3698a();
    }

    private C6561f(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        this(new C6534c(context, str), str2, cursorFactory, i);
    }

    /* renamed from: a */
    public static C6561f m3697a(Context context) {
        if (f26597b == null) {
            f26597b = context.getApplicationContext();
        }
        return C6563a.f26599a;
    }

    /* renamed from: a */
    private void m3696a(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f26598a = "create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: a */
    private void m3695a(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        } catch (SQLException unused) {
        }
    }

    /* renamed from: b */
    private void m3693b(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f26598a = "create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: c */
    private void m3692c(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f26598a = "create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: d */
    private void m3691d(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f26598a = "create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: e */
    private void m3690e(SQLiteDatabase sQLiteDatabase) {
        if (!C6567h.m3682a(sQLiteDatabase, C6548e.C6558d.f26572a, "__av")) {
            C6567h.m3681a(sQLiteDatabase, C6548e.C6558d.f26572a, "__sp", "TEXT");
            C6567h.m3681a(sQLiteDatabase, C6548e.C6558d.f26572a, "__pp", "TEXT");
            C6567h.m3681a(sQLiteDatabase, C6548e.C6558d.f26572a, "__av", "TEXT");
            C6567h.m3681a(sQLiteDatabase, C6548e.C6558d.f26572a, "__vc", "TEXT");
        }
        if (!C6567h.m3682a(sQLiteDatabase, C6548e.C6552b.f26546a, "__av")) {
            C6567h.m3681a(sQLiteDatabase, C6548e.C6552b.f26546a, "__av", "TEXT");
            C6567h.m3681a(sQLiteDatabase, C6548e.C6552b.f26546a, "__vc", "TEXT");
        }
        if (!C6567h.m3682a(sQLiteDatabase, C6548e.C6549a.f26535a, "__av")) {
            C6567h.m3681a(sQLiteDatabase, C6548e.C6549a.f26535a, "__av", "TEXT");
            C6567h.m3681a(sQLiteDatabase, C6548e.C6549a.f26535a, "__vc", "TEXT");
        }
    }

    /* renamed from: f */
    private void m3689f(SQLiteDatabase sQLiteDatabase) {
        m3695a(sQLiteDatabase, C6548e.C6558d.f26572a);
        m3695a(sQLiteDatabase, C6548e.C6552b.f26546a);
        m3695a(sQLiteDatabase, C6548e.C6549a.f26535a);
        m3698a();
    }

    /* renamed from: a */
    public void m3698a() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!C6567h.m3679a(C6548e.C6558d.f26572a, writableDatabase)) {
                m3692c(writableDatabase);
            }
            if (!C6567h.m3679a(C6548e.C6555c.f26559a, writableDatabase)) {
                m3691d(writableDatabase);
            }
            if (!C6567h.m3679a(C6548e.C6552b.f26546a, writableDatabase)) {
                m3693b(writableDatabase);
            }
            if (C6567h.m3679a(C6548e.C6549a.f26535a, writableDatabase)) {
                return;
            }
            m3696a(writableDatabase);
        } catch (Exception unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                m3692c(sQLiteDatabase);
                m3691d(sQLiteDatabase);
                m3693b(sQLiteDatabase);
                m3696a(sQLiteDatabase);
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
            C6567h.m3683a(f26597b);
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
                m3690e(sQLiteDatabase);
            } catch (Exception unused) {
                m3689f(sQLiteDatabase);
            }
        } catch (Exception unused2) {
            m3690e(sQLiteDatabase);
        }
    }
}
