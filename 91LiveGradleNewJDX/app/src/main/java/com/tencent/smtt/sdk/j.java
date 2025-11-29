package com.tencent.smtt.sdk;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.tencent.smtt.sdk.CookieManager;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public static final String f864a = CookieManager.LOGTAG;

    /* renamed from: b  reason: collision with root package name */
    static File f865b;

    public static File a(Context context) {
        if (f865b == null && context != null) {
            f865b = new File(context.getDir("webview", 0), "Cookies");
        }
        if (f865b == null) {
            f865b = new File("/data/data/" + context.getPackageName() + File.separator + "app_webview" + File.separator + "Cookies");
        }
        return f865b;
    }

    private static String a(SQLiteDatabase sQLiteDatabase, String str) {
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

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
        if (r4.isOpen() != false) goto L_0x0047;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
        if (r4.isOpen() != false) goto L_0x0047;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
        r4.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList<String> a(SQLiteDatabase sQLiteDatabase) {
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
                a(sQLiteDatabase, string);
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

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ef, code lost:
        if (r0.isOpen() != false) goto L_0x00c4;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00be A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context, CookieManager.a aVar, String str, boolean z, boolean z2) {
        String[] split;
        SQLiteDatabase c;
        if (context != null) {
            if ((aVar != CookieManager.a.MODE_KEYS || !TextUtils.isEmpty(str)) && (split = str.split(",")) != null && split.length >= 1 && (c = c(context)) != null) {
                HashMap hashMap = new HashMap();
                Cursor cursor = null;
                try {
                    cursor = c.rawQuery("select * from cookies", null);
                } catch (Throwable th) {
                    try {
                        String str2 = f864a;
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
                        if (aVar == CookieManager.a.MODE_KEYS) {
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
                        hashMap.put(string, cursor.getString(cursor.getColumnIndex("value")) + ";" + cursor.getString(cursor.getColumnIndex("name")) + ";" + cursor.getInt(cursor.getColumnIndex("expires_utc")) + ";" + cursor.getInt(cursor.getColumnIndex("priority")));
                    } while (cursor.moveToNext());
                    if (hashMap.isEmpty()) {
                    }
                } else if (hashMap.isEmpty()) {
                    b(context);
                    for (Map.Entry entry : hashMap.entrySet()) {
                        CookieManager.getInstance().setCookie((String) entry.getKey(), (String) entry.getValue(), true);
                    }
                    if (Build.VERSION.SDK_INT >= 21) {
                        CookieManager.getInstance().flush();
                    } else {
                        CookieSyncManager.getInstance().sync();
                    }
                    if (z) {
                        a(c(context));
                        int d = d(context);
                        if (d != -1) {
                            CookieManager.getInstance();
                            CookieManager.setROMCookieDBVersion(context, d);
                        }
                    }
                }
            }
        }
    }

    public static boolean b(Context context) {
        if (context == null) {
            return false;
        }
        FileUtil.a(a(context), false);
        return true;
    }

    public static SQLiteDatabase c(Context context) {
        File a2;
        SQLiteDatabase sQLiteDatabase = null;
        if (context == null || (a2 = a(context)) == null) {
            return null;
        }
        try {
            sQLiteDatabase = SQLiteDatabase.openDatabase(a2.getAbsolutePath(), null, 0);
        } catch (Exception unused) {
        }
        if (sQLiteDatabase == null) {
            TbsLog.i(f864a, "dbPath is not exist!");
        }
        return sQLiteDatabase;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        r0 = java.lang.Integer.parseInt(r1.getString(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
        if (r4.isOpen() != false) goto L_0x0058;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
        if (r4.isOpen() != false) goto L_0x0058;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(Context context) {
        SQLiteDatabase sQLiteDatabase;
        System.currentTimeMillis();
        int i = 0;
        Cursor cursor = null;
        try {
            sQLiteDatabase = c(context);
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
                    if (!cursor.getString(0).equals(DatabaseFieldConfigLoader.FIELD_NAME_VERSION)) {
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
