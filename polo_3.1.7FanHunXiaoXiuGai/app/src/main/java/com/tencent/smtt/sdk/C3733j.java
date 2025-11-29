package com.tencent.smtt.sdk;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.tencent.qcloud.core.util.IOUtils;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;

/* renamed from: com.tencent.smtt.sdk.j */
/* loaded from: classes2.dex */
public class C3733j {

    /* renamed from: a */
    public static final String f11157a = CookieManager.LOGTAG;

    /* renamed from: b */
    public static File f11158b;

    /* renamed from: a */
    public static File m11746a(Context context) {
        if (f11158b == null && context != null) {
            f11158b = new File(context.getDir("webview", 0), "Cookies");
        }
        if (f11158b == null) {
            f11158b = new File("/data/data/" + context.getPackageName() + File.separator + "app_webview" + File.separator + "Cookies");
        }
        return f11158b;
    }

    /* renamed from: a */
    public static String m11743a(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor rawQuery = sQLiteDatabase.rawQuery("select * from " + str, null);
        int count = rawQuery.getCount();
        int columnCount = rawQuery.getColumnCount();
        StringBuilder sb = new StringBuilder();
        sb.append("raws:" + count + ",columns:" + columnCount + IOUtils.LINE_SEPARATOR_UNIX);
        if (count <= 0 || !rawQuery.moveToFirst()) {
            return sb.toString();
        }
        do {
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            for (int i = 0; i < columnCount; i++) {
                try {
                    sb.append(rawQuery.getString(i));
                    sb.append(",");
                } catch (Exception unused) {
                }
            }
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        } while (rawQuery.moveToNext());
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
        if (r4.isOpen() != false) goto L_0x0046;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
        if (r4.isOpen() != false) goto L_0x0046;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
        r4.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList<java.lang.String> m11744a(android.database.sqlite.SQLiteDatabase r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = "select * from sqlite_master where type='table'"
            android.database.Cursor r0 = r4.rawQuery(r2, r0)     // Catch: all -> 0x0038
            boolean r2 = r0.moveToFirst()     // Catch: all -> 0x0038
            if (r2 == 0) goto L_0x002a
        L_0x0015:
            r2 = 1
            java.lang.String r2 = r0.getString(r2)     // Catch: all -> 0x0038
            r3 = 4
            r0.getString(r3)     // Catch: all -> 0x0038
            r1.add(r2)     // Catch: all -> 0x0038
            m11743a(r4, r2)     // Catch: all -> 0x0038
            boolean r2 = r0.moveToNext()     // Catch: all -> 0x0038
            if (r2 != 0) goto L_0x0015
        L_0x002a:
            if (r0 == 0) goto L_0x002f
            r0.close()
        L_0x002f:
            if (r4 == 0) goto L_0x0049
            boolean r0 = r4.isOpen()
            if (r0 == 0) goto L_0x0049
            goto L_0x0046
        L_0x0038:
            if (r0 == 0) goto L_0x003e
            r0.close()
        L_0x003e:
            if (r4 == 0) goto L_0x0049
            boolean r0 = r4.isOpen()
            if (r0 == 0) goto L_0x0049
        L_0x0046:
            r4.close()
        L_0x0049:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C3733j.m11744a(android.database.sqlite.SQLiteDatabase):java.util.ArrayList");
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e6, code lost:
        if (r0.isOpen() != false) goto L_0x00bc;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ef A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f0  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m11745a(android.content.Context r9, com.tencent.smtt.sdk.CookieManager.EnumC3637a r10, java.lang.String r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C3733j.m11745a(android.content.Context, com.tencent.smtt.sdk.CookieManager$a, java.lang.String, boolean, boolean):void");
    }

    /* renamed from: b */
    public static boolean m11742b(Context context) {
        if (context == null) {
            return false;
        }
        FileUtil.m11364a(m11746a(context), false);
        return true;
    }

    /* renamed from: c */
    public static SQLiteDatabase m11741c(Context context) {
        File a;
        SQLiteDatabase sQLiteDatabase = null;
        if (context == null || (a = m11746a(context)) == null) {
            return null;
        }
        try {
            sQLiteDatabase = SQLiteDatabase.openDatabase(a.getAbsolutePath(), null, 0);
        } catch (Exception unused) {
        }
        if (sQLiteDatabase == null) {
            TbsLog.m11334i(f11157a, "dbPath is not exist!");
        }
        return sQLiteDatabase;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
        r0 = java.lang.Integer.parseInt(r1.getString(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
        if (r4.isOpen() != false) goto L_0x0056;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0068, code lost:
        if (r4.isOpen() != false) goto L_0x0056;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m11740d(android.content.Context r4) {
        /*
            java.lang.System.currentTimeMillis()
            r0 = 0
            r1 = 0
            android.database.sqlite.SQLiteDatabase r4 = m11741c(r4)     // Catch: all -> 0x005c
            if (r4 != 0) goto L_0x0018
            r0 = -1
            if (r4 == 0) goto L_0x0017
            boolean r1 = r4.isOpen()
            if (r1 == 0) goto L_0x0017
            r4.close()
        L_0x0017:
            return r0
        L_0x0018:
            java.lang.String r2 = "select * from meta"
            android.database.Cursor r1 = r4.rawQuery(r2, r1)     // Catch: all -> 0x005a
            int r2 = r1.getCount()     // Catch: all -> 0x005a
            r1.getColumnCount()     // Catch: all -> 0x005a
            if (r2 <= 0) goto L_0x0049
            boolean r2 = r1.moveToFirst()     // Catch: all -> 0x005a
            if (r2 == 0) goto L_0x0049
        L_0x002d:
            java.lang.String r2 = r1.getString(r0)     // Catch: all -> 0x005a
            java.lang.String r3 = "version"
            boolean r2 = r2.equals(r3)     // Catch: all -> 0x005a
            if (r2 == 0) goto L_0x0043
            r2 = 1
            java.lang.String r2 = r1.getString(r2)     // Catch: all -> 0x005a
            int r0 = java.lang.Integer.parseInt(r2)     // Catch: all -> 0x005a
            goto L_0x0049
        L_0x0043:
            boolean r2 = r1.moveToNext()     // Catch: all -> 0x005a
            if (r2 != 0) goto L_0x002d
        L_0x0049:
            if (r1 == 0) goto L_0x004e
            r1.close()
        L_0x004e:
            if (r4 == 0) goto L_0x006b
            boolean r1 = r4.isOpen()
            if (r1 == 0) goto L_0x006b
        L_0x0056:
            r4.close()
            goto L_0x006b
        L_0x005a:
            goto L_0x005d
        L_0x005c:
            r4 = r1
        L_0x005d:
            if (r1 == 0) goto L_0x0062
            r1.close()
        L_0x0062:
            if (r4 == 0) goto L_0x006b
            boolean r1 = r4.isOpen()
            if (r1 == 0) goto L_0x006b
            goto L_0x0056
        L_0x006b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C3733j.m11740d(android.content.Context):int");
    }
}
