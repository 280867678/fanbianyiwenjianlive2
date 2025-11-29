package com.tencent.smtt.sdk;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.lzy.okgo.model.Progress;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.tencent.qcloud.core.util.IOUtils;
import com.tencent.smtt.sdk.CookieManager;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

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
    */
    public static ArrayList<String> m11744a(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor = null;
        if (sQLiteDatabase == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            cursor = sQLiteDatabase.rawQuery("select * from sqlite_master where type='table'", null);
        } catch (Throwable unused) {
            if (cursor != null) {
                cursor.close();
            }
            if (sQLiteDatabase != null) {
            }
        }
        if (cursor.moveToFirst()) {
            do {
                String string = cursor.getString(1);
                cursor.getString(4);
                arrayList.add(string);
                m11743a(sQLiteDatabase, string);
            } while (cursor.moveToNext());
            if (cursor != null) {
                cursor.close();
            }
            if (sQLiteDatabase != null) {
            }
            return arrayList;
        }
        if (cursor != null) {
        }
        if (sQLiteDatabase != null) {
        }
        return arrayList;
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
    */
    public static void m11745a(Context context, CookieManager.EnumC3637a aVar, String str, boolean z, boolean z2) {
        String[] split;
        SQLiteDatabase c;
        if (context != null) {
            if ((aVar != CookieManager.EnumC3637a.MODE_KEYS || !TextUtils.isEmpty(str)) && (split = str.split(",")) != null && split.length >= 1 && (c = m11741c(context)) != null) {
                HashMap hashMap = new HashMap();
                Cursor cursor = null;
                try {
                    cursor = c.rawQuery("select * from cookies", null);
                } catch (Throwable th) {
                    try {
                        String str2 = f11157a;
                        Log.e(str2, "getCookieDBVersion exception:" + th.toString());
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (c != null) {
                        }
                    } finally {
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (c != null && c.isOpen()) {
                            c.close();
                        }
                    }
                }
                if (cursor.getCount() > 0 && cursor.moveToFirst()) {
                    do {
                        String string = cursor.getString(cursor.getColumnIndex("host_key"));
                        if (aVar == CookieManager.EnumC3637a.MODE_KEYS) {
                            int length = split.length;
                            boolean z3 = false;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    break;
                                } else if (string.equals(split[i])) {
                                    z3 = true;
                                    break;
                                } else {
                                    i++;
                                }
                            }
                            if (!z3) {
                            }
                        }
                        hashMap.put(string, cursor.getString(cursor.getColumnIndex(LitePalParser.ATTR_VALUE)) + ";" + cursor.getString(cursor.getColumnIndex("name")) + ";" + cursor.getInt(cursor.getColumnIndex("expires_utc")) + ";" + cursor.getInt(cursor.getColumnIndex(Progress.PRIORITY)));
                    } while (cursor.moveToNext());
                    if (hashMap.isEmpty()) {
                    }
                } else if (hashMap.isEmpty()) {
                    m11742b(context);
                    for (Map.Entry entry : hashMap.entrySet()) {
                        CookieManager.getInstance().setCookie((String) entry.getKey(), (String) entry.getValue(), true);
                    }
                    if (Build.VERSION.SDK_INT >= 21) {
                        CookieManager.getInstance().flush();
                    } else {
                        CookieSyncManager.getInstance().sync();
                    }
                    if (z) {
                        m11744a(m11741c(context));
                        int d = m11740d(context);
                        if (d != -1) {
                            CookieManager.getInstance();
                            CookieManager.setROMCookieDBVersion(context, d);
                        }
                    }
                }
            }
        }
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
    */
    public static int m11740d(Context context) {
        SQLiteDatabase sQLiteDatabase;
        System.currentTimeMillis();
        int i = 0;
        Cursor cursor = null;
        try {
            sQLiteDatabase = m11741c(context);
        } catch (Throwable unused) {
            sQLiteDatabase = null;
        }
        if (sQLiteDatabase == null) {
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                sQLiteDatabase.close();
            }
            return -1;
        }
        try {
            cursor = sQLiteDatabase.rawQuery("select * from meta", null);
            int count = cursor.getCount();
            cursor.getColumnCount();
            if (count > 0 && cursor.moveToFirst()) {
                while (true) {
                    if (!cursor.getString(0).equals(LitePalParser.NODE_VERSION)) {
                        if (!cursor.moveToNext()) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            if (sQLiteDatabase != null) {
            }
        } catch (Throwable unused2) {
            if (cursor != null) {
                cursor.close();
            }
            if (sQLiteDatabase != null) {
            }
            return i;
        }
        return i;
    }
}
