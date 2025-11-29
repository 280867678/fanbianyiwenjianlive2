package com.umeng.analytics.pro;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6521e;

/* renamed from: com.umeng.analytics.pro.f */
/* loaded from: classes.dex */
public class C6534f extends SQLiteOpenHelper {

    /* renamed from: b */
    private static Context f24436b;

    /* renamed from: a */
    private String f24437a;

    /* renamed from: com.umeng.analytics.pro.f$a */
    /* loaded from: classes.dex */
    public static class C6536a {

        /* renamed from: a */
        private static final C6534f f24438a = new C6534f(C6534f.f24436b, C6540h.m28579b(C6534f.f24436b), C6521e.f24370b, null, 2);

        private C6536a() {
        }
    }

    private C6534f(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, TextUtils.isEmpty(str) ? C6521e.f24370b : str, cursorFactory, i);
        this.f24437a = null;
        mo23757a();
    }

    private C6534f(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        this(new C6507c(context, str), str2, cursorFactory, i);
    }

    /* renamed from: a */
    public static C6534f m28558a(Context context) {
        if (f24436b == null) {
            f24436b = context.getApplicationContext();
        }
        return C6536a.f24438a;
    }

    /* renamed from: a */
    private void m28559a(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f24437a = "create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: a */
    private void m28560a(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        } catch (SQLException unused) {
        }
    }

    /* renamed from: b */
    private void m28562b(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f24437a = "create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: c */
    private void m28563c(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f24437a = "create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: d */
    private void m28564d(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f24437a = "create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: e */
    private void m28565e(SQLiteDatabase sQLiteDatabase) {
        if (!C6540h.m28577a(sQLiteDatabase, C6521e.C6531d.f24411a, "__av")) {
            C6540h.m28576a(sQLiteDatabase, C6521e.C6531d.f24411a, "__sp", "TEXT");
            C6540h.m28576a(sQLiteDatabase, C6521e.C6531d.f24411a, "__pp", "TEXT");
            C6540h.m28576a(sQLiteDatabase, C6521e.C6531d.f24411a, "__av", "TEXT");
            C6540h.m28576a(sQLiteDatabase, C6521e.C6531d.f24411a, "__vc", "TEXT");
        }
        if (!C6540h.m28577a(sQLiteDatabase, C6521e.C6525b.f24385a, "__av")) {
            C6540h.m28576a(sQLiteDatabase, C6521e.C6525b.f24385a, "__av", "TEXT");
            C6540h.m28576a(sQLiteDatabase, C6521e.C6525b.f24385a, "__vc", "TEXT");
        }
        if (!C6540h.m28577a(sQLiteDatabase, C6521e.C6522a.f24374a, "__av")) {
            C6540h.m28576a(sQLiteDatabase, C6521e.C6522a.f24374a, "__av", "TEXT");
            C6540h.m28576a(sQLiteDatabase, C6521e.C6522a.f24374a, "__vc", "TEXT");
        }
    }

    /* renamed from: f */
    private void m28566f(SQLiteDatabase sQLiteDatabase) {
        m28560a(sQLiteDatabase, C6521e.C6531d.f24411a);
        m28560a(sQLiteDatabase, C6521e.C6525b.f24385a);
        m28560a(sQLiteDatabase, C6521e.C6522a.f24374a);
        mo23757a();
    }

    /* renamed from: a */
    public void mo23757a() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!C6540h.m28578a(C6521e.C6531d.f24411a, writableDatabase)) {
                m28563c(writableDatabase);
            }
            if (!C6540h.m28578a(C6521e.C6528c.f24398a, writableDatabase)) {
                m28564d(writableDatabase);
            }
            if (!C6540h.m28578a(C6521e.C6525b.f24385a, writableDatabase)) {
                m28562b(writableDatabase);
            }
            if (C6540h.m28578a(C6521e.C6522a.f24374a, writableDatabase)) {
                return;
            }
            m28559a(writableDatabase);
        } catch (Exception unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                sQLiteDatabase.beginTransaction();
                m28563c(sQLiteDatabase);
                m28564d(sQLiteDatabase);
                m28562b(sQLiteDatabase);
                m28559a(sQLiteDatabase);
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
            C6540h.m28575a(f24436b);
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
                m28565e(sQLiteDatabase);
            } catch (Exception unused) {
                m28566f(sQLiteDatabase);
            }
        } catch (Exception unused2) {
            m28565e(sQLiteDatabase);
        }
    }
}
