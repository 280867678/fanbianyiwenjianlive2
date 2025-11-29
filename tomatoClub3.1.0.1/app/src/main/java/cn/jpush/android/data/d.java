package cn.jpush.android.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* loaded from: classes.dex */
public final class d extends f {
    private static volatile d b;
    private static final String[] a = {"_id", "ln_id", "ln_count", "ln_remove", "ln_type", "ln_extra", "ln_trigger_time", "ln_add_time"};
    private static final Object c = new Object();

    private d(Context context) {
        super(context, "jpush_local_notification.db", null, 1);
    }

    public static d a(Context context) {
        if (b == null) {
            synchronized (c) {
                if (b == null) {
                    b = new d(context.getApplicationContext());
                }
            }
        }
        return b;
    }

    public static e a(Cursor cursor) {
        if (!(cursor == null || cursor.getCount() == 0)) {
            try {
                e eVar = new e();
                eVar.a(cursor.getLong(1));
                eVar.a(cursor.getInt(2));
                eVar.b(cursor.getInt(3));
                eVar.c(cursor.getInt(4));
                eVar.a(cursor.getString(5));
                eVar.c(cursor.getLong(6));
                eVar.b(cursor.getLong(7));
                return eVar;
            } catch (Exception e) {
                e.getStackTrace();
            }
        }
        return null;
    }

    public final int a(long j) {
        try {
            if (!a(true)) {
                return 0;
            }
            return getWritableDatabase().delete("t_localnotification", "ln_id=" + j, null);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            b(true);
        }
    }

    public final long a(long j, int i, int i2, int i3, String str, long j2, long j3) {
        if (a(true)) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("ln_id", Long.valueOf(j));
                contentValues.put("ln_count", (Integer) 1);
                contentValues.put("ln_remove", (Integer) 0);
                contentValues.put("ln_type", (Integer) 0);
                contentValues.put("ln_extra", str);
                contentValues.put("ln_trigger_time", Long.valueOf(j2));
                contentValues.put("ln_add_time", Long.valueOf(j3));
                return getWritableDatabase().insert("t_localnotification", null, contentValues);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                b(true);
            }
        }
        return 0L;
    }

    public final Cursor a(int i, long j) {
        try {
            return getReadableDatabase().query(true, "t_localnotification", a, "ln_count=1 and ln_trigger_time<" + j, null, null, null, null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final Cursor a(long j, long j2) {
        try {
            return getReadableDatabase().query(true, "t_localnotification", a, "ln_count>0 and ln_trigger_time<" + (300000 + j) + " and ln_trigger_time>" + j, null, null, null, null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final e a(long j, int i) {
        if (a(false)) {
            Cursor cursor = null;
            try {
                cursor = getReadableDatabase().query(true, "t_localnotification", a, "ln_id=" + j + " and ln_type=0", null, null, null, null, null);
                if (cursor != null) {
                    cursor.moveToFirst();
                }
                return a(cursor);
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
                b(false);
            }
        } else {
            throw new Exception("open database failed");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] a() {
        Exception e;
        int[] iArr;
        boolean z;
        boolean z2;
        Cursor cursor;
        boolean z3;
        Cursor cursor2 = null;
        r11 = null;
        r11 = null;
        int[] iArr2 = null;
        if (!a(false)) {
            return null;
        }
        try {
            cursor = getReadableDatabase().query(true, "t_localnotification", new String[]{"ln_id"}, "1", null, null, null, null, null);
            if (cursor != null) {
                try {
                    try {
                        if (cursor.getCount() > 0) {
                            iArr = new int[cursor.getCount()];
                            try {
                                cursor.moveToFirst();
                                int i = 0;
                                do {
                                    iArr[i] = cursor.getInt(0);
                                    i++;
                                } while (cursor.moveToNext());
                                iArr2 = iArr;
                            } catch (Exception e2) {
                                e = e2;
                                cursor2 = cursor;
                                z = false;
                                try {
                                    e.printStackTrace();
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    b(false);
                                    if (z) {
                                        b(true);
                                    }
                                    return iArr;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    cursor = cursor2;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    b(false);
                                    if (z2) {
                                        b(true);
                                    }
                                    throw th;
                                }
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        iArr = iArr2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z2 = false;
                    if (cursor != null) {
                    }
                    b(false);
                    if (z2) {
                    }
                    throw th;
                }
            }
            if (a(true)) {
                try {
                    getWritableDatabase().execSQL("delete from t_localnotification");
                    z3 = true;
                } catch (Exception e4) {
                    e = e4;
                    iArr = iArr2;
                    cursor2 = cursor;
                    z = true;
                    e.printStackTrace();
                    if (cursor2 != null) {
                    }
                    b(false);
                    if (z) {
                    }
                    return iArr;
                } catch (Throwable th3) {
                    th = th3;
                    z2 = true;
                    if (cursor != null) {
                    }
                    b(false);
                    if (z2) {
                    }
                    throw th;
                }
            } else {
                z3 = false;
            }
            if (cursor != null) {
                cursor.close();
            }
            b(false);
            if (!z3) {
                return iArr2;
            }
            b(true);
            return iArr2;
        } catch (Exception e5) {
            e = e5;
            iArr = null;
        } catch (Throwable th4) {
            th = th4;
            cursor = null;
        }
    }

    public final long b(long j, int i, int i2, int i3, String str, long j2, long j3) {
        try {
            if (a(true)) {
                String str2 = "ln_id=" + j;
                ContentValues contentValues = new ContentValues();
                contentValues.put("ln_id", Long.valueOf(j));
                contentValues.put("ln_count", Integer.valueOf(i));
                contentValues.put("ln_remove", Integer.valueOf(i2));
                contentValues.put("ln_type", (Integer) 0);
                contentValues.put("ln_extra", str);
                contentValues.put("ln_trigger_time", Long.valueOf(j2));
                contentValues.put("ln_add_time", Long.valueOf(j3));
                return getWritableDatabase().update("t_localnotification", contentValues, str2, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            b(true);
        }
        return 0L;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE t_localnotification (_id INTEGER PRIMARY KEY AUTOINCREMENT ,ln_id long not null,ln_count integer not null,ln_remove integer not null,ln_type integer not null,ln_extra text ,ln_trigger_time long ,ln_add_time long );");
        } catch (Exception unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS t_localnotification");
        onCreate(sQLiteDatabase);
    }
}
