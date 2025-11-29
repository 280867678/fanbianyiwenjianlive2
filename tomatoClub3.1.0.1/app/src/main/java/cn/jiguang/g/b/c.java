package cn.jiguang.g.b;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes.dex */
public final class c {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0076, code lost:
        if (r9.isClosed() != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
        r9.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a a(ContentResolver contentResolver, String str, a aVar) {
        Throwable th;
        Cursor cursor = null;
        try {
            int b = aVar.b();
            if (b == 0) {
                return aVar;
            }
            String[] strArr = new String[b];
            String[] strArr2 = new String[b];
            int i = 0;
            for (Map.Entry<String, Serializable> entry : aVar.a()) {
                strArr[i] = entry.getKey();
                strArr2[i] = String.valueOf(a.a(entry.getValue()));
                i++;
            }
            Cursor query = contentResolver.query(Uri.parse(str), strArr, null, strArr2, null);
            try {
                a aVar2 = new a();
                if (!(query == null || aVar == null || aVar.b() == 0)) {
                    for (int i2 = 0; i2 < query.getColumnCount(); i2++) {
                        String columnName = query.getColumnName(i2);
                        aVar2.a(columnName, a(query, i2, aVar.b(columnName, null)));
                    }
                }
                return aVar2;
            } catch (Throwable th2) {
                th = th2;
                cursor = query;
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static <T extends Serializable> T a(Cursor cursor, int i, T t) {
        T t2 = null;
        try {
            cursor.moveToFirst();
            String string = cursor.getString(i);
            if (string != null) {
                int a = a.a(t);
                if (a != 0) {
                    boolean z = true;
                    if (a != 1) {
                        if (a == 2) {
                            t2 = Integer.valueOf(cursor.getInt(i));
                        } else if (a == 3) {
                            if (cursor.getInt(i) <= 0) {
                                z = false;
                            }
                            t2 = Boolean.valueOf(z);
                        } else if (a == 4) {
                            t2 = Long.valueOf(cursor.getLong(i));
                        } else if (a == 5) {
                            t2 = Float.valueOf(cursor.getFloat(i));
                        }
                    }
                }
                t2 = string;
            }
        } catch (Throwable th) {
            Log.e("SpProviderHelper", "convert " + th.getMessage());
        }
        return t2 == null ? t : t2;
    }

    public static <T extends Serializable> boolean a(ContentResolver contentResolver, String str, String str2, T t) {
        return b(contentResolver, str, new a().a(str2, t));
    }

    public static boolean b(ContentResolver contentResolver, String str, a aVar) {
        ContentValues contentValues = new ContentValues();
        for (Map.Entry<String, Serializable> entry : aVar.a()) {
            int a = a.a(entry.getValue());
            if (a == 0) {
                contentValues.put(entry.getKey(), (String) null);
            } else if (a == 1) {
                contentValues.put(entry.getKey(), (String) entry.getValue());
            } else if (a == 2) {
                contentValues.put(entry.getKey(), (Integer) entry.getValue());
            } else if (a == 3) {
                contentValues.put(entry.getKey(), (Boolean) entry.getValue());
            } else if (a == 4) {
                contentValues.put(entry.getKey(), (Long) entry.getValue());
            } else if (a == 5) {
                contentValues.put(entry.getKey(), (Float) entry.getValue());
            }
        }
        return contentResolver.update(Uri.parse(str), contentValues, null, null) > 0;
    }
}
