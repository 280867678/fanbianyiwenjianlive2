package cn.jpush.android.p164w;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import cn.jpush.android.helper.Logger;
import com.huawei.hms.framework.common.ContainerUtils;

/* renamed from: cn.jpush.android.w.b */
/* loaded from: classes.dex */
public class C1514b extends AbstractC1517e {

    /* renamed from: b */
    private static volatile C1514b f7277b;

    /* renamed from: a */
    private static final String[] f7276a = {"_id", "ln_id", "ln_count", "ln_remove", "ln_type", "ln_extra", "ln_trigger_time", "ln_add_time"};

    /* renamed from: c */
    private static final Object f7278c = new Object();

    private C1514b(Context context) {
        super(context, "jpush_local_notification.db", null, 1);
    }

    /* renamed from: a */
    public static C1514b m17660a(Context context) {
        if (f7277b == null) {
            synchronized (f7278c) {
                if (f7277b == null) {
                    f7277b = new C1514b(context.getApplicationContext());
                }
            }
        }
        return f7277b;
    }

    /* renamed from: a */
    public static C1515c m17659a(Cursor cursor) {
        if (cursor == null || cursor.getCount() == 0) {
            Logger.m18398d("LocalNotificationDb", "cursor is null");
            return null;
        }
        try {
            C1515c cVar = new C1515c();
            cVar.m17655a(cursor.getLong(1));
            cVar.m17656a(cursor.getInt(2));
            cVar.m17652b(cursor.getInt(3));
            cVar.m17649c(cursor.getInt(4));
            cVar.m17654a(cursor.getString(5));
            cVar.m17648c(cursor.getLong(6));
            cVar.m17651b(cursor.getLong(7));
            Logger.m18392i("LocalNotificationDb", cVar.toString());
            return cVar;
        } catch (Exception e) {
            e.getStackTrace();
            Logger.m18388w("LocalNotificationDb", "initLocalNotificationDBData exception:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public int m17664a(long j) {
        if (!m17641a(true)) {
            return 0;
        }
        try {
            return getWritableDatabase().delete("t_localnotification", "ln_id=" + j, null);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            m17640b(true);
        }
    }

    /* renamed from: a */
    public long m17662a(long j, int i, int i2, int i3, String str, long j2, long j3) {
        try {
            if (m17641a(true)) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("ln_id", Long.valueOf(j));
                contentValues.put("ln_count", Integer.valueOf(i));
                contentValues.put("ln_remove", Integer.valueOf(i2));
                contentValues.put("ln_type", Integer.valueOf(i3));
                contentValues.put("ln_extra", str);
                contentValues.put("ln_trigger_time", Long.valueOf(j2));
                contentValues.put("ln_add_time", Long.valueOf(j3));
                return getWritableDatabase().insert("t_localnotification", null, contentValues);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            m17640b(true);
        }
        return 0L;
    }

    /* renamed from: a */
    public Cursor m17665a(int i, long j) {
        try {
            return getReadableDatabase().query(true, "t_localnotification", f7276a, "ln_count=" + i + " and ln_trigger_time<" + j, null, null, null, null, null);
        } catch (Exception e) {
            Logger.m18388w("LocalNotificationDb", "getOutDatas exception:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public Cursor m17661a(long j, long j2) {
        try {
            return getReadableDatabase().query(true, "t_localnotification", f7276a, "ln_count>0 and ln_trigger_time<" + (j2 + j) + " and ln_trigger_time>" + j, null, null, null, null, null);
        } catch (Exception e) {
            Logger.m18388w("LocalNotificationDb", "getRtcDatas exception:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public C1515c m17663a(long j, int i) {
        if (m17641a(false)) {
            Cursor cursor = null;
            try {
                cursor = getReadableDatabase().query(true, "t_localnotification", f7276a, "ln_id=" + j + " and ln_type" + ContainerUtils.KEY_VALUE_DELIMITER + i, null, null, null, null, null);
                if (cursor != null) {
                    cursor.moveToFirst();
                }
                return m17659a(cursor);
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
                m17640b(false);
            }
        } else {
            throw new Exception("open database failed");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int[] m17666a() {
        /*
            r13 = this;
            java.lang.String r4 = "1"
            r10 = 0
            boolean r0 = r13.m17641a(r10)
            r11 = 0
            if (r0 == 0) goto L_0x009d
            r12 = 1
            java.lang.String r0 = "ln_id"
            java.lang.String[] r3 = new java.lang.String[]{r0}     // Catch: all -> 0x0073, Exception -> 0x0077
            android.database.sqlite.SQLiteDatabase r0 = r13.getReadableDatabase()     // Catch: all -> 0x0073, Exception -> 0x0077
            r1 = 1
            java.lang.String r2 = "t_localnotification"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r0 = r0.query(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: all -> 0x0073, Exception -> 0x0077
            if (r0 == 0) goto L_0x0045
            int r1 = r0.getCount()     // Catch: all -> 0x006d, Exception -> 0x006f
            if (r1 <= 0) goto L_0x0045
            int r1 = r0.getCount()     // Catch: all -> 0x006d, Exception -> 0x006f
            int[] r1 = new int[r1]     // Catch: all -> 0x006d, Exception -> 0x006f
            r0.moveToFirst()     // Catch: Exception -> 0x0043, all -> 0x006d
            r2 = 0
        L_0x0033:
            int r3 = r0.getInt(r10)     // Catch: Exception -> 0x0043, all -> 0x006d
            r1[r2] = r3     // Catch: Exception -> 0x0043, all -> 0x006d
            int r2 = r2 + 1
            boolean r3 = r0.moveToNext()     // Catch: Exception -> 0x0043, all -> 0x006d
            if (r3 != 0) goto L_0x0033
            r11 = r1
            goto L_0x0045
        L_0x0043:
            r2 = move-exception
            goto L_0x0071
        L_0x0045:
            boolean r1 = r13.m17641a(r12)     // Catch: all -> 0x006d, Exception -> 0x006f
            if (r1 == 0) goto L_0x005e
            java.lang.String r1 = "delete from t_localnotification"
            android.database.sqlite.SQLiteDatabase r2 = r13.getWritableDatabase()     // Catch: all -> 0x0056, Exception -> 0x0059
            r2.execSQL(r1)     // Catch: all -> 0x0056, Exception -> 0x0059
            r1 = 1
            goto L_0x005f
        L_0x0056:
            r1 = move-exception
            r2 = 1
            goto L_0x008f
        L_0x0059:
            r2 = move-exception
            r1 = r11
            r11 = r0
            r0 = 1
            goto L_0x007a
        L_0x005e:
            r1 = 0
        L_0x005f:
            if (r0 == 0) goto L_0x0064
            r0.close()
        L_0x0064:
            r13.m17640b(r10)
            if (r1 == 0) goto L_0x009d
            r13.m17640b(r12)
            goto L_0x009d
        L_0x006d:
            r1 = move-exception
            goto L_0x0075
        L_0x006f:
            r2 = move-exception
            r1 = r11
        L_0x0071:
            r11 = r0
            goto L_0x0079
        L_0x0073:
            r1 = move-exception
            r0 = r11
        L_0x0075:
            r2 = 0
            goto L_0x008f
        L_0x0077:
            r2 = move-exception
            r1 = r11
        L_0x0079:
            r0 = 0
        L_0x007a:
            r2.printStackTrace()     // Catch: all -> 0x008c
            if (r11 == 0) goto L_0x0082
            r11.close()
        L_0x0082:
            r13.m17640b(r10)
            if (r0 == 0) goto L_0x008a
            r13.m17640b(r12)
        L_0x008a:
            r11 = r1
            goto L_0x009d
        L_0x008c:
            r1 = move-exception
            r2 = r0
            r0 = r11
        L_0x008f:
            if (r0 == 0) goto L_0x0094
            r0.close()
        L_0x0094:
            r13.m17640b(r10)
            if (r2 == 0) goto L_0x009c
            r13.m17640b(r12)
        L_0x009c:
            throw r1
        L_0x009d:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p164w.C1514b.m17666a():int[]");
    }

    /* renamed from: b */
    public long m17658b(long j, int i, int i2, int i3, String str, long j2, long j3) {
        if (m17641a(true)) {
            try {
                String str2 = "ln_id=" + j;
                ContentValues contentValues = new ContentValues();
                contentValues.put("ln_id", Long.valueOf(j));
                contentValues.put("ln_count", Integer.valueOf(i));
                contentValues.put("ln_remove", Integer.valueOf(i2));
                contentValues.put("ln_type", Integer.valueOf(i3));
                contentValues.put("ln_extra", str);
                contentValues.put("ln_trigger_time", Long.valueOf(j2));
                contentValues.put("ln_add_time", Long.valueOf(j3));
                return getWritableDatabase().update("t_localnotification", contentValues, str2, null);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                m17640b(true);
            }
        }
        return 0L;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE t_localnotification (_id INTEGER PRIMARY KEY AUTOINCREMENT ,ln_id long not null,ln_count integer not null,ln_remove integer not null,ln_type integer not null,ln_extra text ,ln_trigger_time long ,ln_add_time long );");
        } catch (Exception unused) {
            Logger.m18390v("LocalNotificationDb", "表已经存在");
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS t_localnotification");
        onCreate(sQLiteDatabase);
    }
}
