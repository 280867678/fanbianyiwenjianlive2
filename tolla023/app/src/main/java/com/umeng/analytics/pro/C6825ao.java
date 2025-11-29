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
/* loaded from: classes2.dex */
public class C6825ao extends SQLiteOpenHelper {

    /* renamed from: b */
    private static final Object f27027b = new Object();

    /* renamed from: c */
    private static C6825ao f27028c = null;

    /* renamed from: d */
    private static final String f27029d = "CREATE TABLE IF NOT EXISTS stf(_id INTEGER PRIMARY KEY AUTOINCREMENT, _tp TEXT, _hd TEXT, _bd TEXT, _ts TEXT, _uuid TEXT, _re1 TEXT, _re2 TEXT)";

    /* renamed from: e */
    private static final String f27030e = "DROP TABLE IF EXISTS stf";

    /* renamed from: f */
    private static final String f27031f = "DELETE FROM stf WHERE _id IN( SELECT _id FROM stf ORDER BY _id LIMIT 1)";

    /* renamed from: a */
    private final Context f27032a;

    private C6825ao(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
        this.f27032a = context;
    }

    /* renamed from: a */
    public static final int m4043a() {
        return 1;
    }

    /* renamed from: a */
    public static C6825ao m4042a(Context context) {
        C6825ao c6825ao;
        synchronized (f27027b) {
            if (f27028c == null) {
                f27028c = new C6825ao(context, C6827aq.f27040b, null, 1);
            }
            c6825ao = f27028c;
        }
        return c6825ao;
    }

    /* renamed from: a */
    private void m4041a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(f27030e);
            sQLiteDatabase.execSQL(f27029d);
        } catch (SQLException unused) {
        }
    }

    /* renamed from: b */
    private void m4034b(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(f27029d);
        } catch (SQLiteDatabaseCorruptException unused) {
            m4041a(sQLiteDatabase);
        } catch (Throwable th) {
            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> [有状态]创建二级缓存数据库失败: " + th.getMessage());
        }
    }

    /* renamed from: d */
    private void m4031d() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            try {
                writableDatabase.execSQL(f27031f);
            } catch (Throwable unused) {
            }
            writableDatabase.close();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public Cursor m4036a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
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
    public C6826ap m4040a(String str) {
        Cursor cursor;
        C6826ap c6826ap = null;
        try {
            cursor = m4036a(str, new String[]{C6827aq.f27047i, C6827aq.f27043e, C6827aq.f27044f, C6827aq.f27045g, C6827aq.f27048j, C6827aq.f27049k}, null, null, null, null, null, SdkVersion.MINI_VERSION);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        C6826ap c6826ap2 = new C6826ap();
                        try {
                            c6826ap2.f27033a = cursor.getString(0);
                            c6826ap2.f27034b = cursor.getString(1);
                            String string = cursor.getString(2);
                            String string2 = cursor.getString(3);
                            c6826ap2.f27035c = C6910i.m3802a(this.f27032a).m3777d(string);
                            c6826ap2.f27036d = C6910i.m3802a(this.f27032a).m3777d(string2);
                            c6826ap2.f27037e = cursor.getString(4);
                            c6826ap2.f27038f = cursor.getString(5);
                            c6826ap = c6826ap2;
                        } catch (Throwable unused) {
                            c6826ap = c6826ap2;
                            try {
                                m4031d();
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
    public void m4039a(String str, ContentValues contentValues) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            try {
                writableDatabase.beginTransaction();
                writableDatabase.insert(str, null, contentValues);
                writableDatabase.setTransactionSuccessful();
                UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> [有状态]插入二级缓存数据记录 成功。");
            } catch (Throwable unused) {
            }
            writableDatabase.endTransaction();
            writableDatabase.close();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m4038a(String str, String str2) {
        m4037a(str, "_uuid=?", new String[]{str2});
    }

    /* renamed from: a */
    public void m4037a(String str, String str2, String[] strArr) {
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
    public void m4035b() {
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
    public boolean m4033b(String str) {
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
    public boolean m4032c() {
        return !m4033b(C6827aq.f27041c);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m4034b(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
