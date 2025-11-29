package d.e.b.e;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.h;
import com.duoduo.data.model.j;
import com.duoduo.data.model.r;
import com.duoduo.data.model.t;
import com.duoduo.util.g;
import com.duoduo.util.i;
import com.duoduo.util.o0;
import com.duoduo.util.p;
import com.duoduo.util.v0.a;
import d.e.b.g.q;
import d.e.c.d;
import d.e.c.f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: DbMgr.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7807a = "DbMgr";

    /* renamed from: b  reason: collision with root package name */
    private static a f7808b = null;

    /* renamed from: c  reason: collision with root package name */
    private static b f7809c = null;

    /* renamed from: d  reason: collision with root package name */
    private static final Object f7810d = new Object();

    /* renamed from: e  reason: collision with root package name */
    private static final int f7811e = 7;

    /* renamed from: f  reason: collision with root package name */
    private static final int f7812f = 500;

    private b() {
    }

    private synchronized boolean a(int i2, int i3, r rVar) {
        Throwable th;
        Exception e2;
        if (rVar == null) {
            return false;
        }
        synchronized (f7810d) {
            SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
            Cursor cursor = null;
            try {
                try {
                    Cursor query = writableDatabase.query("TPlaylist", null, "PlId=" + i2 + " AND Uid" + LoginConstants.EQUAL + i3 + " AND Id" + LoginConstants.EQUAL + rVar.f3687a, null, null, null, null);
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
                    ContentValues a2 = a(rVar);
                    a2.put("PlId", Integer.valueOf(i2));
                    a2.put("Uid", Integer.valueOf(i3));
                    if (writableDatabase.insert("TPlaylist", null, a2) == -1) {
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

    private synchronized boolean c(int i2, r rVar) {
        Throwable th;
        Exception e2;
        if (rVar == null) {
            return false;
        }
        synchronized (f7810d) {
            SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
            Cursor cursor = null;
            try {
                try {
                    Cursor query = writableDatabase.query("TConcernList", null, "Uid=" + i2 + " AND Id" + LoginConstants.EQUAL + rVar.f3687a, null, null, null, null);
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
                    ContentValues a2 = a(rVar);
                    a2.put("Uid", Integer.valueOf(i2));
                    if (writableDatabase.insert("TConcernList", null, a2) == -1) {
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

    private synchronized boolean d(int i2, r rVar) {
        Throwable th;
        Exception e2;
        if (rVar == null) {
            return false;
        }
        synchronized (f7810d) {
            SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
            Cursor cursor = null;
            try {
                try {
                    Cursor query = writableDatabase.query("TPlaylist", null, "PlId=" + i2 + " AND Id" + LoginConstants.EQUAL + rVar.f3687a, null, null, null, null);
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
                    ContentValues a2 = a(rVar);
                    a2.put("PlId", Integer.valueOf(i2));
                    if (writableDatabase.insert("TPlaylist", null, a2) == -1) {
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

    private synchronized void g() {
        Throwable th;
        Exception e2;
        synchronized (f7810d) {
            SQLiteDatabase readableDatabase = f7808b.getReadableDatabase();
            Cursor cursor = null;
            try {
                try {
                    cursor = readableDatabase.rawQuery("SELECT COUNT(*) AS count FROM TConcernList", null);
                    int i2 = 0;
                    if (cursor != null) {
                        try {
                            if (cursor.moveToNext()) {
                                i2 = cursor.getInt(cursor.getColumnIndex("count"));
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            cursor = cursor;
                            e2.printStackTrace();
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    if (i2 > 300) {
                        readableDatabase.delete("TConcernList", "Uid=" + q.k().c() + " AND Id IN (SELECT Id FROM TConcernList ORDER BY Id limit 100)", null);
                    }
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e4) {
                e2 = e4;
            }
        }
    }

    private static String i(int i2, int i3) {
        return "Id=" + i2 + " AND DLQuality" + LoginConstants.EQUAL + i3;
    }

    private int j() {
        return (int) (System.currentTimeMillis() / 1000);
    }

    public static b k() {
        if (f7809c == null && f7808b == null) {
            f7808b = new a(7);
            f7809c = new b();
        }
        return f7809c;
    }

    public final void b() {
        a aVar = f7808b;
        if (aVar != null) {
            aVar.close();
        }
    }

    public final synchronized boolean e(int i2, int i3) {
        String i4;
        i4 = i(i2, i3);
        return a(i4 + " AND DLType=" + f.Download.b());
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        if (r1.isClosed() == false) goto L_0x0058;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean f(int r11, int r12) {
        /*
            r10 = this;
            monitor-enter(r10)
            java.lang.Object r0 = d.e.b.e.b.f7810d     // Catch: all -> 0x007e
            monitor-enter(r0)     // Catch: all -> 0x007e
            d.e.b.e.a r1 = d.e.b.e.b.f7808b     // Catch: all -> 0x007b
            android.database.sqlite.SQLiteDatabase r2 = r1.getReadableDatabase()     // Catch: all -> 0x007b
            r1 = 0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x005c, Exception -> 0x005e
            r3.<init>()     // Catch: all -> 0x005c, Exception -> 0x005e
            java.lang.String r4 = "PlId="
            r3.append(r4)     // Catch: all -> 0x005c, Exception -> 0x005e
            r3.append(r11)     // Catch: all -> 0x005c, Exception -> 0x005e
            java.lang.String r11 = " AND "
            r3.append(r11)     // Catch: all -> 0x005c, Exception -> 0x005e
            java.lang.String r11 = "Id"
            r3.append(r11)     // Catch: all -> 0x005c, Exception -> 0x005e
            java.lang.String r11 = "="
            r3.append(r11)     // Catch: all -> 0x005c, Exception -> 0x005e
            r3.append(r12)     // Catch: all -> 0x005c, Exception -> 0x005e
            java.lang.String r5 = r3.toString()     // Catch: all -> 0x005c, Exception -> 0x005e
            java.lang.String r3 = "TPlaylist"
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: all -> 0x005c, Exception -> 0x005e
            if (r1 == 0) goto L_0x0050
            int r11 = r1.getCount()     // Catch: all -> 0x005c, Exception -> 0x005e
            if (r11 <= 0) goto L_0x0050
            r11 = 1
            if (r1 == 0) goto L_0x004d
            boolean r12 = r1.isClosed()     // Catch: all -> 0x007b
            if (r12 != 0) goto L_0x004d
            r1.close()     // Catch: all -> 0x007b
        L_0x004d:
            monitor-exit(r0)     // Catch: all -> 0x007b
            monitor-exit(r10)
            return r11
        L_0x0050:
            if (r1 == 0) goto L_0x006b
            boolean r11 = r1.isClosed()     // Catch: all -> 0x007b
            if (r11 != 0) goto L_0x006b
        L_0x0058:
            r1.close()     // Catch: all -> 0x007b
            goto L_0x006b
        L_0x005c:
            r11 = move-exception
            goto L_0x006f
        L_0x005e:
            r11 = move-exception
            r11.printStackTrace()     // Catch: all -> 0x005c
            if (r1 == 0) goto L_0x006b
            boolean r11 = r1.isClosed()     // Catch: all -> 0x007b
            if (r11 != 0) goto L_0x006b
            goto L_0x0058
        L_0x006b:
            monitor-exit(r0)     // Catch: all -> 0x007b
            r11 = 0
            monitor-exit(r10)
            return r11
        L_0x006f:
            if (r1 == 0) goto L_0x007a
            boolean r12 = r1.isClosed()     // Catch: all -> 0x007b
            if (r12 != 0) goto L_0x007a
            r1.close()     // Catch: all -> 0x007b
        L_0x007a:
            throw r11     // Catch: all -> 0x007b
        L_0x007b:
            r11 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x007b
            throw r11     // Catch: all -> 0x007e
        L_0x007e:
            r11 = move-exception
            monitor-exit(r10)
            goto L_0x0082
        L_0x0081:
            throw r11
        L_0x0082:
            goto L_0x0081
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.e.b.f(int, int):boolean");
    }

    public final synchronized List<r> h(int i2, int i3) {
        int c2;
        if (i2 == 0) {
            i2 = Integer.MAX_VALUE;
        }
        c2 = q.k().c();
        return a(c2, i2, "Id DESC", i3 + " , 30");
    }

    private void h() {
        List<r> f2 = f();
        if (f2 != null) {
            int size = f2.size();
            while (size > 500) {
                c(f2.get(size - 1).f3687a);
                f2 = f();
                size = f2.size();
            }
        }
    }

    private static void i() {
        p.b("/data/data/com.shoujiduoduo.dj/databases/duoduo_dj.db", new File(new File(i.a(2)), "database.db").getAbsolutePath());
    }

    public final synchronized boolean b(int i2, int i3, int i4) {
        if (i4 == 0) {
            return false;
        }
        synchronized (f7810d) {
            SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
            try {
                writableDatabase.delete("TFavoriteVideo", "PlId=" + i2 + " AND Uid" + LoginConstants.EQUAL + i3 + " AND Id" + LoginConstants.EQUAL + i4, null);
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.database.Cursor] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized java.util.List<com.duoduo.data.model.h> e() {
        /*
            r11 = this;
            monitor-enter(r11)
            java.lang.Object r0 = d.e.b.e.b.f7810d     // Catch: all -> 0x0080
            monitor-enter(r0)     // Catch: all -> 0x0080
            d.e.b.e.a r1 = d.e.b.e.b.f7808b     // Catch: all -> 0x007d
            android.database.sqlite.SQLiteDatabase r2 = r1.getReadableDatabase()     // Catch: all -> 0x007d
            r1 = 0
            java.lang.String r3 = "TDownload"
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r9 = "_id DESC"
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: all -> 0x0058, Exception -> 0x005d
            if (r2 == 0) goto L_0x0045
            int r3 = r2.getCount()     // Catch: Exception -> 0x0043, all -> 0x0070
            r4 = 1
            if (r3 >= r4) goto L_0x0022
            goto L_0x0045
        L_0x0022:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: Exception -> 0x0043, all -> 0x0070
            r3.<init>()     // Catch: Exception -> 0x0043, all -> 0x0070
        L_0x0027:
            boolean r4 = r2.moveToNext()     // Catch: Exception -> 0x0043, all -> 0x0070
            if (r4 == 0) goto L_0x0035
            com.duoduo.data.model.h r4 = r11.a(r2)     // Catch: Exception -> 0x0043, all -> 0x0070
            r3.add(r4)     // Catch: Exception -> 0x0043, all -> 0x0070
            goto L_0x0027
        L_0x0035:
            if (r2 == 0) goto L_0x0040
            boolean r1 = r2.isClosed()     // Catch: all -> 0x007d
            if (r1 != 0) goto L_0x0040
            r2.close()     // Catch: all -> 0x007d
        L_0x0040:
            monitor-exit(r0)     // Catch: all -> 0x007d
            monitor-exit(r11)
            return r3
        L_0x0043:
            r3 = move-exception
            goto L_0x005f
        L_0x0045:
            if (r2 == 0) goto L_0x004a
            r2.close()     // Catch: Exception -> 0x0043, all -> 0x0070
        L_0x004a:
            if (r2 == 0) goto L_0x0055
            boolean r3 = r2.isClosed()     // Catch: all -> 0x007d
            if (r3 != 0) goto L_0x0055
            r2.close()     // Catch: all -> 0x007d
        L_0x0055:
            monitor-exit(r0)     // Catch: all -> 0x007d
            monitor-exit(r11)
            return r1
        L_0x0058:
            r2 = move-exception
            r10 = r2
            r2 = r1
            r1 = r10
            goto L_0x0071
        L_0x005d:
            r3 = move-exception
            r2 = r1
        L_0x005f:
            r3.printStackTrace()     // Catch: all -> 0x0070
            if (r2 == 0) goto L_0x006d
            boolean r3 = r2.isClosed()     // Catch: all -> 0x007d
            if (r3 != 0) goto L_0x006d
            r2.close()     // Catch: all -> 0x007d
        L_0x006d:
            monitor-exit(r0)     // Catch: all -> 0x007d
            monitor-exit(r11)
            return r1
        L_0x0070:
            r1 = move-exception
        L_0x0071:
            if (r2 == 0) goto L_0x007c
            boolean r3 = r2.isClosed()     // Catch: all -> 0x007d
            if (r3 != 0) goto L_0x007c
            r2.close()     // Catch: all -> 0x007d
        L_0x007c:
            throw r1     // Catch: all -> 0x007d
        L_0x007d:
            r1 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x007d
            throw r1     // Catch: all -> 0x0080
        L_0x0080:
            r0 = move-exception
            monitor-exit(r11)
            goto L_0x0084
        L_0x0083:
            throw r0
        L_0x0084:
            goto L_0x0083
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.e.b.e():java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized List<Video> b(int i2, int i3, String str) {
        Throwable th;
        Exception e2;
        Cursor cursor;
        synchronized (f7810d) {
            Cursor cursor2 = null;
            try {
                try {
                    cursor = f7808b.getReadableDatabase().query("TFavoriteVideo", null, "PlId=" + i2 + " AND Uid" + LoginConstants.EQUAL + i3, null, null, null, str);
                    if (cursor != null) {
                        try {
                            if (cursor.getCount() >= 1) {
                                ArrayList arrayList = new ArrayList();
                                while (cursor.moveToNext()) {
                                    arrayList.add(c(cursor));
                                }
                                if (cursor != null && !cursor.isClosed()) {
                                    cursor.close();
                                }
                                return arrayList;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            e2.printStackTrace();
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            return null;
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = i2;
                    if (cursor2 != null && !cursor2.isClosed()) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e2 = e4;
                cursor = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        }
    }

    public final synchronized List<r> f(int i2) {
        return a(1, i2, "_id DESC");
    }

    public final synchronized boolean g(int i2, int i3) {
        return c(1, i2, i3);
    }

    public final synchronized List<r> f() {
        return a(2, "AccessTime DESC");
    }

    public final synchronized List<Video> g(int i2) {
        return b(10, i2, "_id DESC");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized List<h> e(int i2) {
        Throwable th;
        Cursor cursor;
        Exception e2;
        synchronized (f7810d) {
            Cursor cursor2 = null;
            try {
                try {
                    cursor = f7808b.getReadableDatabase().query("TDownload", null, "Id=" + i2, null, null, null, "DLQuality DESC");
                    if (cursor != null) {
                        try {
                            if (cursor.getCount() >= 1) {
                                ArrayList arrayList = new ArrayList();
                                while (cursor.moveToNext()) {
                                    arrayList.add(a(cursor));
                                }
                                if (cursor != null && !cursor.isClosed()) {
                                    cursor.close();
                                }
                                return arrayList;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            e2.printStackTrace();
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            return null;
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = i2;
                    if (cursor2 != null && !cursor2.isClosed()) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e2 = e4;
                cursor = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
        if (r1.isClosed() == false) goto L_0x006a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean c(int r11, int r12, int r13) {
        /*
            r10 = this;
            monitor-enter(r10)
            java.lang.Object r0 = d.e.b.e.b.f7810d     // Catch: all -> 0x0090
            monitor-enter(r0)     // Catch: all -> 0x0090
            d.e.b.e.a r1 = d.e.b.e.b.f7808b     // Catch: all -> 0x008d
            android.database.sqlite.SQLiteDatabase r2 = r1.getReadableDatabase()     // Catch: all -> 0x008d
            r1 = 0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x006e, Exception -> 0x0070
            r3.<init>()     // Catch: all -> 0x006e, Exception -> 0x0070
            java.lang.String r4 = "PlId="
            r3.append(r4)     // Catch: all -> 0x006e, Exception -> 0x0070
            r3.append(r11)     // Catch: all -> 0x006e, Exception -> 0x0070
            java.lang.String r11 = " AND "
            r3.append(r11)     // Catch: all -> 0x006e, Exception -> 0x0070
            java.lang.String r11 = "Uid"
            r3.append(r11)     // Catch: all -> 0x006e, Exception -> 0x0070
            java.lang.String r11 = "="
            r3.append(r11)     // Catch: all -> 0x006e, Exception -> 0x0070
            r3.append(r12)     // Catch: all -> 0x006e, Exception -> 0x0070
            java.lang.String r11 = " AND "
            r3.append(r11)     // Catch: all -> 0x006e, Exception -> 0x0070
            java.lang.String r11 = "Id"
            r3.append(r11)     // Catch: all -> 0x006e, Exception -> 0x0070
            java.lang.String r11 = "="
            r3.append(r11)     // Catch: all -> 0x006e, Exception -> 0x0070
            r3.append(r13)     // Catch: all -> 0x006e, Exception -> 0x0070
            java.lang.String r5 = r3.toString()     // Catch: all -> 0x006e, Exception -> 0x0070
            java.lang.String r3 = "TPlaylist"
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: all -> 0x006e, Exception -> 0x0070
            if (r1 == 0) goto L_0x0062
            int r11 = r1.getCount()     // Catch: all -> 0x006e, Exception -> 0x0070
            if (r11 <= 0) goto L_0x0062
            r11 = 1
            if (r1 == 0) goto L_0x005f
            boolean r12 = r1.isClosed()     // Catch: all -> 0x008d
            if (r12 != 0) goto L_0x005f
            r1.close()     // Catch: all -> 0x008d
        L_0x005f:
            monitor-exit(r0)     // Catch: all -> 0x008d
            monitor-exit(r10)
            return r11
        L_0x0062:
            if (r1 == 0) goto L_0x007d
            boolean r11 = r1.isClosed()     // Catch: all -> 0x008d
            if (r11 != 0) goto L_0x007d
        L_0x006a:
            r1.close()     // Catch: all -> 0x008d
            goto L_0x007d
        L_0x006e:
            r11 = move-exception
            goto L_0x0081
        L_0x0070:
            r11 = move-exception
            r11.printStackTrace()     // Catch: all -> 0x006e
            if (r1 == 0) goto L_0x007d
            boolean r11 = r1.isClosed()     // Catch: all -> 0x008d
            if (r11 != 0) goto L_0x007d
            goto L_0x006a
        L_0x007d:
            monitor-exit(r0)     // Catch: all -> 0x008d
            r11 = 0
            monitor-exit(r10)
            return r11
        L_0x0081:
            if (r1 == 0) goto L_0x008c
            boolean r12 = r1.isClosed()     // Catch: all -> 0x008d
            if (r12 != 0) goto L_0x008c
            r1.close()     // Catch: all -> 0x008d
        L_0x008c:
            throw r11     // Catch: all -> 0x008d
        L_0x008d:
            r11 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x008d
            throw r11     // Catch: all -> 0x0090
        L_0x0090:
            r11 = move-exception
            monitor-exit(r10)
            goto L_0x0094
        L_0x0093:
            throw r11
        L_0x0094:
            goto L_0x0093
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.e.b.c(int, int, int):boolean");
    }

    public final synchronized boolean d(int i2, int i3) {
        if (i3 == 0) {
            return false;
        }
        synchronized (f7810d) {
            SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
            try {
                writableDatabase.delete("TPlaylist", "PlId=" + i2 + " AND Id" + LoginConstants.EQUAL + i3, null);
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        }
        return true;
    }

    private synchronized boolean a(int i2, int i3, Video video) {
        Throwable th;
        Exception e2;
        if (video == null) {
            return false;
        }
        synchronized (f7810d) {
            SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
            Cursor cursor = null;
            try {
                try {
                    Cursor query = writableDatabase.query("TFavoriteVideo", null, "PlId=" + i2 + " AND Uid" + LoginConstants.EQUAL + i3 + " AND Id" + LoginConstants.EQUAL + video.f3577a, null, null, null, null);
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
                    ContentValues a2 = a(video);
                    a2.put("PlId", Integer.valueOf(i2));
                    a2.put("Uid", Integer.valueOf(i3));
                    if (writableDatabase.insert("TFavoriteVideo", null, a2) == -1) {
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

    public final synchronized boolean b(int i2) {
        return a(q.k().c(), i2);
    }

    public final synchronized boolean b(int i2, r rVar) {
        return a(1, i2, rVar);
    }

    public final synchronized boolean d() {
        return a(2);
    }

    public final synchronized boolean b(int i2, int i3) {
        return a(1, i2, i3);
    }

    public final synchronized boolean d(int i2) {
        return c(3, 0, i2);
    }

    private synchronized boolean b(r rVar) {
        return a(3, 0, rVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.duoduo.data.model.t] */
    /* JADX WARN: Type inference failed for: r13v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v6 */
    public final synchronized h d(t tVar) {
        Throwable th;
        Cursor cursor;
        Exception e2;
        if (tVar.f3709a == 0) {
            return null;
        }
        synchronized (f7810d) {
            try {
                try {
                    cursor = f7808b.getReadableDatabase().query("TDownload", null, e((t) tVar), null, null, null, null);
                    if (cursor != null) {
                        try {
                            if (cursor.getCount() >= 1) {
                                h a2 = cursor.moveToNext() ? a(cursor) : null;
                                cursor.close();
                                if (cursor != null && !cursor.isClosed()) {
                                    cursor.close();
                                }
                                return a2;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            e2.printStackTrace();
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            return null;
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return null;
                } catch (Exception e4) {
                    e2 = e4;
                    cursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    tVar = 0;
                    if (tVar != 0 && !tVar.isClosed()) {
                        tVar.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final synchronized boolean b(t tVar) {
        if (tVar.f3709a == 0) {
            return false;
        }
        synchronized (f7810d) {
            SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
            writableDatabase.beginTransaction();
            try {
                writableDatabase.delete("TDownload", e(tVar), null);
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Exception e2) {
                e2.printStackTrace();
                writableDatabase.endTransaction();
                return false;
            }
        }
        return true;
    }

    public final synchronized boolean c(int i2, int i3) {
        return b(10, i2, i3);
    }

    public final synchronized boolean c(int i2) {
        return d(2, i2);
    }

    public final synchronized boolean c(t tVar) {
        return a(i(tVar.f3709a, tVar.f3710b));
    }

    public final synchronized boolean c() {
        synchronized (f7810d) {
            SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
            writableDatabase.beginTransaction();
            try {
                writableDatabase.delete("TDownload", null, null);
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            } finally {
                writableDatabase.endTransaction();
            }
        }
        return true;
    }

    private static String e(t tVar) {
        return i(tVar.f3709a, tVar.f3710b);
    }

    public final synchronized boolean a(int i2, int i3, int i4) {
        if (i4 == 0) {
            return false;
        }
        synchronized (f7810d) {
            SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
            try {
                writableDatabase.delete("TPlaylist", "PlId=" + i2 + " AND Uid" + LoginConstants.EQUAL + i3 + " AND Id" + LoginConstants.EQUAL + i4, null);
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        }
        return true;
    }

    public final synchronized boolean b(h hVar) {
        if (hVar != null) {
            if (hVar.f3631a.f3687a != 0) {
                if (hVar.f3641k == d.COMPLETED && hVar.f3640j != f.Cache) {
                    b(hVar.e());
                }
                return a(hVar.a(), c(hVar));
            }
        }
        return false;
    }

    private long c(Cursor cursor, String str) {
        if (cursor == null) {
            return 0L;
        }
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1) {
            return -1L;
        }
        return cursor.getLong(columnIndex);
    }

    public final synchronized void b(List<h> list) {
        synchronized (f7810d) {
            SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
            StringBuilder sb = new StringBuilder("Id=");
            writableDatabase.beginTransaction();
            try {
                try {
                    for (h hVar : list) {
                        ContentValues c2 = c(hVar);
                        sb.append(hVar.f3631a.f3687a);
                        writableDatabase.update("TDownload", c2, sb.toString(), null);
                    }
                    writableDatabase.setTransactionSuccessful();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } finally {
                writableDatabase.endTransaction();
            }
        }
    }

    private Video c(Cursor cursor) {
        Video video = new Video();
        a(cursor, video);
        return video;
    }

    private static String d(Cursor cursor, String str) {
        if (cursor == null) {
            return "";
        }
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1) {
            return null;
        }
        return cursor.getString(columnIndex);
    }

    private ContentValues c(h hVar) {
        ContentValues contentValues = new ContentValues();
        a(contentValues, hVar.f3631a);
        long j2 = hVar.f3635e;
        long j3 = hVar.f3632b;
        if (j2 >= j3) {
            contentValues.put("DLLength", Long.valueOf(j3));
        } else {
            contentValues.put("DLLength", Long.valueOf(j2));
        }
        contentValues.put("Size", Long.valueOf(hVar.f3632b));
        contentValues.put("Format", hVar.f3634d);
        contentValues.put("DLPath", hVar.f3637g);
        contentValues.put("CachePath", hVar.f3638h);
        contentValues.put("DLStatus", Integer.valueOf(hVar.f3641k.ordinal()));
        contentValues.put("DLType", Long.valueOf(hVar.f3640j.b()));
        contentValues.put("DLQuality", Integer.valueOf(hVar.n));
        contentValues.put("DLUrl", hVar.f3639i);
        if (contentValues.containsKey("FilePath")) {
            contentValues.remove("FilePath");
        }
        return contentValues;
    }

    public final synchronized boolean a(int i2, int i3) {
        if (i3 == 0) {
            return false;
        }
        synchronized (f7810d) {
            SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
            try {
                writableDatabase.delete("TConcernList", "Uid=" + i2 + " AND UserId" + LoginConstants.EQUAL + i3, null);
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        }
        return true;
    }

    public final synchronized boolean a(int i2) {
        synchronized (f7810d) {
            SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
            try {
                writableDatabase.delete("TPlaylist", "PlId=" + i2, null);
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        }
        return true;
    }

    private int b(Cursor cursor, String str) {
        if (cursor == null) {
            return 0;
        }
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1) {
            return -1;
        }
        return cursor.getInt(columnIndex);
    }

    private r b(Cursor cursor) {
        r rVar = new r();
        a(cursor, rVar);
        return rVar;
    }

    private ContentValues b(j jVar) {
        ContentValues contentValues = new ContentValues();
        a(contentValues, jVar);
        contentValues.put("PlId", (Integer) 2);
        contentValues.put("Uid", (Integer) 0);
        contentValues.put("AccessTime", Integer.valueOf(j()));
        return contentValues;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [int] */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v5 */
    public final synchronized List<r> a(int i2, String str) {
        Throwable th;
        Exception e2;
        Cursor cursor;
        synchronized (f7810d) {
            try {
                try {
                    cursor = f7808b.getReadableDatabase().query("TPlaylist", null, "PlId=" + ((int) i2), null, null, null, str);
                    if (cursor != null) {
                        try {
                            if (cursor.getCount() >= 1) {
                                ArrayList arrayList = new ArrayList();
                                while (cursor.moveToNext()) {
                                    arrayList.add(b(cursor));
                                }
                                if (cursor != null && !cursor.isClosed()) {
                                    cursor.close();
                                }
                                return arrayList;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            e2.printStackTrace();
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            return null;
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (i2 != 0 && !i2.isClosed()) {
                        i2.close();
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e2 = e4;
                cursor = null;
            } catch (Throwable th3) {
                th = th3;
                i2 = 0;
                if (i2 != 0) {
                    i2.close();
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized List<r> a(int i2, int i3, String str) {
        Throwable th;
        Exception e2;
        Cursor cursor;
        synchronized (f7810d) {
            Cursor cursor2 = null;
            try {
                try {
                    cursor = f7808b.getReadableDatabase().query("TPlaylist", null, "PlId=" + i2 + " AND Uid" + LoginConstants.EQUAL + i3, null, null, null, str);
                    if (cursor != null) {
                        try {
                            if (cursor.getCount() >= 1) {
                                ArrayList arrayList = new ArrayList();
                                while (cursor.moveToNext()) {
                                    arrayList.add(b(cursor));
                                }
                                if (cursor != null && !cursor.isClosed()) {
                                    cursor.close();
                                }
                                return arrayList;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            e2.printStackTrace();
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            return null;
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = i2;
                    if (cursor2 != null && !cursor2.isClosed()) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e2 = e4;
                cursor = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized List<r> a(int i2, int i3, String str, String str2) {
        Throwable th;
        Exception e2;
        Cursor cursor;
        synchronized (f7810d) {
            Cursor cursor2 = null;
            try {
                try {
                    cursor = f7808b.getReadableDatabase().query("TConcernList", null, "Uid=" + i2 + " AND Id<" + i3, null, null, null, str, str2);
                    if (cursor != null) {
                        try {
                            if (cursor.getCount() >= 1) {
                                ArrayList arrayList = new ArrayList();
                                while (cursor.moveToNext()) {
                                    arrayList.add(b(cursor));
                                }
                                if (cursor != null && !cursor.isClosed()) {
                                    cursor.close();
                                }
                                return arrayList;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            e2.printStackTrace();
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            return null;
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = i2;
                    if (cursor2 != null && !cursor2.isClosed()) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e2 = e4;
                cursor = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        }
    }

    public final synchronized boolean a(int i2, r rVar) {
        return c(i2, rVar);
    }

    public final synchronized void a() {
        g();
    }

    public final synchronized boolean a(int i2, Video video) {
        return a(10, i2, video);
    }

    public synchronized boolean a(j jVar) {
        boolean z = false;
        if (jVar == null) {
            return false;
        }
        synchronized (f7810d) {
            SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
            try {
                Cursor query = writableDatabase.query("TPlaylist", null, "PlId=2 AND Id=" + jVar.f3687a, null, null, null, null);
                if (query != null && query.getCount() >= 1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("AccessTime", Integer.valueOf(j()));
                    contentValues.put("FilePath", jVar.F);
                    writableDatabase.update("TPlaylist", contentValues, "PlId=2 AND Id=" + jVar.f3687a, null);
                    query.close();
                    h();
                    return true;
                }
                long insert = writableDatabase.insert("TPlaylist", null, b(jVar));
                a.b(f7807a, "insert result: " + insert);
                if (query != null) {
                    query.close();
                }
                if (insert != -1) {
                    z = true;
                }
                return z;
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        }
    }

    public final synchronized boolean a(t tVar) {
        return a(3, 0, tVar.f3709a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
        if (r1.isClosed() == false) goto L_0x0036;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized boolean a(java.lang.String r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            java.lang.Object r0 = d.e.b.e.b.f7810d     // Catch: all -> 0x005c
            monitor-enter(r0)     // Catch: all -> 0x005c
            d.e.b.e.a r1 = d.e.b.e.b.f7808b     // Catch: all -> 0x0059
            android.database.sqlite.SQLiteDatabase r2 = r1.getReadableDatabase()     // Catch: all -> 0x0059
            r1 = 0
            java.lang.String r3 = "TDownload"
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r5 = r11
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: all -> 0x003a, Exception -> 0x003c
            if (r1 == 0) goto L_0x002e
            int r11 = r1.getCount()     // Catch: all -> 0x003a, Exception -> 0x003c
            if (r11 <= 0) goto L_0x002e
            r11 = 1
            if (r1 == 0) goto L_0x002b
            boolean r2 = r1.isClosed()     // Catch: all -> 0x0059
            if (r2 != 0) goto L_0x002b
            r1.close()     // Catch: all -> 0x0059
        L_0x002b:
            monitor-exit(r0)     // Catch: all -> 0x0059
            monitor-exit(r10)
            return r11
        L_0x002e:
            if (r1 == 0) goto L_0x0049
            boolean r11 = r1.isClosed()     // Catch: all -> 0x0059
            if (r11 != 0) goto L_0x0049
        L_0x0036:
            r1.close()     // Catch: all -> 0x0059
            goto L_0x0049
        L_0x003a:
            r11 = move-exception
            goto L_0x004d
        L_0x003c:
            r11 = move-exception
            r11.printStackTrace()     // Catch: all -> 0x003a
            if (r1 == 0) goto L_0x0049
            boolean r11 = r1.isClosed()     // Catch: all -> 0x0059
            if (r11 != 0) goto L_0x0049
            goto L_0x0036
        L_0x0049:
            monitor-exit(r0)     // Catch: all -> 0x0059
            r11 = 0
            monitor-exit(r10)
            return r11
        L_0x004d:
            if (r1 == 0) goto L_0x0058
            boolean r2 = r1.isClosed()     // Catch: all -> 0x0059
            if (r2 != 0) goto L_0x0058
            r1.close()     // Catch: all -> 0x0059
        L_0x0058:
            throw r11     // Catch: all -> 0x0059
        L_0x0059:
            r11 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x0059
            throw r11     // Catch: all -> 0x005c
        L_0x005c:
            r11 = move-exception
            monitor-exit(r10)
            goto L_0x0060
        L_0x005f:
            throw r11
        L_0x0060:
            goto L_0x005f
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.e.b.a(java.lang.String):boolean");
    }

    public final synchronized boolean a(h hVar) {
        Throwable th;
        Cursor cursor;
        Exception e2;
        if (hVar == null) {
            return false;
        }
        synchronized (f7810d) {
            SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
            Cursor cursor2 = null;
            try {
                try {
                    cursor = writableDatabase.query("TDownload", null, e(hVar.a()), null, null, null, null);
                    if (cursor != null) {
                        try {
                            if (cursor.getCount() > 0) {
                                cursor.close();
                                if (cursor != null && !cursor.isClosed()) {
                                    cursor.close();
                                }
                                return true;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            cursor2 = cursor;
                            e2.printStackTrace();
                            if (cursor2 != null && !cursor2.isClosed()) {
                                cursor2.close();
                            }
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    ContentValues c2 = c(hVar);
                    a.b(f7807a, "insertDownload start: ");
                    long currentTimeMillis = System.currentTimeMillis();
                    writableDatabase.insert("TDownload", null, c2);
                    a.b(f7807a, "insertDownload time cost: " + (System.currentTimeMillis() - currentTimeMillis));
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return true;
                } catch (Throwable th3) {
                    th = th3;
                    cursor = null;
                }
            } catch (Exception e4) {
                e2 = e4;
            }
        }
    }

    public final synchronized boolean a(List<h> list) {
        if (list != null) {
            if (list.size() > 0) {
                synchronized (f7810d) {
                    SQLiteDatabase writableDatabase = f7808b.getWritableDatabase();
                    HashSet<Integer> a2 = a(writableDatabase, (String) null);
                    writableDatabase.beginTransaction();
                    try {
                        for (h hVar : list) {
                            if (!a2.contains(Integer.valueOf(hVar.f3631a.f3687a))) {
                                writableDatabase.insert("TDownload", null, c(hVar));
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return false;
                    } finally {
                        writableDatabase.endTransaction();
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
        if (r1.isClosed() == false) goto L_0x0043;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
        if (r1.isClosed() == false) goto L_0x0043;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
        r1.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.HashSet<java.lang.Integer> a(android.database.sqlite.SQLiteDatabase r11, java.lang.String r12) {
        /*
            r10 = this;
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1 = 0
            java.lang.String r3 = "TDownload"
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r11
            r5 = r12
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: all -> 0x0035, Exception -> 0x0037
            if (r1 == 0) goto L_0x002c
        L_0x0015:
            boolean r11 = r1.moveToNext()     // Catch: all -> 0x0035, Exception -> 0x0037
            if (r11 == 0) goto L_0x0029
            java.lang.String r11 = "Id"
            int r11 = r10.b(r1, r11)     // Catch: all -> 0x0035, Exception -> 0x0037
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: all -> 0x0035, Exception -> 0x0037
            r0.add(r11)     // Catch: all -> 0x0035, Exception -> 0x0037
            goto L_0x0015
        L_0x0029:
            r1.close()     // Catch: all -> 0x0035, Exception -> 0x0037
        L_0x002c:
            if (r1 == 0) goto L_0x0046
            boolean r11 = r1.isClosed()
            if (r11 != 0) goto L_0x0046
            goto L_0x0043
        L_0x0035:
            r11 = move-exception
            goto L_0x0047
        L_0x0037:
            r11 = move-exception
            r11.printStackTrace()     // Catch: all -> 0x0035
            if (r1 == 0) goto L_0x0046
            boolean r11 = r1.isClosed()
            if (r11 != 0) goto L_0x0046
        L_0x0043:
            r1.close()
        L_0x0046:
            return r0
        L_0x0047:
            if (r1 == 0) goto L_0x0052
            boolean r12 = r1.isClosed()
            if (r12 != 0) goto L_0x0052
            r1.close()
        L_0x0052:
            goto L_0x0054
        L_0x0053:
            throw r11
        L_0x0054:
            goto L_0x0053
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.e.b.a(android.database.sqlite.SQLiteDatabase, java.lang.String):java.util.HashSet");
    }

    private synchronized boolean a(t tVar, ContentValues contentValues) {
        if (tVar != null) {
            if (!(tVar.f3709a == 0 || contentValues == null)) {
                synchronized (f7810d) {
                    try {
                        f7808b.getWritableDatabase().update("TDownload", contentValues, e(tVar), null);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean a(t tVar, long j2) {
        if (tVar != null) {
            if (tVar.f3709a != 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("Size", Long.valueOf(j2));
                return a(tVar, contentValues);
            }
        }
        return false;
    }

    private double a(Cursor cursor, String str) {
        if (cursor == null) {
            return 0.0d;
        }
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1) {
            return -1.0d;
        }
        return cursor.getDouble(columnIndex);
    }

    private void a(Cursor cursor, r rVar) {
        rVar.f3687a = b(cursor, "Id");
        rVar.f3688b = d(cursor, c.NAME);
        rVar.f3689c = d(cursor, "Artist");
        rVar.f3691e = d(cursor, "User");
        rVar.q = d(cursor, "Path");
        rVar.f3696j = c(cursor, "Size");
        rVar.p = b(cursor, "Bitrate");
        rVar.f3695i = b(cursor, "Duration");
        rVar.F = d(cursor, "FilePath");
        rVar.f3690d = b(cursor, "UserId");
        rVar.f3692f = d(cursor, "UserIcon");
        rVar.r = d(cursor, "Cover");
    }

    private void a(Cursor cursor, Video video) {
        video.f3577a = b(cursor, "Id");
        video.f3586j = a(cursor, "Aspect");
        video.f3587k = d(cursor, "Color");
        video.o = b(cursor, o0.EVENT_COMMENT);
        video.r = d(cursor, "Cover");
        video.m = b(cursor, g.UMENGEVENT_DOWNLOAD);
        video.f3582f = b(cursor, "Duration");
        video.n = b(cursor, "Favorite");
        video.f3585i = b(cursor, "Height");
        video.l = b(cursor, "Hot");
        video.f3578b = d(cursor, c.NAME);
        video.q = d(cursor, "Path");
        video.p = b(cursor, "Share");
        video.f3583g = c(cursor, "Size");
        video.f3580d = d(cursor, "User");
        video.f3581e = d(cursor, "UserIcon");
        video.f3579c = b(cursor, "UserId");
        video.f3584h = b(cursor, "Width");
    }

    private ContentValues a(r rVar) {
        ContentValues contentValues = new ContentValues();
        a(contentValues, rVar);
        return contentValues;
    }

    private ContentValues a(ContentValues contentValues, r rVar) {
        contentValues.put("Id", Integer.valueOf(rVar.f3687a));
        contentValues.put(c.NAME, rVar.f3688b);
        contentValues.put("Artist", rVar.f3689c);
        contentValues.put("User", rVar.f3691e);
        contentValues.put("Path", rVar.q);
        contentValues.put("Size", Long.valueOf(rVar.f3696j));
        contentValues.put("Bitrate", Integer.valueOf(rVar.p));
        contentValues.put("Duration", Integer.valueOf(rVar.f3695i));
        contentValues.put("FilePath", rVar.F);
        contentValues.put("UserId", Integer.valueOf(rVar.f3690d));
        contentValues.put("UserIcon", rVar.f3692f);
        contentValues.put("Cover", rVar.r);
        return contentValues;
    }

    private ContentValues a(ContentValues contentValues, Video video) {
        contentValues.put("Id", Integer.valueOf(video.f3577a));
        contentValues.put("Aspect", Double.valueOf(video.f3586j));
        contentValues.put("Color", video.f3587k);
        contentValues.put(o0.EVENT_COMMENT, Integer.valueOf(video.o));
        contentValues.put("Cover", video.r);
        contentValues.put(g.UMENGEVENT_DOWNLOAD, Integer.valueOf(video.m));
        contentValues.put("Duration", Integer.valueOf(video.f3582f));
        contentValues.put("Favorite", Integer.valueOf(video.n));
        contentValues.put("Height", Integer.valueOf(video.f3585i));
        contentValues.put("Hot", Integer.valueOf(video.l));
        contentValues.put(c.NAME, video.f3578b);
        contentValues.put("Path", video.q);
        contentValues.put("Share", Integer.valueOf(video.p));
        contentValues.put("Size", Long.valueOf(video.f3583g));
        contentValues.put("User", video.f3580d);
        contentValues.put("UserIcon", video.f3581e);
        contentValues.put("UserId", Integer.valueOf(video.f3579c));
        contentValues.put("Width", Integer.valueOf(video.f3584h));
        return contentValues;
    }

    private ContentValues a(Video video) {
        ContentValues contentValues = new ContentValues();
        a(contentValues, video);
        return contentValues;
    }

    private h a(Cursor cursor) {
        h hVar = new h();
        hVar.f3631a = b(cursor);
        if (b(cursor, "DLStatus") == d.COMPLETED.ordinal()) {
            hVar.f3641k = d.COMPLETED;
        } else {
            hVar.f3641k = d.PAUSE;
        }
        hVar.f3635e = b(cursor, "DLLength");
        hVar.f3632b = b(cursor, "Size");
        hVar.f3634d = d(cursor, "Format");
        hVar.f3637g = d(cursor, "DLPath");
        hVar.f3638h = d(cursor, "CachePath");
        if (b(cursor, "DLType") == 0) {
            hVar.f3640j = f.Download;
        } else {
            hVar.f3640j = f.a(b(cursor, "DLType"));
        }
        hVar.n = b(cursor, "DLQuality");
        hVar.f3639i = d(cursor, "DLUrl");
        return hVar;
    }
}
