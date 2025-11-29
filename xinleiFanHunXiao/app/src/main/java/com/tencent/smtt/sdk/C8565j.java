package com.tencent.smtt.sdk;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.seven.movie.common.utils.IOUtils;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;

/* renamed from: com.tencent.smtt.sdk.j */
/* loaded from: classes12.dex */
public class C8565j {

    /* renamed from: a */
    public static final String f3754a = CookieManager.LOGTAG;

    /* renamed from: b */
    static File f3755b;

    /* renamed from: a */
    public static File m933a(Context context) {
        if (f3755b == null && context != null) {
            f3755b = new File(context.getDir("webview", 0), "Cookies");
        }
        if (f3755b == null) {
            f3755b = new File("/data/data/" + context.getPackageName() + File.separator + "app_webview" + File.separator + "Cookies");
        }
        return f3755b;
    }

    /* renamed from: a */
    private static String m930a(SQLiteDatabase sQLiteDatabase, String str) {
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
        if (r4.isOpen() != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
        if (r4.isOpen() != false) goto L21;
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
    public static java.util.ArrayList<java.lang.String> m931a(android.database.sqlite.SQLiteDatabase r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = "select * from sqlite_master where type='table'"
            android.database.Cursor r0 = r4.rawQuery(r2, r0)     // Catch: java.lang.Throwable -> L38
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L38
            if (r2 == 0) goto L2a
        L15:
            r2 = 1
            java.lang.String r2 = r0.getString(r2)     // Catch: java.lang.Throwable -> L38
            r3 = 4
            r0.getString(r3)     // Catch: java.lang.Throwable -> L38
            r1.add(r2)     // Catch: java.lang.Throwable -> L38
            m930a(r4, r2)     // Catch: java.lang.Throwable -> L38
            boolean r2 = r0.moveToNext()     // Catch: java.lang.Throwable -> L38
            if (r2 != 0) goto L15
        L2a:
            if (r0 == 0) goto L2f
            r0.close()
        L2f:
            if (r4 == 0) goto L49
            boolean r0 = r4.isOpen()
            if (r0 == 0) goto L49
            goto L46
        L38:
            if (r0 == 0) goto L3e
            r0.close()
        L3e:
            if (r4 == 0) goto L49
            boolean r0 = r4.isOpen()
            if (r0 == 0) goto L49
        L46:
            r4.close()
        L49:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C8565j.m931a(android.database.sqlite.SQLiteDatabase):java.util.ArrayList");
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e6, code lost:
        if (r0.isOpen() != false) goto L40;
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
    public static void m932a(android.content.Context r9, com.tencent.smtt.sdk.CookieManager.EnumC8469a r10, java.lang.String r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C8565j.m932a(android.content.Context, com.tencent.smtt.sdk.CookieManager$a, java.lang.String, boolean, boolean):void");
    }

    /* renamed from: b */
    public static boolean m929b(Context context) {
        if (context == null) {
            return false;
        }
        FileUtil.m551a(m933a(context), false);
        return true;
    }

    /* renamed from: c */
    public static SQLiteDatabase m928c(Context context) {
        File a;
        SQLiteDatabase sQLiteDatabase = null;
        if (context == null || (a = m933a(context)) == null) {
            return null;
        }
        try {
            sQLiteDatabase = SQLiteDatabase.openDatabase(a.getAbsolutePath(), null, 0);
        } catch (Exception unused) {
        }
        if (sQLiteDatabase == null) {
            TbsLog.m521i(f3754a, "dbPath is not exist!");
        }
        return sQLiteDatabase;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
        r0 = java.lang.Integer.parseInt(r1.getString(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
        if (r4.isOpen() != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0068, code lost:
        if (r4.isOpen() != false) goto L25;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m927d(android.content.Context r4) {
        /*
            java.lang.System.currentTimeMillis()
            r0 = 0
            r1 = 0
            android.database.sqlite.SQLiteDatabase r4 = m928c(r4)     // Catch: java.lang.Throwable -> L5c
            if (r4 != 0) goto L18
            r0 = -1
            if (r4 == 0) goto L17
            boolean r1 = r4.isOpen()
            if (r1 == 0) goto L17
            r4.close()
        L17:
            return r0
        L18:
            java.lang.String r2 = "select * from meta"
            android.database.Cursor r1 = r4.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L5a
            int r2 = r1.getCount()     // Catch: java.lang.Throwable -> L5a
            r1.getColumnCount()     // Catch: java.lang.Throwable -> L5a
            if (r2 <= 0) goto L49
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L5a
            if (r2 == 0) goto L49
        L2d:
            java.lang.String r2 = r1.getString(r0)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r3 = "version"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> L5a
            if (r2 == 0) goto L43
            r2 = 1
            java.lang.String r2 = r1.getString(r2)     // Catch: java.lang.Throwable -> L5a
            int r0 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L5a
            goto L49
        L43:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L5a
            if (r2 != 0) goto L2d
        L49:
            if (r1 == 0) goto L4e
            r1.close()
        L4e:
            if (r4 == 0) goto L6b
            boolean r1 = r4.isOpen()
            if (r1 == 0) goto L6b
        L56:
            r4.close()
            goto L6b
        L5a:
            goto L5d
        L5c:
            r4 = r1
        L5d:
            if (r1 == 0) goto L62
            r1.close()
        L62:
            if (r4 == 0) goto L6b
            boolean r1 = r4.isOpen()
            if (r1 == 0) goto L6b
            goto L56
        L6b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C8565j.m927d(android.content.Context):int");
    }
}
