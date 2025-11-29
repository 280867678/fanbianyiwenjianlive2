package d.e.b.g;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import d.e.b.e.c;

/* compiled from: KVMgr.java */
/* loaded from: classes.dex */
public class k {
    public static final String KEY_COMMENT = "CommentKey";
    public static final String KEY_REWARD_VIDEO_AD = "RewardVideoAd";

    /* renamed from: a  reason: collision with root package name */
    private static k f7980a = null;

    /* renamed from: b  reason: collision with root package name */
    private static c f7981b = null;

    /* renamed from: c  reason: collision with root package name */
    private static final int f7982c = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final Object f7983d = new Object();

    private k() {
    }

    public static k a() {
        if (f7980a == null && f7981b == null) {
            f7980a = new k();
            f7981b = new c(1);
        }
        return f7980a;
    }

    private boolean b(String str, String str2, String str3) {
        return c(str, str2, str3);
    }

    private synchronized boolean g(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        synchronized (f7983d) {
            SQLiteDatabase writableDatabase = f7981b.getWritableDatabase();
            try {
                writableDatabase.delete(c.TABLE_STRING, "Name='" + str + "' AND " + c.KEY + "='" + str2 + "'", null);
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        }
        return true;
    }

    private synchronized boolean h(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        synchronized (f7983d) {
            SQLiteDatabase readableDatabase = f7981b.getReadableDatabase();
            try {
                Cursor query = readableDatabase.query(c.TABLE_STRING, null, "Name='" + str + "' AND " + c.KEY + "='" + str2 + "'", null, null, null, null);
                if (query != null && query.getCount() > 0) {
                    query.close();
                    return true;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return false;
        }
    }

    private synchronized String i(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        synchronized (f7983d) {
            SQLiteDatabase writableDatabase = f7981b.getWritableDatabase();
            try {
                Cursor query = writableDatabase.query(c.TABLE_STRING, null, "Name='" + str + "' AND " + c.KEY + "='" + str2 + "'", null, null, null, null);
                if (query == null || query.getCount() <= 0) {
                    return null;
                }
                String a2 = a(query, c.VALUE);
                query.close();
                return a2;
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        }
    }

    public String c(String str, String str2) {
        return i(str, str2);
    }

    public boolean d(String str, String str2) {
        return c(str, str2, "");
    }

    public boolean e(String str, String str2) {
        return h(str, str2);
    }

    public boolean f(String str, String str2) {
        return g(str, str2);
    }

    private synchronized boolean c(String str, String str2, String str3) {
        Throwable th;
        Exception e2;
        if (str == null || str2 == null) {
            return false;
        }
        synchronized (f7983d) {
            SQLiteDatabase writableDatabase = f7981b.getWritableDatabase();
            Cursor cursor = null;
            try {
                try {
                    Cursor query = writableDatabase.query(c.TABLE_STRING, null, "Name='" + str + "' AND " + c.KEY + "='" + str2 + "'", null, null, null, null);
                    if (query != null) {
                        try {
                            if (query.getCount() > 0) {
                                query.close();
                                if (query != null && !query.isClosed()) {
                                    query.close();
                                }
                                return true;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            cursor = query;
                            e2.printStackTrace();
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    if (writableDatabase.insert(c.TABLE_STRING, null, a(str, str2, str3)) == -1) {
                        if (query != null && !query.isClosed()) {
                            query.close();
                        }
                        return false;
                    }
                    if (query != null && !query.isClosed()) {
                        query.close();
                    }
                    return true;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e4) {
                e2 = e4;
            }
        }
    }

    public boolean b(String str, String str2) {
        return h(str, str2);
    }

    public boolean a(String str, String str2) {
        return g(str, str2);
    }

    private ContentValues a(String str, String str2, String str3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(c.NAME, str);
        contentValues.put(c.KEY, str2);
        contentValues.put(c.VALUE, str3);
        return contentValues;
    }

    private static String a(Cursor cursor, String str) {
        if (cursor == null) {
            return "";
        }
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1) {
            return null;
        }
        return cursor.getString(columnIndex);
    }
}
