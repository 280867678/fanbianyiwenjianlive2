package com.one.cucumber.p281db;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.Keep;
import android.text.TextUtils;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.Serializable;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@SuppressLint({"LogNotTimber"})
/* renamed from: com.one.cucumber.db.DataDB */
/* loaded from: classes4.dex */
public class DataDB extends SQLiteOpenHelper {

    /* renamed from: a */
    public static final String f29441a = "tag_bv";

    /* renamed from: b */
    public static final String f29442b = "airborne";

    /* renamed from: c */
    private static final String f29443c = "DataDB";

    /* renamed from: d */
    private static DataDB f29444d = null;

    /* renamed from: e */
    private static final String f29445e = "hg_cache.db";

    /* renamed from: f */
    private static final int f29446f = 1;

    /* renamed from: g */
    private static final String f29447g = "cache";

    /* renamed from: h */
    private static final String f29448h = "_id";

    /* renamed from: i */
    private static final String f29449i = "gp";

    /* renamed from: j */
    private static final String f29450j = "tag";

    /* renamed from: k */
    private static final String f29451k = "data";

    /* renamed from: l */
    private static final String f29452l = "time";

    /* renamed from: m */
    private AtomicInteger f29453m = new AtomicInteger(0);

    /* renamed from: a */
    public static DataDB m41330a() {
        if (f29444d == null) {
            synchronized (DataDB.class) {
                if (f29444d == null) {
                    f29444d = new DataDB(BaseApplication.application().getApplicationContext());
                }
            }
        }
        return f29444d;
    }

    private DataDB(@AbstractC0209ag Context context) {
        super(context, f29445e, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        String format = String.format(Locale.ENGLISH, "CREATE TABLE IF NOT EXISTS %s (%s TEXT PRIMARY KEY, %s TEXT, %s TEXT, %s TEXT, %s LONG)", f29447g, "_id", f29449i, "tag", "data", "time");
        sQLiteDatabase.execSQL(format);
        C10624ag.m36657b(f29443c, "[onCreate] " + format);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        C10624ag.m36657b(f29443c, "[onUpgrade] oldVersion: " + i + "  newVersion: " + i2);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS cache");
        onCreate(sQLiteDatabase);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a1  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m41322a(java.util.List<com.one.cucumber.p281db.DataDB.Data> r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L94
            boolean r1 = r9.isEmpty()
            if (r1 != 0) goto L94
            android.database.sqlite.SQLiteDatabase r1 = r8.getWritableDatabase()
            r1.beginTransaction()
            java.util.Iterator r2 = r9.iterator()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
        L14:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            if (r3 == 0) goto L75
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            com.one.cucumber.db.DataDB$Data r3 = (com.one.cucumber.p281db.DataDB.Data) r3     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            r4.<init>()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            java.lang.String r5 = "_id"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            r6.<init>()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            java.lang.String r7 = com.one.cucumber.p281db.DataDB.Data.access$000(r3)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            r6.append(r7)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            java.lang.String r7 = "-"
            r6.append(r7)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            java.lang.String r7 = com.one.cucumber.p281db.DataDB.Data.access$100(r3)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            r6.append(r7)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            java.lang.String r5 = "gp"
            java.lang.String r6 = com.one.cucumber.p281db.DataDB.Data.access$000(r3)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            java.lang.String r5 = "tag"
            java.lang.String r6 = com.one.cucumber.p281db.DataDB.Data.access$100(r3)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            java.lang.String r5 = "data"
            java.lang.String r3 = com.one.cucumber.p281db.DataDB.Data.access$200(r3)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            r4.put(r5, r3)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            java.lang.String r3 = "time"
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            r4.put(r3, r5)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            java.lang.String r3 = "cache"
            r5 = 0
            r1.replace(r3, r5, r4)     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            goto L14
        L75:
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L82
            r2 = 1
            r1.endTransaction()
            r8.close()
            goto L95
        L80:
            r9 = move-exception
            goto L8d
        L82:
            r2 = move-exception
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L80
            r1.endTransaction()
            r8.close()
            goto L94
        L8d:
            r1.endTransaction()
            r8.close()
            throw r9
        L94:
            r2 = 0
        L95:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "[insertOrReplace] size: "
            r1.append(r3)
            if (r9 == 0) goto La5
            int r0 = r9.size()
        La5:
            r1.append(r0)
            java.lang.String r9 = ", success: "
            r1.append(r9)
            r1.append(r2)
            java.lang.String r9 = r1.toString()
            java.lang.String r0 = "DataDB"
            com.one.cucumber.utils.C10624ag.m36657b(r0, r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.p281db.DataDB.m41322a(java.util.List):boolean");
    }

    /* renamed from: a */
    public boolean m41328a(String str, String str2) {
        return m41327a(m41315d(), str, str2);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public boolean m41327a(@AbstractC0208af String str, @AbstractC0208af String str2, @AbstractC0208af String str3) {
        boolean z = false;
        try {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_id", str + C16737c.f52603s + str2);
                contentValues.put(f29449i, str);
                contentValues.put("tag", str2);
                contentValues.put("data", str3);
                contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
                if (getWritableDatabase().replace(f29447g, null, contentValues) != -1) {
                    z = true;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            close();
            C10624ag.m36657b(f29443c, "[insertOrReplace] group: " + str + ", tag: " + str2 + ", data: " + str3);
            return z;
        } catch (Throwable th) {
            close();
            throw th;
        }
    }

    /* renamed from: b */
    public Data m41319b(@AbstractC0208af String str, String str2) {
        return m41325a(m41315d(), str, false, str2);
    }

    /* renamed from: a */
    public Data m41323a(@AbstractC0208af String str, boolean z, String str2) {
        return m41325a(m41315d(), str, z, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0082, code lost:
        if (r19 == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0085, code lost:
        com.one.cucumber.utils.C10624ag.m36657b(com.one.cucumber.p281db.DataDB.f29443c, "[getCache] group: " + r17 + ", tag: " + r18 + ", data: " + r5 + ", default: " + r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ba, code lost:
        return new com.one.cucumber.p281db.DataDB.Data(r17, r18, r5);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.one.cucumber.p281db.DataDB.Data m41325a(@android.support.annotation.AbstractC0208af java.lang.String r17, @android.support.annotation.AbstractC0208af java.lang.String r18, boolean r19, java.lang.String r20) {
        /*
            r16 = this;
            r1 = r17
            r2 = r18
            java.lang.String r0 = "data"
            r3 = 0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            r4.<init>()     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            r4.append(r1)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            java.lang.String r5 = "-"
            r4.append(r5)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            r4.append(r2)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            android.database.sqlite.SQLiteDatabase r13 = r16.getWritableDatabase()     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            java.lang.String r6 = "cache"
            java.lang.String r5 = "_id"
            java.lang.String[] r7 = new java.lang.String[]{r5, r0}     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            java.lang.String r8 = "_id=?"
            r14 = 1
            java.lang.String[] r9 = new java.lang.String[r14]     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            r15 = 0
            r9[r15] = r4     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            r10 = 0
            r11 = 0
            r12 = 0
            r5 = r13
            android.database.Cursor r3 = r5.query(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            int r5 = r3.getCount()     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            if (r5 <= 0) goto L68
            r3.moveToFirst()     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            int r0 = r3.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            java.lang.String r5 = r3.getString(r0)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L77
            android.content.ContentValues r0 = new android.content.ContentValues     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L75
            r0.<init>()     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L75
            java.lang.String r6 = "time"
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L75
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L75
            r0.put(r6, r7)     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L75
            java.lang.String r6 = "cache"
            java.lang.String r7 = "_id=?"
            java.lang.String[] r8 = new java.lang.String[r14]     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L75
            r8[r15] = r4     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L75
            r13.update(r6, r0, r7, r8)     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L75
            goto L6a
        L66:
            r0 = move-exception
            goto L7a
        L68:
            r5 = r20
        L6a:
            if (r3 == 0) goto L6f
            r3.close()
        L6f:
            if (r19 != 0) goto L85
        L71:
            r16.close()
            goto L85
        L75:
            r0 = move-exception
            goto Lbb
        L77:
            r0 = move-exception
            r5 = r20
        L7a:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L75
            if (r3 == 0) goto L82
            r3.close()
        L82:
            if (r19 != 0) goto L85
            goto L71
        L85:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "[getCache] group: "
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = ", tag: "
            r0.append(r3)
            r0.append(r2)
            java.lang.String r3 = ", data: "
            r0.append(r3)
            r0.append(r5)
            java.lang.String r3 = ", default: "
            r0.append(r3)
            r3 = r20
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "DataDB"
            com.one.cucumber.utils.C10624ag.m36657b(r3, r0)
            com.one.cucumber.db.DataDB$Data r0 = new com.one.cucumber.db.DataDB$Data
            r0.<init>(r1, r2, r5)
            return r0
        Lbb:
            if (r3 == 0) goto Lc0
            r3.close()
        Lc0:
            if (r19 != 0) goto Lc5
            r16.close()
        Lc5:
            goto Lc7
        Lc6:
            throw r0
        Lc7:
            goto Lc6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.p281db.DataDB.m41325a(java.lang.String, java.lang.String, boolean, java.lang.String):com.one.cucumber.db.DataDB$Data");
    }

    @AbstractC0208af
    /* renamed from: a */
    public String m41329a(@AbstractC0208af String str) {
        return m41326a(m41315d(), str, false);
    }

    @AbstractC0208af
    /* renamed from: a */
    public String m41324a(@AbstractC0208af String str, boolean z) {
        return m41326a(m41315d(), str, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x006d, code lost:
        close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
        if (r21 == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
        com.one.cucumber.utils.C10624ag.m36657b(com.one.cucumber.p281db.DataDB.f29443c, "[queryCacheData] group: " + r19 + ", tag: " + r20 + ", as transaction: " + r21 + ", data: " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b7, code lost:
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x006b, code lost:
        if (r21 == false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c2  */
    @android.support.annotation.AbstractC0208af
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m41326a(@android.support.annotation.AbstractC0208af java.lang.String r19, @android.support.annotation.AbstractC0208af java.lang.String r20, boolean r21) {
        /*
            r18 = this;
            r1 = r19
            r2 = r20
            r3 = r21
            java.lang.String r4 = ""
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7c
            r0.<init>()     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7c
            r0.append(r1)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7c
            java.lang.String r6 = "-"
            r0.append(r6)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7c
            r0.append(r2)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7c
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7c
            android.database.sqlite.SQLiteDatabase r14 = r18.getWritableDatabase()     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7c
            java.lang.String r7 = "cache"
            java.lang.String r6 = "data"
            java.lang.String[] r8 = new java.lang.String[]{r6}     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7c
            java.lang.String r9 = "_id=?"
            r15 = 1
            java.lang.String[] r10 = new java.lang.String[r15]     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7c
            r13 = 0
            r10[r13] = r0     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7c
            r11 = 0
            r12 = 0
            r16 = 0
            r6 = r14
            r5 = 0
            r13 = r16
            android.database.Cursor r6 = r6.query(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L78 java.lang.Exception -> L7c
            int r7 = r6.getCount()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
            if (r7 <= 0) goto L66
            r6.moveToFirst()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
            java.lang.String r4 = r6.getString(r5)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
            android.content.ContentValues r7 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
            r7.<init>()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
            java.lang.String r8 = "time"
            long r9 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
            java.lang.Long r9 = java.lang.Long.valueOf(r9)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
            r7.put(r8, r9)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
            java.lang.String r8 = "cache"
            java.lang.String r9 = "_id=?"
            java.lang.String[] r10 = new java.lang.String[r15]     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
            r10[r5] = r0     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
            r14.update(r8, r7, r9, r10)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L75
        L66:
            if (r6 == 0) goto L6b
            r6.close()
        L6b:
            if (r3 != 0) goto L89
        L6d:
            r18.close()
            goto L89
        L71:
            r0 = move-exception
            r17 = r6
            goto Lbb
        L75:
            r0 = move-exception
            r5 = r6
            goto L7e
        L78:
            r0 = move-exception
            r17 = 0
            goto Lbb
        L7c:
            r0 = move-exception
            r5 = 0
        L7e:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> Lb8
            if (r5 == 0) goto L86
            r5.close()
        L86:
            if (r3 != 0) goto L89
            goto L6d
        L89:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = "[queryCacheData] group: "
            r0.append(r5)
            r0.append(r1)
            java.lang.String r1 = ", tag: "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = ", as transaction: "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = ", data: "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "DataDB"
            com.one.cucumber.utils.C10624ag.m36657b(r1, r0)
            return r4
        Lb8:
            r0 = move-exception
            r17 = r5
        Lbb:
            if (r17 == 0) goto Lc0
            r17.close()
        Lc0:
            if (r3 != 0) goto Lc5
            r18.close()
        Lc5:
            goto Lc7
        Lc6:
            throw r0
        Lc7:
            goto Lc6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.p281db.DataDB.m41326a(java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: b */
    public boolean m41320b(@AbstractC0208af String str) {
        return m41316c(m41315d(), str);
    }

    /* renamed from: c */
    public boolean m41316c(@AbstractC0208af String str, @AbstractC0208af String str2) {
        boolean z = false;
        try {
            SQLiteDatabase readableDatabase = getReadableDatabase();
            int delete = readableDatabase.delete(f29447g, "_id=?", new String[]{str + C16737c.f52603s + str2});
            C10624ag.m36657b(f29443c, "[delete] group: " + str + ", tag: " + str2 + ", count: " + delete);
            if (delete > 0) {
                z = true;
            }
            return z;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            close();
        }
    }

    /* renamed from: c */
    public boolean m41317c(@AbstractC0208af String str) {
        boolean z = false;
        try {
            int delete = getWritableDatabase().delete(f29447g, "gp=?", new String[]{str});
            C10624ag.m36657b(f29443c, "[deleteAll] group: " + str + ", count: " + delete);
            if (delete > 0) {
                z = true;
            }
            return z;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            close();
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    public boolean m41321b() {
        try {
            try {
                int delete = getWritableDatabase().delete(f29447g, null, null);
                C10624ag.m36657b(f29443c, "[deleteAll] count: " + delete);
                close();
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                close();
                return false;
            }
        } catch (Throwable th) {
            close();
            throw th;
        }
    }

    /* renamed from: c */
    public void m41318c() {
        new Thread(new Runnable() { // from class: com.one.cucumber.db.-$$Lambda$DataDB$nck5w6UYKNQsfT_beyKZHCkDgnM
            @Override // java.lang.Runnable
            public final void run() {
                DataDB.this.m41314e();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m41314e() {
        try {
            try {
                int delete = getWritableDatabase().delete(f29447g, "time<=?", new String[]{String.valueOf(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(3L))});
                C10624ag.m36657b(f29443c, "[clear] count: " + delete);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            close();
        }
    }

    /* renamed from: d */
    private String m41315d() {
        return String.valueOf(C10633an.m36595a().m36557m());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        this.f29453m.incrementAndGet();
        return super.getWritableDatabase();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getReadableDatabase() {
        this.f29453m.incrementAndGet();
        return super.getReadableDatabase();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f29453m.get() > 0 && this.f29453m.decrementAndGet() == 0) {
            super.close();
        }
    }

    @Keep
    /* renamed from: com.one.cucumber.db.DataDB$Data */
    /* loaded from: classes4.dex */
    public static class Data implements Serializable {
        private String data;
        private String group;
        private String tag;

        public Data(String str, String str2, String str3) {
            this.group = str;
            this.tag = str2;
            this.data = str3;
        }

        public void setData(String str) {
            this.data = str;
        }

        public String getGroup() {
            return this.group;
        }

        public String getTag() {
            return this.tag;
        }

        public String getData() {
            return this.data;
        }

        public boolean isEmpty() {
            return TextUtils.isEmpty(this.data);
        }
    }
}
