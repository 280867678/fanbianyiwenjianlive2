package com.alipay.sdk.p209i;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.alipay.sdk.p203d.C1898b;
import com.alipay.sdk.p210j.C1920b;
import java.lang.ref.WeakReference;

/* renamed from: com.alipay.sdk.i.a */
/* loaded from: classes.dex */
public final class C1917a extends SQLiteOpenHelper {

    /* renamed from: a */
    private WeakReference<Context> f8294a;

    public C1917a(Context context) {
        super(context, "msp.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.f8294a = new WeakReference<>(context);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table if not exists tb_tid (name text primary key, tid text, key_tid text, dt datetime);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("drop table if exists tb_tid");
        onCreate(sQLiteDatabase);
    }

    /* renamed from: a */
    public final void m16394a(String str, String str2, String str3, String str4) {
        Throwable th;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2 = null;
        try {
            sQLiteDatabase = getWritableDatabase();
            try {
                if (m16397a(sQLiteDatabase, str, str2)) {
                    m16396a(sQLiteDatabase, str, str2, str3, str4);
                } else {
                    String a = C1898b.m16444a(1, str3, C1920b.m16383c(this.f8294a.get()));
                    String c = m16392c(str, str2);
                    sQLiteDatabase.execSQL("insert into tb_tid (name, tid, key_tid, dt) values (?, ?, ?, datetime('now', 'localtime'))", new Object[]{c, a, str4});
                    Cursor rawQuery = sQLiteDatabase.rawQuery("select name from tb_tid where tid!='' order by dt asc", null);
                    if (rawQuery.getCount() <= 14) {
                        rawQuery.close();
                    } else {
                        int count = rawQuery.getCount() - 14;
                        String[] strArr = new String[count];
                        if (rawQuery.moveToFirst()) {
                            int i = 0;
                            do {
                                strArr[i] = rawQuery.getString(0);
                                i++;
                                if (!rawQuery.moveToNext()) {
                                    break;
                                }
                            } while (count > i);
                        }
                        rawQuery.close();
                        for (int i2 = 0; i2 < count; i2++) {
                            if (!TextUtils.isEmpty(strArr[i2])) {
                                m16398a(sQLiteDatabase, strArr[i2]);
                            }
                        }
                    }
                }
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    sQLiteDatabase.close();
                }
            } catch (Exception unused) {
                sQLiteDatabase2 = sQLiteDatabase;
                if (sQLiteDatabase2 != null && sQLiteDatabase2.isOpen()) {
                    sQLiteDatabase2.close();
                }
            } catch (Throwable th2) {
                th = th2;
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    sQLiteDatabase.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        if (r2.isOpen() != false) goto L_0x002c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0059, code lost:
        if (r2.isOpen() != false) goto L_0x002c;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m16395a(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "select tid from tb_tid where name=?"
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r4.getReadableDatabase()     // Catch: all -> 0x0039, Exception -> 0x004c
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: all -> 0x0035, Exception -> 0x0037
            java.lang.String r5 = m16392c(r5, r6)     // Catch: all -> 0x0035, Exception -> 0x0037
            r6 = 0
            r3[r6] = r5     // Catch: all -> 0x0035, Exception -> 0x0037
            android.database.Cursor r5 = r2.rawQuery(r0, r3)     // Catch: all -> 0x0035, Exception -> 0x0037
            boolean r0 = r5.moveToFirst()     // Catch: all -> 0x0030, Exception -> 0x0033
            if (r0 == 0) goto L_0x001f
            java.lang.String r1 = r5.getString(r6)     // Catch: all -> 0x0030, Exception -> 0x0033
        L_0x001f:
            if (r5 == 0) goto L_0x0024
            r5.close()
        L_0x0024:
            if (r2 == 0) goto L_0x005c
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L_0x005c
        L_0x002c:
            r2.close()
            goto L_0x005c
        L_0x0030:
            r6 = move-exception
            r1 = r5
            goto L_0x003b
        L_0x0033:
            goto L_0x004e
        L_0x0035:
            r6 = move-exception
            goto L_0x003b
        L_0x0037:
            r5 = r1
            goto L_0x004e
        L_0x0039:
            r6 = move-exception
            r2 = r1
        L_0x003b:
            if (r1 == 0) goto L_0x0040
            r1.close()
        L_0x0040:
            if (r2 == 0) goto L_0x004b
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L_0x004b
            r2.close()
        L_0x004b:
            throw r6
        L_0x004c:
            r5 = r1
            r2 = r5
        L_0x004e:
            if (r5 == 0) goto L_0x0053
            r5.close()
        L_0x0053:
            if (r2 == 0) goto L_0x005c
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L_0x005c
            goto L_0x002c
        L_0x005c:
            boolean r5 = android.text.TextUtils.isEmpty(r1)
            if (r5 != 0) goto L_0x0073
            java.lang.ref.WeakReference<android.content.Context> r5 = r4.f8294a
            java.lang.Object r5 = r5.get()
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r5 = com.alipay.sdk.p210j.C1920b.m16383c(r5)
            r6 = 2
            java.lang.String r1 = com.alipay.sdk.p203d.C1898b.m16444a(r6, r1, r5)
        L_0x0073:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p209i.C1917a.m16395a(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        if (r2.isOpen() != false) goto L_0x002c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0059, code lost:
        if (r2.isOpen() != false) goto L_0x002c;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m16393b(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "select key_tid from tb_tid where name=?"
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r4.getReadableDatabase()     // Catch: all -> 0x0039, Exception -> 0x004c
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: all -> 0x0035, Exception -> 0x0037
            java.lang.String r5 = m16392c(r5, r6)     // Catch: all -> 0x0035, Exception -> 0x0037
            r6 = 0
            r3[r6] = r5     // Catch: all -> 0x0035, Exception -> 0x0037
            android.database.Cursor r5 = r2.rawQuery(r0, r3)     // Catch: all -> 0x0035, Exception -> 0x0037
            boolean r0 = r5.moveToFirst()     // Catch: all -> 0x0030, Exception -> 0x0033
            if (r0 == 0) goto L_0x001f
            java.lang.String r1 = r5.getString(r6)     // Catch: all -> 0x0030, Exception -> 0x0033
        L_0x001f:
            if (r5 == 0) goto L_0x0024
            r5.close()
        L_0x0024:
            if (r2 == 0) goto L_0x005c
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L_0x005c
        L_0x002c:
            r2.close()
            goto L_0x005c
        L_0x0030:
            r6 = move-exception
            r1 = r5
            goto L_0x003b
        L_0x0033:
            goto L_0x004e
        L_0x0035:
            r6 = move-exception
            goto L_0x003b
        L_0x0037:
            r5 = r1
            goto L_0x004e
        L_0x0039:
            r6 = move-exception
            r2 = r1
        L_0x003b:
            if (r1 == 0) goto L_0x0040
            r1.close()
        L_0x0040:
            if (r2 == 0) goto L_0x004b
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L_0x004b
            r2.close()
        L_0x004b:
            throw r6
        L_0x004c:
            r5 = r1
            r2 = r5
        L_0x004e:
            if (r5 == 0) goto L_0x0053
            r5.close()
        L_0x0053:
            if (r2 == 0) goto L_0x005c
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L_0x005c
            goto L_0x002c
        L_0x005c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p209i.C1917a.m16393b(java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private static boolean m16397a(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        int i;
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.rawQuery("select count(*) from tb_tid where name=?", new String[]{m16392c(str, str2)});
            i = cursor.moveToFirst() ? cursor.getInt(0) : 0;
            if (cursor != null) {
                cursor.close();
            }
        } catch (Exception unused) {
            if (cursor != null) {
                cursor.close();
            }
            i = 0;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return i > 0;
    }

    /* renamed from: c */
    static String m16392c(String str, String str2) {
        return str + str2;
    }

    /* renamed from: a */
    final void m16396a(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4) {
        sQLiteDatabase.execSQL("update tb_tid set tid=?, key_tid=?, dt=datetime('now', 'localtime') where name=?", new Object[]{C1898b.m16444a(1, str3, C1920b.m16383c(this.f8294a.get())), str4, m16392c(str, str2)});
    }

    /* renamed from: a */
    static void m16398a(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.delete("tb_tid", "name=?", new String[]{str});
        } catch (Exception unused) {
        }
    }
}
