package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.tencent.bugly.AbstractC3873a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.p */
/* loaded from: classes.dex */
public final class C3958p {

    /* renamed from: a */
    private static C3958p f18537a = null;

    /* renamed from: b */
    private static C3960q f18538b = null;

    /* renamed from: c */
    private static boolean f18539c = false;

    private C3958p(Context context, List<AbstractC3873a> list) {
        f18538b = new C3960q(context, list);
    }

    /* renamed from: a */
    public static synchronized C3958p m5930a(Context context, List<AbstractC3873a> list) {
        C3958p pVar;
        synchronized (C3958p.class) {
            if (f18537a == null) {
                f18537a = new C3958p(context, list);
            }
            pVar = f18537a;
        }
        return pVar;
    }

    /* renamed from: a */
    public static synchronized C3958p m5937a() {
        C3958p pVar;
        synchronized (C3958p.class) {
            pVar = f18537a;
        }
        return pVar;
    }

    /* renamed from: a */
    public final long m5920a(String str, ContentValues contentValues, AbstractC3957o oVar, boolean z) {
        return m5921a(str, contentValues, (AbstractC3957o) null);
    }

    /* renamed from: a */
    public final Cursor m5917a(String str, String[] strArr, String str2, String[] strArr2, AbstractC3957o oVar, boolean z) {
        return m5915a(false, str, strArr, str2, null, null, null, null, null, null);
    }

    /* renamed from: a */
    public final int m5918a(String str, String str2, String[] strArr, AbstractC3957o oVar, boolean z) {
        return m5919a(str, str2, (String[]) null, (AbstractC3957o) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
        if (r9 != null) goto L_0x002f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
        java.lang.Long.valueOf(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
        if (r9 != null) goto L_0x002f;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized long m5921a(java.lang.String r7, android.content.ContentValues r8, com.tencent.bugly.proguard.AbstractC3957o r9) {
        /*
            r6 = this;
            monitor-enter(r6)
            r0 = 0
            com.tencent.bugly.proguard.q r2 = com.tencent.bugly.proguard.C3958p.f18538b     // Catch: Throwable -> 0x0035
            android.database.sqlite.SQLiteDatabase r2 = r2.getWritableDatabase()     // Catch: Throwable -> 0x0035
            if (r2 == 0) goto L_0x002d
            if (r8 == 0) goto L_0x002d
            java.lang.String r3 = "_id"
            long r2 = r2.replace(r7, r3, r8)     // Catch: Throwable -> 0x0035
            r8 = 0
            r4 = 1
            int r5 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r5 < 0) goto L_0x0023
            java.lang.String r5 = "[Database] insert %s success."
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: Throwable -> 0x0035
            r4[r8] = r7     // Catch: Throwable -> 0x0035
            com.tencent.bugly.proguard.C3971x.m5866c(r5, r4)     // Catch: Throwable -> 0x0035
            goto L_0x002c
        L_0x0023:
            java.lang.String r5 = "[Database] replace %s error."
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: Throwable -> 0x0035
            r4[r8] = r7     // Catch: Throwable -> 0x0035
            com.tencent.bugly.proguard.C3971x.m5865d(r5, r4)     // Catch: Throwable -> 0x0035
        L_0x002c:
            r0 = r2
        L_0x002d:
            if (r9 == 0) goto L_0x0042
        L_0x002f:
            java.lang.Long.valueOf(r0)     // Catch: all -> 0x004a
            goto L_0x0042
        L_0x0033:
            r7 = move-exception
            goto L_0x0044
        L_0x0035:
            r7 = move-exception
            boolean r8 = com.tencent.bugly.proguard.C3971x.m5870a(r7)     // Catch: all -> 0x0033
            if (r8 != 0) goto L_0x003f
            r7.printStackTrace()     // Catch: all -> 0x0033
        L_0x003f:
            if (r9 == 0) goto L_0x0042
            goto L_0x002f
        L_0x0042:
            monitor-exit(r6)
            return r0
        L_0x0044:
            if (r9 == 0) goto L_0x0049
            java.lang.Long.valueOf(r0)     // Catch: all -> 0x004a
        L_0x0049:
            throw r7     // Catch: all -> 0x004a
        L_0x004a:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C3958p.m5921a(java.lang.String, android.content.ContentValues, com.tencent.bugly.proguard.o):long");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized Cursor m5915a(boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, AbstractC3957o oVar) {
        Cursor cursor;
        cursor = null;
        try {
            SQLiteDatabase writableDatabase = f18538b.getWritableDatabase();
            if (writableDatabase != null) {
                cursor = writableDatabase.query(z, str, strArr, str2, strArr2, str3, str4, str5, str6);
            }
        } catch (Throwable th) {
            try {
                if (!C3971x.m5870a(th)) {
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cursor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
        if (r6 != null) goto L_0x0010;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
        if (r6 != null) goto L_0x0010;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
        java.lang.Integer.valueOf(r0);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized int m5919a(java.lang.String r3, java.lang.String r4, java.lang.String[] r5, com.tencent.bugly.proguard.AbstractC3957o r6) {
        /*
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            com.tencent.bugly.proguard.q r1 = com.tencent.bugly.proguard.C3958p.f18538b     // Catch: Throwable -> 0x0016
            android.database.sqlite.SQLiteDatabase r1 = r1.getWritableDatabase()     // Catch: Throwable -> 0x0016
            if (r1 == 0) goto L_0x000e
            int r0 = r1.delete(r3, r4, r5)     // Catch: Throwable -> 0x0016
        L_0x000e:
            if (r6 == 0) goto L_0x0023
        L_0x0010:
            java.lang.Integer.valueOf(r0)     // Catch: all -> 0x002b
            goto L_0x0023
        L_0x0014:
            r3 = move-exception
            goto L_0x0025
        L_0x0016:
            r3 = move-exception
            boolean r4 = com.tencent.bugly.proguard.C3971x.m5870a(r3)     // Catch: all -> 0x0014
            if (r4 != 0) goto L_0x0020
            r3.printStackTrace()     // Catch: all -> 0x0014
        L_0x0020:
            if (r6 == 0) goto L_0x0023
            goto L_0x0010
        L_0x0023:
            monitor-exit(r2)
            return r0
        L_0x0025:
            if (r6 == 0) goto L_0x002a
            java.lang.Integer.valueOf(r0)     // Catch: all -> 0x002b
        L_0x002a:
            throw r3     // Catch: all -> 0x002b
        L_0x002b:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C3958p.m5919a(java.lang.String, java.lang.String, java.lang.String[], com.tencent.bugly.proguard.o):int");
    }

    /* renamed from: a */
    public final boolean m5931a(int i, String str, byte[] bArr, AbstractC3957o oVar, boolean z) {
        if (z) {
            return m5932a(i, str, bArr, (AbstractC3957o) null);
        }
        C3959a aVar = new C3959a(4, null);
        aVar.m5908a(i, str, bArr);
        C3969w.m5879a().m5878a(aVar);
        return true;
    }

    /* renamed from: a */
    public final Map<String, byte[]> m5934a(int i, AbstractC3957o oVar, boolean z) {
        return m5935a(i, (AbstractC3957o) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        if (r8 != null) goto L_0x0019;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
        return r0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m5932a(int r5, java.lang.String r6, byte[] r7, com.tencent.bugly.proguard.AbstractC3957o r8) {
        /*
            r4 = this;
            r0 = 0
            com.tencent.bugly.proguard.r r1 = new com.tencent.bugly.proguard.r     // Catch: Throwable -> 0x001f
            r1.<init>()     // Catch: Throwable -> 0x001f
            long r2 = (long) r5     // Catch: Throwable -> 0x001f
            r1.f18562a = r2     // Catch: Throwable -> 0x001f
            r1.f18567f = r6     // Catch: Throwable -> 0x001f
            long r5 = java.lang.System.currentTimeMillis()     // Catch: Throwable -> 0x001f
            r1.f18566e = r5     // Catch: Throwable -> 0x001f
            r1.f18568g = r7     // Catch: Throwable -> 0x001f
            boolean r0 = r4.m5912b(r1)     // Catch: Throwable -> 0x001f
            if (r8 == 0) goto L_0x002c
        L_0x0019:
            java.lang.Boolean.valueOf(r0)
            goto L_0x002c
        L_0x001d:
            r5 = move-exception
            goto L_0x002d
        L_0x001f:
            r5 = move-exception
            boolean r6 = com.tencent.bugly.proguard.C3971x.m5870a(r5)     // Catch: all -> 0x001d
            if (r6 != 0) goto L_0x0029
            r5.printStackTrace()     // Catch: all -> 0x001d
        L_0x0029:
            if (r8 == 0) goto L_0x002c
            goto L_0x0019
        L_0x002c:
            return r0
        L_0x002d:
            if (r8 == 0) goto L_0x0032
            java.lang.Boolean.valueOf(r0)
        L_0x0032:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C3958p.m5932a(int, java.lang.String, byte[], com.tencent.bugly.proguard.o):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Map<String, byte[]> m5935a(int i, AbstractC3957o oVar) {
        Throwable th;
        HashMap hashMap = null;
        try {
            List<C3961r> c = m5911c(i);
            if (c == null) {
                return null;
            }
            HashMap hashMap2 = new HashMap();
            try {
                for (C3961r rVar : c) {
                    byte[] bArr = rVar.f18568g;
                    if (bArr != null) {
                        hashMap2.put(rVar.f18567f, bArr);
                    }
                }
                return hashMap2;
            } catch (Throwable th2) {
                th = th2;
                hashMap = hashMap2;
                if (C3971x.m5870a(th)) {
                    return hashMap;
                }
                th.printStackTrace();
                return hashMap;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public final synchronized boolean m5922a(C3961r rVar) {
        ContentValues c;
        if (rVar == null) {
            return false;
        }
        try {
            SQLiteDatabase writableDatabase = f18538b.getWritableDatabase();
            if (writableDatabase == null || (c = m5910c(rVar)) == null) {
                return false;
            }
            long replace = writableDatabase.replace("t_lr", "_id", c);
            if (replace < 0) {
                return false;
            }
            C3971x.m5866c("[Database] insert %s success.", "t_lr");
            rVar.f18562a = replace;
            return true;
        } catch (Throwable th) {
            try {
                if (!C3971x.m5870a(th)) {
                    th.printStackTrace();
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    private synchronized boolean m5912b(C3961r rVar) {
        ContentValues d;
        if (rVar == null) {
            return false;
        }
        try {
            SQLiteDatabase writableDatabase = f18538b.getWritableDatabase();
            if (writableDatabase == null || (d = m5909d(rVar)) == null) {
                return false;
            }
            long replace = writableDatabase.replace("t_pf", "_id", d);
            if (replace < 0) {
                return false;
            }
            C3971x.m5866c("[Database] insert %s success.", "t_pf");
            rVar.f18562a = replace;
            return true;
        } catch (Throwable th) {
            try {
                if (!C3971x.m5870a(th)) {
                    th.printStackTrace();
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:14:0x0037, B:28:0x00a1, B:36:0x00b2, B:32:0x00a7, B:34:0x00ad), top: B:45:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2 A[Catch: all -> 0x00bf, TRY_ENTER, TryCatch #4 {, blocks: (B:3:0x0001, B:14:0x0037, B:28:0x00a1, B:36:0x00b2, B:32:0x00a7, B:34:0x00ad), top: B:45:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized java.util.List<com.tencent.bugly.proguard.C3961r> m5936a(int r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            com.tencent.bugly.proguard.q r0 = com.tencent.bugly.proguard.C3958p.f18538b     // Catch: all -> 0x00bf
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()     // Catch: all -> 0x00bf
            r9 = 0
            if (r0 == 0) goto L_0x00bd
            if (r11 < 0) goto L_0x0026
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0021
            java.lang.String r2 = "_tp = "
            r1.<init>(r2)     // Catch: Throwable -> 0x0021
            r1.append(r11)     // Catch: Throwable -> 0x0021
            java.lang.String r11 = r1.toString()     // Catch: Throwable -> 0x0021
            r4 = r11
            goto L_0x0027
        L_0x001c:
            r11 = move-exception
            r0 = r11
            r11 = r9
            goto L_0x00b7
        L_0x0021:
            r11 = move-exception
            r0 = r11
            r11 = r9
            goto L_0x00a7
        L_0x0026:
            r4 = r9
        L_0x0027:
            java.lang.String r2 = "t_lr"
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r1 = r0
            android.database.Cursor r11 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: Throwable -> 0x0021
            if (r11 != 0) goto L_0x003c
            if (r11 == 0) goto L_0x003a
            r11.close()     // Catch: all -> 0x00bf
        L_0x003a:
            monitor-exit(r10)
            return r9
        L_0x003c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: Throwable -> 0x00a6
            r1.<init>()     // Catch: Throwable -> 0x00a6
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: Throwable -> 0x00a6
            r2.<init>()     // Catch: Throwable -> 0x00a6
        L_0x0046:
            boolean r3 = r11.moveToNext()     // Catch: Throwable -> 0x00a6
            r4 = 0
            if (r3 == 0) goto L_0x0077
            com.tencent.bugly.proguard.r r3 = m5929a(r11)     // Catch: Throwable -> 0x00a6
            if (r3 == 0) goto L_0x0057
            r2.add(r3)     // Catch: Throwable -> 0x00a6
            goto L_0x0046
        L_0x0057:
            java.lang.String r3 = "_id"
            int r3 = r11.getColumnIndex(r3)     // Catch: Throwable -> 0x006f
            long r5 = r11.getLong(r3)     // Catch: Throwable -> 0x006f
            java.lang.String r3 = " or _id"
            r1.append(r3)     // Catch: Throwable -> 0x006f
            java.lang.String r3 = " = "
            r1.append(r3)     // Catch: Throwable -> 0x006f
            r1.append(r5)     // Catch: Throwable -> 0x006f
            goto L_0x0046
        L_0x006f:
            java.lang.String r3 = "[Database] unknown id."
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: Throwable -> 0x00a6
            com.tencent.bugly.proguard.C3971x.m5865d(r3, r4)     // Catch: Throwable -> 0x00a6
            goto L_0x0046
        L_0x0077:
            java.lang.String r1 = r1.toString()     // Catch: Throwable -> 0x00a6
            int r3 = r1.length()     // Catch: Throwable -> 0x00a6
            if (r3 <= 0) goto L_0x009f
            r3 = 4
            java.lang.String r1 = r1.substring(r3)     // Catch: Throwable -> 0x00a6
            java.lang.String r3 = "t_lr"
            int r0 = r0.delete(r3, r1, r9)     // Catch: Throwable -> 0x00a6
            java.lang.String r1 = "[Database] deleted %s illegal data %d"
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: Throwable -> 0x00a6
            java.lang.String r5 = "t_lr"
            r3[r4] = r5     // Catch: Throwable -> 0x00a6
            r4 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: Throwable -> 0x00a6
            r3[r4] = r0     // Catch: Throwable -> 0x00a6
            com.tencent.bugly.proguard.C3971x.m5865d(r1, r3)     // Catch: Throwable -> 0x00a6
        L_0x009f:
            if (r11 == 0) goto L_0x00a4
            r11.close()     // Catch: all -> 0x00bf
        L_0x00a4:
            monitor-exit(r10)
            return r2
        L_0x00a6:
            r0 = move-exception
        L_0x00a7:
            boolean r1 = com.tencent.bugly.proguard.C3971x.m5870a(r0)     // Catch: all -> 0x00b6
            if (r1 != 0) goto L_0x00b0
            r0.printStackTrace()     // Catch: all -> 0x00b6
        L_0x00b0:
            if (r11 == 0) goto L_0x00bd
            r11.close()     // Catch: all -> 0x00bf
            goto L_0x00bd
        L_0x00b6:
            r0 = move-exception
        L_0x00b7:
            if (r11 == 0) goto L_0x00bc
            r11.close()     // Catch: all -> 0x00bf
        L_0x00bc:
            throw r0     // Catch: all -> 0x00bf
        L_0x00bd:
            monitor-exit(r10)
            return r9
        L_0x00bf:
            r11 = move-exception
            monitor-exit(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C3958p.m5936a(int):java.util.List");
    }

    /* renamed from: a */
    public final synchronized void m5916a(List<C3961r> list) {
        if (list != null) {
            if (list.size() != 0) {
                SQLiteDatabase writableDatabase = f18538b.getWritableDatabase();
                if (writableDatabase != null) {
                    StringBuilder sb = new StringBuilder();
                    for (C3961r rVar : list) {
                        sb.append(" or _id");
                        sb.append(" = ");
                        sb.append(rVar.f18562a);
                    }
                    String sb2 = sb.toString();
                    if (sb2.length() > 0) {
                        sb2 = sb2.substring(4);
                    }
                    sb.setLength(0);
                    try {
                        C3971x.m5866c("[Database] deleted %s data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", sb2, null)));
                    } catch (Throwable th) {
                        if (!C3971x.m5870a(th)) {
                            th.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final synchronized void m5914b(int i) {
        String str;
        SQLiteDatabase writableDatabase = f18538b.getWritableDatabase();
        if (writableDatabase != null) {
            if (i >= 0) {
                try {
                    str = "_tp = " + i;
                } catch (Throwable th) {
                    if (!C3971x.m5870a(th)) {
                        th.printStackTrace();
                        return;
                    }
                    return;
                }
            } else {
                str = null;
            }
            C3971x.m5866c("[Database] deleted %s data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", str, null)));
        }
    }

    /* renamed from: c */
    private static ContentValues m5910c(C3961r rVar) {
        if (rVar == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (rVar.f18562a > 0) {
                contentValues.put("_id", Long.valueOf(rVar.f18562a));
            }
            contentValues.put("_tp", Integer.valueOf(rVar.f18563b));
            contentValues.put("_pc", rVar.f18564c);
            contentValues.put("_th", rVar.f18565d);
            contentValues.put("_tm", Long.valueOf(rVar.f18566e));
            if (rVar.f18568g != null) {
                contentValues.put("_dt", rVar.f18568g);
            }
            return contentValues;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: a */
    private static C3961r m5929a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            C3961r rVar = new C3961r();
            rVar.f18562a = cursor.getLong(cursor.getColumnIndex("_id"));
            rVar.f18563b = cursor.getInt(cursor.getColumnIndex("_tp"));
            rVar.f18564c = cursor.getString(cursor.getColumnIndex("_pc"));
            rVar.f18565d = cursor.getString(cursor.getColumnIndex("_th"));
            rVar.f18566e = cursor.getLong(cursor.getColumnIndex("_tm"));
            rVar.f18568g = cursor.getBlob(cursor.getColumnIndex("_dt"));
            return rVar;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: c */
    private synchronized List<C3961r> m5911c(int i) {
        Throwable th;
        Cursor cursor;
        try {
            SQLiteDatabase writableDatabase = f18538b.getWritableDatabase();
            if (writableDatabase != null) {
                String str = "_id = " + i;
                cursor = writableDatabase.query("t_pf", null, str, null, null, null, null);
                if (cursor == null) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
                try {
                    StringBuilder sb = new StringBuilder();
                    ArrayList arrayList = new ArrayList();
                    while (cursor.moveToNext()) {
                        C3961r b = m5913b(cursor);
                        if (b != null) {
                            arrayList.add(b);
                        } else {
                            String string = cursor.getString(cursor.getColumnIndex("_tp"));
                            sb.append(" or _tp");
                            sb.append(" = ");
                            sb.append(string);
                        }
                    }
                    if (sb.length() > 0) {
                        sb.append(" and _id");
                        sb.append(" = ");
                        sb.append(i);
                        C3971x.m5865d("[Database] deleted %s illegal data %d.", "t_pf", Integer.valueOf(writableDatabase.delete("t_pf", str.substring(4), null)));
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    if (!C3971x.m5870a(th)) {
                        th.printStackTrace();
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005c, code lost:
        if (r7 != null) goto L_0x005e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005e, code lost:
        java.lang.Boolean.valueOf(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006e, code lost:
        if (r7 != null) goto L_0x005e;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean m5933a(int r5, java.lang.String r6, com.tencent.bugly.proguard.AbstractC3957o r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            com.tencent.bugly.proguard.q r1 = com.tencent.bugly.proguard.C3958p.f18538b     // Catch: Throwable -> 0x0064
            android.database.sqlite.SQLiteDatabase r1 = r1.getWritableDatabase()     // Catch: Throwable -> 0x0064
            if (r1 == 0) goto L_0x005c
            boolean r2 = com.tencent.bugly.proguard.C3975z.m5828a(r6)     // Catch: Throwable -> 0x0064
            if (r2 == 0) goto L_0x001f
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0064
            java.lang.String r2 = "_id = "
            r6.<init>(r2)     // Catch: Throwable -> 0x0064
            r6.append(r5)     // Catch: Throwable -> 0x0064
            java.lang.String r5 = r6.toString()     // Catch: Throwable -> 0x0064
            goto L_0x003f
        L_0x001f:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0064
            java.lang.String r3 = "_id = "
            r2.<init>(r3)     // Catch: Throwable -> 0x0064
            r2.append(r5)     // Catch: Throwable -> 0x0064
            java.lang.String r5 = " and _tp"
            r2.append(r5)     // Catch: Throwable -> 0x0064
            java.lang.String r5 = " = \""
            r2.append(r5)     // Catch: Throwable -> 0x0064
            r2.append(r6)     // Catch: Throwable -> 0x0064
            java.lang.String r5 = "\""
            r2.append(r5)     // Catch: Throwable -> 0x0064
            java.lang.String r5 = r2.toString()     // Catch: Throwable -> 0x0064
        L_0x003f:
            java.lang.String r6 = "t_pf"
            r2 = 0
            int r5 = r1.delete(r6, r5, r2)     // Catch: Throwable -> 0x0064
            java.lang.String r6 = "[Database] deleted %s data %d"
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: Throwable -> 0x0064
            java.lang.String r2 = "t_pf"
            r1[r0] = r2     // Catch: Throwable -> 0x0064
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)     // Catch: Throwable -> 0x0064
            r3 = 1
            r1[r3] = r2     // Catch: Throwable -> 0x0064
            com.tencent.bugly.proguard.C3971x.m5866c(r6, r1)     // Catch: Throwable -> 0x0064
            if (r5 <= 0) goto L_0x005c
            r0 = 1
        L_0x005c:
            if (r7 == 0) goto L_0x0071
        L_0x005e:
            java.lang.Boolean.valueOf(r0)     // Catch: all -> 0x0079
            goto L_0x0071
        L_0x0062:
            r5 = move-exception
            goto L_0x0073
        L_0x0064:
            r5 = move-exception
            boolean r6 = com.tencent.bugly.proguard.C3971x.m5870a(r5)     // Catch: all -> 0x0062
            if (r6 != 0) goto L_0x006e
            r5.printStackTrace()     // Catch: all -> 0x0062
        L_0x006e:
            if (r7 == 0) goto L_0x0071
            goto L_0x005e
        L_0x0071:
            monitor-exit(r4)
            return r0
        L_0x0073:
            if (r7 == 0) goto L_0x0078
            java.lang.Boolean.valueOf(r0)     // Catch: all -> 0x0079
        L_0x0078:
            throw r5     // Catch: all -> 0x0079
        L_0x0079:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C3958p.m5933a(int, java.lang.String, com.tencent.bugly.proguard.o):boolean");
    }

    /* renamed from: d */
    private static ContentValues m5909d(C3961r rVar) {
        if (rVar == null || C3975z.m5828a(rVar.f18567f)) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (rVar.f18562a > 0) {
                contentValues.put("_id", Long.valueOf(rVar.f18562a));
            }
            contentValues.put("_tp", rVar.f18567f);
            contentValues.put("_tm", Long.valueOf(rVar.f18566e));
            if (rVar.f18568g != null) {
                contentValues.put("_dt", rVar.f18568g);
            }
            return contentValues;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: b */
    private static C3961r m5913b(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            C3961r rVar = new C3961r();
            rVar.f18562a = cursor.getLong(cursor.getColumnIndex("_id"));
            rVar.f18566e = cursor.getLong(cursor.getColumnIndex("_tm"));
            rVar.f18567f = cursor.getString(cursor.getColumnIndex("_tp"));
            rVar.f18568g = cursor.getBlob(cursor.getColumnIndex("_dt"));
            return rVar;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BUGLY */
    /* renamed from: com.tencent.bugly.proguard.p$a */
    /* loaded from: classes.dex */
    public class C3959a extends Thread {

        /* renamed from: a */
        private int f18540a;

        /* renamed from: b */
        private AbstractC3957o f18541b;

        /* renamed from: c */
        private String f18542c;

        /* renamed from: d */
        private ContentValues f18543d;

        /* renamed from: e */
        private boolean f18544e;

        /* renamed from: f */
        private String[] f18545f;

        /* renamed from: g */
        private String f18546g;

        /* renamed from: h */
        private String[] f18547h;

        /* renamed from: i */
        private String f18548i;

        /* renamed from: j */
        private String f18549j;

        /* renamed from: k */
        private String f18550k;

        /* renamed from: l */
        private String f18551l;

        /* renamed from: m */
        private String f18552m;

        /* renamed from: n */
        private String[] f18553n;

        /* renamed from: o */
        private int f18554o;

        /* renamed from: p */
        private String f18555p;

        /* renamed from: q */
        private byte[] f18556q;

        public C3959a(int i, AbstractC3957o oVar) {
            this.f18540a = i;
            this.f18541b = oVar;
        }

        /* renamed from: a */
        public final void m5907a(boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
            this.f18544e = z;
            this.f18542c = str;
            this.f18545f = strArr;
            this.f18546g = str2;
            this.f18547h = strArr2;
            this.f18548i = str3;
            this.f18549j = str4;
            this.f18550k = str5;
            this.f18551l = str6;
        }

        /* renamed from: a */
        public final void m5908a(int i, String str, byte[] bArr) {
            this.f18554o = i;
            this.f18555p = str;
            this.f18556q = bArr;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            switch (this.f18540a) {
                case 1:
                    C3958p.this.m5921a(this.f18542c, this.f18543d, this.f18541b);
                    return;
                case 2:
                    C3958p.this.m5919a(this.f18542c, this.f18552m, this.f18553n, this.f18541b);
                    return;
                case 3:
                    Cursor a = C3958p.this.m5915a(this.f18544e, this.f18542c, this.f18545f, this.f18546g, this.f18547h, this.f18548i, this.f18549j, this.f18550k, this.f18551l, this.f18541b);
                    if (a != null) {
                        a.close();
                        return;
                    }
                    return;
                case 4:
                    C3958p.this.m5932a(this.f18554o, this.f18555p, this.f18556q, this.f18541b);
                    return;
                case 5:
                    C3958p.this.m5935a(this.f18554o, this.f18541b);
                    return;
                case 6:
                    C3958p.this.m5933a(this.f18554o, this.f18555p, this.f18541b);
                    return;
                default:
                    return;
            }
        }
    }
}
