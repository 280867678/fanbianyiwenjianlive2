package com.tencent.smtt.sdk;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.one.cucumber.utils.C10723w;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.umeng.socialize.net.dplus.p431a.C16399a;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;

/* renamed from: com.tencent.smtt.sdk.j */
/* loaded from: classes3.dex */
public class C13209j {

    /* renamed from: a */
    public static final String f46209a = CookieManager.LOGTAG;

    /* renamed from: b */
    static File f46210b;

    /* renamed from: a */
    public static File m27007a(Context context) {
        if (f46210b == null && context != null) {
            f46210b = new File(context.getDir(C10723w.f36410i, 0), "Cookies");
        }
        if (f46210b == null) {
            f46210b = new File(C16399a.f51338a + context.getPackageName() + File.separator + "app_webview" + File.separator + "Cookies");
        }
        return f46210b;
    }

    /* renamed from: a */
    private static String m27004a(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor rawQuery = sQLiteDatabase.rawQuery("select * from " + str, null);
        int count = rawQuery.getCount();
        int columnCount = rawQuery.getColumnCount();
        StringBuilder sb = new StringBuilder();
        sb.append("raws:" + count + ",columns:" + columnCount + "\n");
        if (count <= 0 || !rawQuery.moveToFirst()) {
            return sb.toString();
        }
        do {
            sb.append("\n");
            for (int i = 0; i < columnCount; i++) {
                try {
                    sb.append(rawQuery.getString(i));
                    sb.append(C16737c.f52602r);
                } catch (Exception unused) {
                }
            }
            sb.append("\n");
        } while (rawQuery.moveToNext());
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
        if (r4.isOpen() != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
        if (r4.isOpen() != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
        r4.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList<java.lang.String> m27005a(android.database.sqlite.SQLiteDatabase r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = "select * from sqlite_master where type='table'"
            android.database.Cursor r0 = r4.rawQuery(r2, r0)     // Catch: java.lang.Throwable -> L4a
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L4a
            if (r2 == 0) goto L2a
        L15:
            r2 = 1
            java.lang.String r2 = r0.getString(r2)     // Catch: java.lang.Throwable -> L4a
            r3 = 4
            r0.getString(r3)     // Catch: java.lang.Throwable -> L4a
            r1.add(r2)     // Catch: java.lang.Throwable -> L4a
            m27004a(r4, r2)     // Catch: java.lang.Throwable -> L4a
            boolean r2 = r0.moveToNext()     // Catch: java.lang.Throwable -> L4a
            if (r2 != 0) goto L15
        L2a:
            if (r0 == 0) goto L2f
            r0.close()
        L2f:
            if (r4 == 0) goto L5b
            boolean r0 = r4.isOpen()
            if (r0 == 0) goto L5b
            goto L58
        L38:
            r1 = move-exception
            if (r0 == 0) goto L3e
            r0.close()
        L3e:
            if (r4 == 0) goto L49
            boolean r0 = r4.isOpen()
            if (r0 == 0) goto L49
            r4.close()
        L49:
            throw r1
        L4a:
            if (r0 == 0) goto L50
            r0.close()
        L50:
            if (r4 == 0) goto L5b
            boolean r0 = r4.isOpen()
            if (r0 == 0) goto L5b
        L58:
            r4.close()
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C13209j.m27005a(android.database.sqlite.SQLiteDatabase):java.util.ArrayList");
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e9, code lost:
        if (r0.isOpen() != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m27006a(android.content.Context r9, com.tencent.smtt.sdk.CookieManager.EnumC13113a r10, java.lang.String r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C13209j.m27006a(android.content.Context, com.tencent.smtt.sdk.CookieManager$a, java.lang.String, boolean, boolean):void");
    }

    /* renamed from: b */
    public static boolean m27003b(Context context) {
        if (context == null) {
            return false;
        }
        FileUtil.m26625a(m27007a(context), false);
        return true;
    }

    /* renamed from: c */
    public static SQLiteDatabase m27002c(Context context) {
        File a;
        SQLiteDatabase sQLiteDatabase = null;
        if (context == null || (a = m27007a(context)) == null) {
            return null;
        }
        try {
            sQLiteDatabase = SQLiteDatabase.openDatabase(a.getAbsolutePath(), null, 0);
        } catch (Exception unused) {
        }
        if (sQLiteDatabase == null) {
            TbsLog.m26595i(f46209a, "dbPath is not exist!");
        }
        return sQLiteDatabase;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:26:0x005a
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: d */
    public static int m27001d(android.content.Context r4) {
        /*
            java.lang.System.currentTimeMillis()
            r0 = 0
            r1 = 0
            android.database.sqlite.SQLiteDatabase r4 = m27002c(r4)     // Catch: java.lang.Throwable -> L71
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
            android.database.Cursor r1 = r4.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L5c
            int r2 = r1.getCount()     // Catch: java.lang.Throwable -> L5c
            r1.getColumnCount()     // Catch: java.lang.Throwable -> L5c
            if (r2 <= 0) goto L49
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L5c
            if (r2 == 0) goto L49
        L2d:
            java.lang.String r2 = r1.getString(r0)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r3 = "version"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> L5c
            if (r2 == 0) goto L43
            r2 = 1
            java.lang.String r2 = r1.getString(r2)     // Catch: java.lang.Throwable -> L5c
            int r0 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L5c
            goto L49
        L43:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L5c
            if (r2 != 0) goto L2d
        L49:
            if (r1 == 0) goto L4e
            r1.close()
        L4e:
            if (r4 == 0) goto L80
            boolean r1 = r4.isOpen()
            if (r1 == 0) goto L80
        L56:
            r4.close()
            goto L80
        L5a:
            r0 = move-exception
            goto L60
        L5c:
            goto L72
        L5e:
            r0 = move-exception
            r4 = r1
        L60:
            if (r1 == 0) goto L65
            r1.close()
        L65:
            if (r4 == 0) goto L70
            boolean r1 = r4.isOpen()
            if (r1 == 0) goto L70
            r4.close()
        L70:
            throw r0
        L71:
            r4 = r1
        L72:
            if (r1 == 0) goto L77
            r1.close()
        L77:
            if (r4 == 0) goto L80
            boolean r1 = r4.isOpen()
            if (r1 == 0) goto L80
            goto L56
        L80:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C13209j.m27001d(android.content.Context):int");
    }
}
