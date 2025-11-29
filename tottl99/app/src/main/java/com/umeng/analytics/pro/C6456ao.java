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
public class C6456ao extends SQLiteOpenHelper {

    /* renamed from: b */
    private static final Object f24108b = new Object();

    /* renamed from: c */
    private static C6456ao f24109c = null;

    /* renamed from: d */
    private static final String f24110d = "CREATE TABLE IF NOT EXISTS stf(_id INTEGER PRIMARY KEY AUTOINCREMENT, _tp TEXT, _hd TEXT, _bd TEXT, _ts TEXT, _uuid TEXT, _re1 TEXT, _re2 TEXT)";

    /* renamed from: e */
    private static final String f24111e = "DROP TABLE IF EXISTS stf";

    /* renamed from: f */
    private static final String f24112f = "DELETE FROM stf WHERE _id IN( SELECT _id FROM stf ORDER BY _id LIMIT 1)";

    /* renamed from: a */
    private final Context f24113a;

    private C6456ao(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
        this.f24113a = context;
    }

    /* renamed from: a */
    public static final int m28216a() {
        return 1;
    }

    /* renamed from: a */
    public static C6456ao m28217a(Context context) {
        C6456ao c6456ao;
        synchronized (f24108b) {
            if (f24109c == null) {
                f24109c = new C6456ao(context, C6458aq.f24121b, null, 1);
            }
            c6456ao = f24109c;
        }
        return c6456ao;
    }

    /* renamed from: a */
    private void m28218a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(f24111e);
            sQLiteDatabase.execSQL(f24110d);
        } catch (SQLException unused) {
        }
    }

    /* renamed from: b */
    private void m28219b(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(f24110d);
        } catch (SQLiteDatabaseCorruptException unused) {
            m28218a(sQLiteDatabase);
        } catch (Throwable th) {
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> [有状态]创建二级缓存数据库失败: " + th.getMessage());
        }
    }

    /* renamed from: d */
    private void m28220d() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            try {
                writableDatabase.execSQL(f24112f);
            } catch (Throwable unused) {
            }
            writableDatabase.close();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public Cursor mo23596a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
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
    public C6457ap mo23597a(String str) {
        Cursor cursor;
        C6457ap c6457ap = null;
        try {
            cursor = mo23596a(str, new String[]{C6458aq.f24128i, C6458aq.f24124e, C6458aq.f24125f, C6458aq.f24126g, C6458aq.f24129j, C6458aq.f24130k}, null, null, null, null, null, SdkVersion.MINI_VERSION);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        C6457ap c6457ap2 = new C6457ap();
                        try {
                            c6457ap2.f24114a = cursor.getString(0);
                            c6457ap2.f24115b = cursor.getString(1);
                            String string = cursor.getString(2);
                            String string2 = cursor.getString(3);
                            c6457ap2.f24116c = C6541i.m28583a(this.f24113a).mo23776d(string);
                            c6457ap2.f24117d = C6541i.m28583a(this.f24113a).mo23776d(string2);
                            c6457ap2.f24118e = cursor.getString(4);
                            c6457ap2.f24119f = cursor.getString(5);
                            c6457ap = c6457ap2;
                        } catch (Throwable unused) {
                            c6457ap = c6457ap2;
                            try {
                                m28220d();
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
    public void mo23598a(String str, ContentValues contentValues) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            try {
                writableDatabase.beginTransaction();
                writableDatabase.insert(str, null, contentValues);
                writableDatabase.setTransactionSuccessful();
                UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> [有状态]插入二级缓存数据记录 成功。");
            } catch (Throwable unused) {
            }
            writableDatabase.endTransaction();
            writableDatabase.close();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void mo23599a(String str, String str2) {
        mo23600a(str, "_uuid=?", new String[]{str2});
    }

    /* renamed from: a */
    public void mo23600a(String str, String str2, String[] strArr) {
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
    public void mo23601b() {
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
    public boolean mo23602b(String str) {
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
    public boolean mo23603c() {
        return !mo23602b(C6458aq.f24122c);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m28219b(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
