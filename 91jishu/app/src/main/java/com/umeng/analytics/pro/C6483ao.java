package com.umeng.analytics.pro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.SdkVersion;

/* renamed from: com.umeng.analytics.pro.ao */
/* loaded from: classes.dex */
public class C6483ao extends SQLiteOpenHelper {

    /* renamed from: b */
    private static final Object f26269b = new Object();

    /* renamed from: c */
    private static C6483ao f26270c = null;

    /* renamed from: d */
    private static final String f26271d = "CREATE TABLE IF NOT EXISTS stf(_id INTEGER PRIMARY KEY AUTOINCREMENT, _tp TEXT, _hd TEXT, _bd TEXT, _ts TEXT, _uuid TEXT, _re1 TEXT, _re2 TEXT)";

    /* renamed from: e */
    private static final String f26272e = "DROP TABLE IF EXISTS stf";

    /* renamed from: f */
    private static final String f26273f = "DELETE FROM stf WHERE _id IN( SELECT _id FROM stf ORDER BY _id LIMIT 1)";

    /* renamed from: a */
    private final Context f26274a;

    private C6483ao(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
        this.f26274a = context;
    }

    /* renamed from: a */
    public static final int m3914a() {
        return 1;
    }

    /* renamed from: a */
    public static C6483ao m3913a(Context context) {
        C6483ao c6483ao;
        synchronized (f26269b) {
            if (f26270c == null) {
                f26270c = new C6483ao(context, C6485aq.f26282b, null, 1);
            }
            c6483ao = f26270c;
        }
        return c6483ao;
    }

    /* renamed from: a */
    private void m3912a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(f26272e);
            sQLiteDatabase.execSQL(f26271d);
        } catch (SQLException unused) {
        }
    }

    /* renamed from: b */
    private void m3905b(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(f26271d);
        } catch (SQLiteDatabaseCorruptException unused) {
            m3912a(sQLiteDatabase);
        } catch (Throwable th) {
            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> [有状态]创建二级缓存数据库失败: " + th.getMessage());
        }
    }

    /* renamed from: d */
    private void m3902d() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            try {
                writableDatabase.execSQL(f26273f);
            } catch (Throwable unused) {
            }
            writableDatabase.close();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public Cursor m3907a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase != null && writableDatabase.isOpen()) {
                return writableDatabase.query(str, strArr, str2, strArr2, str3, str4, str5, str6);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
        if (r1 == null) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x007a, code lost:
        return r0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6484ap m3911a(String str) {
        Cursor cursor;
        C6484ap c6484ap = null;
        try {
            cursor = m3907a(str, new String[]{C6485aq.f26289i, C6485aq.f26285e, C6485aq.f26286f, C6485aq.f26287g, C6485aq.f26290j, C6485aq.f26291k}, null, null, null, null, null, SdkVersion.MINI_VERSION);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        C6484ap c6484ap2 = new C6484ap();
                        try {
                            c6484ap2.f26275a = cursor.getString(0);
                            c6484ap2.f26276b = cursor.getString(1);
                            String string = cursor.getString(2);
                            String string2 = cursor.getString(3);
                            c6484ap2.f26277c = C6568i.m3673a(this.f26274a).m3648d(string);
                            c6484ap2.f26278d = C6568i.m3673a(this.f26274a).m3648d(string2);
                            c6484ap2.f26279e = cursor.getString(4);
                            c6484ap2.f26280f = cursor.getString(5);
                            c6484ap = c6484ap2;
                        } catch (Throwable unused) {
                            c6484ap = c6484ap2;
                            try {
                                m3902d();
                            } finally {
                                if (cursor != null) {
                                    cursor.close();
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
            cursor = null;
        }
    }

    /* renamed from: a */
    public void m3910a(String str, ContentValues contentValues) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            try {
                writableDatabase.beginTransaction();
                writableDatabase.insert(str, null, contentValues);
                writableDatabase.setTransactionSuccessful();
                UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> [有状态]插入二级缓存数据记录 成功。");
            } catch (Throwable unused) {
            }
            writableDatabase.endTransaction();
            writableDatabase.close();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m3909a(String str, String str2) {
        m3908a(str, "_uuid=?", new String[]{str2});
    }

    /* renamed from: a */
    public void m3908a(String str, String str2, String[] strArr) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            try {
                writableDatabase.beginTransaction();
                writableDatabase.delete(str, str2, strArr);
                writableDatabase.setTransactionSuccessful();
            } catch (Throwable unused) {
            }
            writableDatabase.endTransaction();
            writableDatabase.close();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: b */
    public void m3906b() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            writableDatabase.close();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public boolean m3904b(String str) {
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor = null;
        try {
            sQLiteDatabase = getWritableDatabase();
            if (sQLiteDatabase != null) {
                try {
                    if (sQLiteDatabase.isOpen()) {
                        cursor = sQLiteDatabase.query(str, null, null, null, null, null, null, null);
                    }
                } catch (Throwable unused) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (sQLiteDatabase == null) {
                        return false;
                    }
                    sQLiteDatabase.close();
                    return false;
                }
            }
            if (cursor != null) {
                if (cursor.getCount() > 0) {
                    cursor.close();
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.close();
                    }
                    return true;
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            if (sQLiteDatabase == null) {
                return false;
            }
        } catch (Throwable unused2) {
            sQLiteDatabase = null;
        }
        sQLiteDatabase.close();
        return false;
    }

    /* renamed from: c */
    public boolean m3903c() {
        return !m3904b(C6485aq.f26283c);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m3905b(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
