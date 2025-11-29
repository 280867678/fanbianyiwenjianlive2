package com.tencent.smtt.sdk;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.text.TextUtils;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.tencent.smtt.sdk.CookieManager;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.sdk.j */
public class C4670j {

    /* renamed from: a */
    public static final String f2502a = CookieManager.LOGTAG;

    /* renamed from: b */
    static File f2503b;

    /* renamed from: a */
    public static File m2559a(Context context) {
        if (f2503b == null && context != null) {
            f2503b = new File(context.getDir("webview", 0), "Cookies");
        }
        if (f2503b == null) {
            f2503b = new File("/data/data/" + context.getPackageName() + File.separator + "app_webview" + File.separator + "Cookies");
        }
        return f2503b;
    }

    /* renamed from: a */
    private static String m2560a(SQLiteDatabase sQLiteDatabase, String str) {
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
                    sb.append(",");
                } catch (Exception unused) {
                }
            }
            sb.append("\n");
        } while (rawQuery.moveToNext());
        return sb.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0036, code lost:
        if (r4.isOpen() != false) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0045, code lost:
        if (r4.isOpen() != false) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0047, code lost:
        r4.close();
     */
    /* renamed from: a */
    public static ArrayList<String> m2561a(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor = null;
        if (sQLiteDatabase == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery("select * from sqlite_master where type='table'", null);
            if (rawQuery.moveToFirst()) {
                do {
                    String string = rawQuery.getString(1);
                    rawQuery.getString(4);
                    arrayList.add(string);
                    m2560a(sQLiteDatabase, string);
                } while (rawQuery.moveToNext());
            }
            if (rawQuery != null) {
                rawQuery.close();
            }
            if (sQLiteDatabase != null) {
            }
        } catch (Throwable unused) {
            if (0 != 0) {
                cursor.close();
            }
            if (sQLiteDatabase != null) {
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c2, code lost:
        if (r0.isOpen() != false) goto L_0x00c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00c4, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00ef, code lost:
        if (r0.isOpen() != false) goto L_0x00c4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00f8 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00f9  */
    /* renamed from: a */
    public static void m2562a(Context context, CookieManager.EnumC4574a aVar, String str, boolean z, boolean z2) {
        String[] split;
        SQLiteDatabase c;
        if (context != null) {
            if ((aVar != CookieManager.EnumC4574a.MODE_KEYS || !TextUtils.isEmpty(str)) && (split = str.split(",")) != null && split.length >= 1 && (c = m2564c(context)) != null) {
                HashMap hashMap = new HashMap();
                Cursor cursor = null;
                try {
                    Cursor rawQuery = c.rawQuery("select * from cookies", null);
                    if (rawQuery.getCount() <= 0 || !rawQuery.moveToFirst()) {
                        if (rawQuery != null) {
                            rawQuery.close();
                        }
                        if (c != null) {
                        }
                        if (hashMap.isEmpty()) {
                            m2563b(context);
                            for (Map.Entry entry : hashMap.entrySet()) {
                                CookieManager.getInstance().setCookie((String) entry.getKey(), (String) entry.getValue(), true);
                            }
                            if (Build.VERSION.SDK_INT >= 21) {
                                CookieManager.getInstance().flush();
                            } else {
                                CookieSyncManager.getInstance().sync();
                            }
                            if (z) {
                                m2561a(m2564c(context));
                                int d = m2565d(context);
                                if (d != -1) {
                                    CookieManager.getInstance();
                                    CookieManager.setROMCookieDBVersion(context, d);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    do {
                        String string = rawQuery.getString(rawQuery.getColumnIndex("host_key"));
                        if (aVar == CookieManager.EnumC4574a.MODE_KEYS) {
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
                        hashMap.put(string, rawQuery.getString(rawQuery.getColumnIndex("value")) + ";" + rawQuery.getString(rawQuery.getColumnIndex("name")) + ";" + rawQuery.getInt(rawQuery.getColumnIndex("expires_utc")) + ";" + rawQuery.getInt(rawQuery.getColumnIndex("priority")));
                    } while (rawQuery.moveToNext());
                    if (rawQuery != null) {
                    }
                    if (c != null) {
                    }
                    if (hashMap.isEmpty()) {
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        cursor.close();
                    }
                    if (c != null && c.isOpen()) {
                        c.close();
                    }
                    throw th;
                }
            }
        }
    }

    /* renamed from: b */
    public static boolean m2563b(Context context) {
        if (context == null) {
            return false;
        }
        FileUtil.m2939a(m2559a(context), false);
        return true;
    }

    /* renamed from: c */
    public static SQLiteDatabase m2564c(Context context) {
        File a;
        SQLiteDatabase sQLiteDatabase = null;
        if (context == null || (a = m2559a(context)) == null) {
            return null;
        }
        try {
            sQLiteDatabase = SQLiteDatabase.openDatabase(a.getAbsolutePath(), null, 0);
        } catch (Exception unused) {
        }
        if (sQLiteDatabase == null) {
            TbsLog.m2975i(f2502a, "dbPath is not exist!");
        }
        return sQLiteDatabase;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0056, code lost:
        if (r4.isOpen() != false) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0058, code lost:
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x006a, code lost:
        if (r4.isOpen() != false) goto L_0x0058;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0066  */
    /* renamed from: d */
    public static int m2565d(Context context) {
        SQLiteDatabase sQLiteDatabase;
        System.currentTimeMillis();
        int i = 0;
        Cursor cursor = null;
        try {
            sQLiteDatabase = m2564c(context);
            if (sQLiteDatabase == null) {
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    sQLiteDatabase.close();
                }
                return -1;
            }
            try {
                Cursor rawQuery = sQLiteDatabase.rawQuery("select * from meta", null);
                int count = rawQuery.getCount();
                rawQuery.getColumnCount();
                if (count > 0 && rawQuery.moveToFirst()) {
                    while (true) {
                        if (!rawQuery.getString(0).equals(DatabaseFieldConfigLoader.FIELD_NAME_VERSION)) {
                            if (!rawQuery.moveToNext()) {
                                break;
                            }
                        } else {
                            i = Integer.parseInt(rawQuery.getString(1));
                            break;
                        }
                    }
                }
                if (rawQuery != null) {
                    rawQuery.close();
                }
                if (sQLiteDatabase != null) {
                }
            } catch (Throwable unused) {
                if (0 != 0) {
                    cursor.close();
                }
                if (sQLiteDatabase != null) {
                }
                return i;
            }
            return i;
        } catch (Throwable unused2) {
            sQLiteDatabase = null;
            if (0 != 0) {
            }
            if (sQLiteDatabase != null) {
            }
            return i;
        }
    }
}
