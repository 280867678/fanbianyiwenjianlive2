package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.tencent.bugly.AbstractC12197a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.bugly.proguard.p */
/* loaded from: classes5.dex */
public final class C12283p {

    /* renamed from: a */
    private static C12283p f41872a;

    /* renamed from: b */
    private static C12285q f41873b;

    /* renamed from: c */
    private static boolean f41874c;

    private C12283p(Context context, List<AbstractC12197a> list) {
        f41873b = new C12285q(context, list);
    }

    /* renamed from: a */
    public static synchronized C12283p m30653a(Context context, List<AbstractC12197a> list) {
        C12283p pVar;
        synchronized (C12283p.class) {
            if (f41872a == null) {
                f41872a = new C12283p(context, list);
            }
            pVar = f41872a;
        }
        return pVar;
    }

    /* renamed from: a */
    public static synchronized C12283p m30661a() {
        C12283p pVar;
        synchronized (C12283p.class) {
            pVar = f41872a;
        }
        return pVar;
    }

    /* renamed from: a */
    public final long m30643a(String str, ContentValues contentValues, AbstractC12282o oVar, boolean z) {
        return m30644a(str, contentValues, (AbstractC12282o) null);
    }

    /* renamed from: a */
    public final Cursor m30640a(String str, String[] strArr, String str2, String[] strArr2, AbstractC12282o oVar, boolean z) {
        return m30638a(false, str, strArr, str2, null, null, null, null, null, null);
    }

    /* renamed from: a */
    public final int m30641a(String str, String str2, String[] strArr, AbstractC12282o oVar, boolean z) {
        return m30642a(str, str2, (String[]) null, (AbstractC12282o) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
        if (r9 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
        java.lang.Long.valueOf(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
        if (r9 != null) goto L13;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized long m30644a(java.lang.String r7, android.content.ContentValues r8, com.tencent.bugly.proguard.AbstractC12282o r9) {
        /*
            r6 = this;
            monitor-enter(r6)
            r0 = 0
            com.tencent.bugly.proguard.q r2 = com.tencent.bugly.proguard.C12283p.f41873b     // Catch: java.lang.Throwable -> L35
            android.database.sqlite.SQLiteDatabase r2 = r2.getWritableDatabase()     // Catch: java.lang.Throwable -> L35
            if (r2 == 0) goto L2d
            if (r8 == 0) goto L2d
            java.lang.String r3 = "_id"
            long r2 = r2.replace(r7, r3, r8)     // Catch: java.lang.Throwable -> L35
            r8 = 0
            r4 = 1
            int r5 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r5 < 0) goto L23
            java.lang.String r5 = "[Database] insert %s success."
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L35
            r4[r8] = r7     // Catch: java.lang.Throwable -> L35
            com.tencent.bugly.proguard.C12296x.m30571c(r5, r4)     // Catch: java.lang.Throwable -> L35
            goto L2c
        L23:
            java.lang.String r5 = "[Database] replace %s error."
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L35
            r4[r8] = r7     // Catch: java.lang.Throwable -> L35
            com.tencent.bugly.proguard.C12296x.m30570d(r5, r4)     // Catch: java.lang.Throwable -> L35
        L2c:
            r0 = r2
        L2d:
            if (r9 == 0) goto L42
        L2f:
            java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L4a
            goto L42
        L33:
            r7 = move-exception
            goto L44
        L35:
            r7 = move-exception
            boolean r8 = com.tencent.bugly.proguard.C12296x.m30575a(r7)     // Catch: java.lang.Throwable -> L33
            if (r8 != 0) goto L3f
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L33
        L3f:
            if (r9 == 0) goto L42
            goto L2f
        L42:
            monitor-exit(r6)
            return r0
        L44:
            if (r9 == 0) goto L49
            java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L4a
        L49:
            throw r7     // Catch: java.lang.Throwable -> L4a
        L4a:
            r7 = move-exception
            monitor-exit(r6)
            goto L4e
        L4d:
            throw r7
        L4e:
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C12283p.m30644a(java.lang.String, android.content.ContentValues, com.tencent.bugly.proguard.o):long");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized Cursor m30638a(boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, AbstractC12282o oVar) {
        Cursor cursor;
        cursor = null;
        try {
            SQLiteDatabase writableDatabase = f41873b.getWritableDatabase();
            if (writableDatabase != null) {
                cursor = writableDatabase.query(z, str, strArr, str2, strArr2, str3, str4, str5, str6);
            }
        } catch (Throwable th) {
            try {
                if (!C12296x.m30575a(th)) {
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
        if (r6 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
        if (r6 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
        java.lang.Integer.valueOf(r0);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized int m30642a(java.lang.String r3, java.lang.String r4, java.lang.String[] r5, com.tencent.bugly.proguard.AbstractC12282o r6) {
        /*
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            com.tencent.bugly.proguard.q r1 = com.tencent.bugly.proguard.C12283p.f41873b     // Catch: java.lang.Throwable -> L16
            android.database.sqlite.SQLiteDatabase r1 = r1.getWritableDatabase()     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto Le
            int r0 = r1.delete(r3, r4, r5)     // Catch: java.lang.Throwable -> L16
        Le:
            if (r6 == 0) goto L23
        L10:
            java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L2b
            goto L23
        L14:
            r3 = move-exception
            goto L25
        L16:
            r3 = move-exception
            boolean r4 = com.tencent.bugly.proguard.C12296x.m30575a(r3)     // Catch: java.lang.Throwable -> L14
            if (r4 != 0) goto L20
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L14
        L20:
            if (r6 == 0) goto L23
            goto L10
        L23:
            monitor-exit(r2)
            return r0
        L25:
            if (r6 == 0) goto L2a
            java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L2b
        L2a:
            throw r3     // Catch: java.lang.Throwable -> L2b
        L2b:
            r3 = move-exception
            monitor-exit(r2)
            goto L2f
        L2e:
            throw r3
        L2f:
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C12283p.m30642a(java.lang.String, java.lang.String, java.lang.String[], com.tencent.bugly.proguard.o):int");
    }

    /* renamed from: a */
    public final boolean m30654a(int i, String str, byte[] bArr, AbstractC12282o oVar, boolean z) {
        if (z) {
            return m30655a(i, str, bArr, (AbstractC12282o) null);
        }
        C12284a aVar = new C12284a(4, null);
        aVar.m30631a(i, str, bArr);
        C12294w.m30584a().m30583a(aVar);
        return true;
    }

    /* renamed from: a */
    public final Map<String, byte[]> m30658a(int i, AbstractC12282o oVar, boolean z) {
        return m30659a(i, (AbstractC12282o) null);
    }

    /* renamed from: a */
    public final boolean m30656a(int i, String str, AbstractC12282o oVar, boolean z) {
        return m30657a(555, str, (AbstractC12282o) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        if (r8 != null) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
        return r0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m30655a(int r5, java.lang.String r6, byte[] r7, com.tencent.bugly.proguard.AbstractC12282o r8) {
        /*
            r4 = this;
            r0 = 0
            com.tencent.bugly.proguard.r r1 = new com.tencent.bugly.proguard.r     // Catch: java.lang.Throwable -> L1f
            r1.<init>()     // Catch: java.lang.Throwable -> L1f
            long r2 = (long) r5     // Catch: java.lang.Throwable -> L1f
            r1.f41897a = r2     // Catch: java.lang.Throwable -> L1f
            r1.f41902f = r6     // Catch: java.lang.Throwable -> L1f
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L1f
            r1.f41901e = r5     // Catch: java.lang.Throwable -> L1f
            r1.f41903g = r7     // Catch: java.lang.Throwable -> L1f
            boolean r0 = r4.m30635b(r1)     // Catch: java.lang.Throwable -> L1f
            if (r8 == 0) goto L2c
        L19:
            java.lang.Boolean.valueOf(r0)
            goto L2c
        L1d:
            r5 = move-exception
            goto L2d
        L1f:
            r5 = move-exception
            boolean r6 = com.tencent.bugly.proguard.C12296x.m30575a(r5)     // Catch: java.lang.Throwable -> L1d
            if (r6 != 0) goto L29
            r5.printStackTrace()     // Catch: java.lang.Throwable -> L1d
        L29:
            if (r8 == 0) goto L2c
            goto L19
        L2c:
            return r0
        L2d:
            if (r8 == 0) goto L32
            java.lang.Boolean.valueOf(r0)
        L32:
            goto L34
        L33:
            throw r5
        L34:
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C12283p.m30655a(int, java.lang.String, byte[], com.tencent.bugly.proguard.o):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Map<String, byte[]> m30659a(int i, AbstractC12282o oVar) {
        Throwable th;
        HashMap hashMap = null;
        try {
            List<C12286r> c = m30634c(i);
            if (c == null) {
                return null;
            }
            HashMap hashMap2 = new HashMap();
            try {
                for (C12286r rVar : c) {
                    byte[] bArr = rVar.f41903g;
                    if (bArr != null) {
                        hashMap2.put(rVar.f41902f, bArr);
                    }
                }
                return hashMap2;
            } catch (Throwable th2) {
                th = th2;
                hashMap = hashMap2;
                if (C12296x.m30575a(th)) {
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
    public final synchronized boolean m30645a(C12286r rVar) {
        ContentValues c;
        if (rVar == null) {
            return false;
        }
        try {
            SQLiteDatabase writableDatabase = f41873b.getWritableDatabase();
            if (writableDatabase == null || (c = m30633c(rVar)) == null) {
                return false;
            }
            long replace = writableDatabase.replace("t_lr", TransferTable.f7658b, c);
            if (replace < 0) {
                return false;
            }
            C12296x.m30571c("[Database] insert %s success.", "t_lr");
            rVar.f41897a = replace;
            return true;
        } catch (Throwable th) {
            try {
                if (!C12296x.m30575a(th)) {
                    th.printStackTrace();
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    private synchronized boolean m30635b(C12286r rVar) {
        ContentValues d;
        if (rVar == null) {
            return false;
        }
        try {
            SQLiteDatabase writableDatabase = f41873b.getWritableDatabase();
            if (writableDatabase == null || (d = m30632d(rVar)) == null) {
                return false;
            }
            long replace = writableDatabase.replace("t_pf", TransferTable.f7658b, d);
            if (replace < 0) {
                return false;
            }
            C12296x.m30571c("[Database] insert %s success.", "t_pf");
            rVar.f41897a = replace;
            return true;
        } catch (Throwable th) {
            try {
                if (!C12296x.m30575a(th)) {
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
    public final synchronized java.util.List<com.tencent.bugly.proguard.C12286r> m30660a(int r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            com.tencent.bugly.proguard.q r0 = com.tencent.bugly.proguard.C12283p.f41873b     // Catch: java.lang.Throwable -> Lbf
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()     // Catch: java.lang.Throwable -> Lbf
            r9 = 0
            if (r0 == 0) goto Lbd
            if (r11 < 0) goto L26
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L21
            java.lang.String r2 = "_tp = "
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L21
            r1.append(r11)     // Catch: java.lang.Throwable -> L21
            java.lang.String r11 = r1.toString()     // Catch: java.lang.Throwable -> L21
            r4 = r11
            goto L27
        L1c:
            r11 = move-exception
            r0 = r11
            r11 = r9
            goto Lb7
        L21:
            r11 = move-exception
            r0 = r11
            r11 = r9
            goto La7
        L26:
            r4 = r9
        L27:
            java.lang.String r2 = "t_lr"
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r1 = r0
            android.database.Cursor r11 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L21
            if (r11 != 0) goto L3c
            if (r11 == 0) goto L3a
            r11.close()     // Catch: java.lang.Throwable -> Lbf
        L3a:
            monitor-exit(r10)
            return r9
        L3c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La6
            r1.<init>()     // Catch: java.lang.Throwable -> La6
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> La6
            r2.<init>()     // Catch: java.lang.Throwable -> La6
        L46:
            boolean r3 = r11.moveToNext()     // Catch: java.lang.Throwable -> La6
            r4 = 0
            if (r3 == 0) goto L77
            com.tencent.bugly.proguard.r r3 = m30652a(r11)     // Catch: java.lang.Throwable -> La6
            if (r3 == 0) goto L57
            r2.add(r3)     // Catch: java.lang.Throwable -> La6
            goto L46
        L57:
            java.lang.String r3 = "_id"
            int r3 = r11.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L6f
            long r5 = r11.getLong(r3)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r3 = " or _id"
            r1.append(r3)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r3 = " = "
            r1.append(r3)     // Catch: java.lang.Throwable -> L6f
            r1.append(r5)     // Catch: java.lang.Throwable -> L6f
            goto L46
        L6f:
            java.lang.String r3 = "[Database] unknown id."
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> La6
            com.tencent.bugly.proguard.C12296x.m30570d(r3, r4)     // Catch: java.lang.Throwable -> La6
            goto L46
        L77:
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> La6
            int r3 = r1.length()     // Catch: java.lang.Throwable -> La6
            if (r3 <= 0) goto L9f
            r3 = 4
            java.lang.String r1 = r1.substring(r3)     // Catch: java.lang.Throwable -> La6
            java.lang.String r3 = "t_lr"
            int r0 = r0.delete(r3, r1, r9)     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = "[Database] deleted %s illegal data %d"
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> La6
            java.lang.String r5 = "t_lr"
            r3[r4] = r5     // Catch: java.lang.Throwable -> La6
            r4 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> La6
            r3[r4] = r0     // Catch: java.lang.Throwable -> La6
            com.tencent.bugly.proguard.C12296x.m30570d(r1, r3)     // Catch: java.lang.Throwable -> La6
        L9f:
            if (r11 == 0) goto La4
            r11.close()     // Catch: java.lang.Throwable -> Lbf
        La4:
            monitor-exit(r10)
            return r2
        La6:
            r0 = move-exception
        La7:
            boolean r1 = com.tencent.bugly.proguard.C12296x.m30575a(r0)     // Catch: java.lang.Throwable -> Lb6
            if (r1 != 0) goto Lb0
            r0.printStackTrace()     // Catch: java.lang.Throwable -> Lb6
        Lb0:
            if (r11 == 0) goto Lbd
            r11.close()     // Catch: java.lang.Throwable -> Lbf
            goto Lbd
        Lb6:
            r0 = move-exception
        Lb7:
            if (r11 == 0) goto Lbc
            r11.close()     // Catch: java.lang.Throwable -> Lbf
        Lbc:
            throw r0     // Catch: java.lang.Throwable -> Lbf
        Lbd:
            monitor-exit(r10)
            return r9
        Lbf:
            r11 = move-exception
            monitor-exit(r10)
            goto Lc3
        Lc2:
            throw r11
        Lc3:
            goto Lc2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C12283p.m30660a(int):java.util.List");
    }

    /* renamed from: a */
    public final synchronized void m30639a(List<C12286r> list) {
        if (list != null) {
            if (list.size() != 0) {
                SQLiteDatabase writableDatabase = f41873b.getWritableDatabase();
                if (writableDatabase != null) {
                    StringBuilder sb = new StringBuilder();
                    for (C12286r rVar : list) {
                        sb.append(" or _id");
                        sb.append(" = ");
                        sb.append(rVar.f41897a);
                    }
                    String sb2 = sb.toString();
                    if (sb2.length() > 0) {
                        sb2 = sb2.substring(4);
                    }
                    sb.setLength(0);
                    try {
                        C12296x.m30571c("[Database] deleted %s data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", sb2, null)));
                    } catch (Throwable th) {
                        if (!C12296x.m30575a(th)) {
                            th.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final synchronized void m30637b(int i) {
        String str;
        SQLiteDatabase writableDatabase = f41873b.getWritableDatabase();
        if (writableDatabase != null) {
            if (i >= 0) {
                try {
                    str = "_tp = " + i;
                } catch (Throwable th) {
                    if (!C12296x.m30575a(th)) {
                        th.printStackTrace();
                        return;
                    }
                    return;
                }
            } else {
                str = null;
            }
            C12296x.m30571c("[Database] deleted %s data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", str, null)));
        }
    }

    /* renamed from: c */
    private static ContentValues m30633c(C12286r rVar) {
        if (rVar == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            if (rVar.f41897a > 0) {
                contentValues.put(TransferTable.f7658b, Long.valueOf(rVar.f41897a));
            }
            contentValues.put("_tp", Integer.valueOf(rVar.f41898b));
            contentValues.put("_pc", rVar.f41899c);
            contentValues.put("_th", rVar.f41900d);
            contentValues.put("_tm", Long.valueOf(rVar.f41901e));
            if (rVar.f41903g != null) {
                contentValues.put("_dt", rVar.f41903g);
            }
            return contentValues;
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: a */
    private static C12286r m30652a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            C12286r rVar = new C12286r();
            rVar.f41897a = cursor.getLong(cursor.getColumnIndex(TransferTable.f7658b));
            rVar.f41898b = cursor.getInt(cursor.getColumnIndex("_tp"));
            rVar.f41899c = cursor.getString(cursor.getColumnIndex("_pc"));
            rVar.f41900d = cursor.getString(cursor.getColumnIndex("_th"));
            rVar.f41901e = cursor.getLong(cursor.getColumnIndex("_tm"));
            rVar.f41903g = cursor.getBlob(cursor.getColumnIndex("_dt"));
            return rVar;
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: c */
    private synchronized List<C12286r> m30634c(int i) {
        Throwable th;
        Cursor cursor;
        try {
            SQLiteDatabase writableDatabase = f41873b.getWritableDatabase();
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
                        C12286r b = m30636b(cursor);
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
                        C12296x.m30570d("[Database] deleted %s illegal data %d.", "t_pf", Integer.valueOf(writableDatabase.delete("t_pf", str.substring(4), null)));
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    if (!C12296x.m30575a(th)) {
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
        if (r7 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005e, code lost:
        java.lang.Boolean.valueOf(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006e, code lost:
        if (r7 != null) goto L14;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean m30657a(int r5, java.lang.String r6, com.tencent.bugly.proguard.AbstractC12282o r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            com.tencent.bugly.proguard.q r1 = com.tencent.bugly.proguard.C12283p.f41873b     // Catch: java.lang.Throwable -> L64
            android.database.sqlite.SQLiteDatabase r1 = r1.getWritableDatabase()     // Catch: java.lang.Throwable -> L64
            if (r1 == 0) goto L5c
            boolean r2 = com.tencent.bugly.proguard.C12300z.m30532a(r6)     // Catch: java.lang.Throwable -> L64
            if (r2 == 0) goto L1f
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L64
            java.lang.String r2 = "_id = "
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L64
            r6.append(r5)     // Catch: java.lang.Throwable -> L64
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Throwable -> L64
            goto L3f
        L1f:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L64
            java.lang.String r3 = "_id = "
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L64
            r2.append(r5)     // Catch: java.lang.Throwable -> L64
            java.lang.String r5 = " and _tp"
            r2.append(r5)     // Catch: java.lang.Throwable -> L64
            java.lang.String r5 = " = \""
            r2.append(r5)     // Catch: java.lang.Throwable -> L64
            r2.append(r6)     // Catch: java.lang.Throwable -> L64
            java.lang.String r5 = "\""
            r2.append(r5)     // Catch: java.lang.Throwable -> L64
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Throwable -> L64
        L3f:
            java.lang.String r6 = "t_pf"
            r2 = 0
            int r5 = r1.delete(r6, r5, r2)     // Catch: java.lang.Throwable -> L64
            java.lang.String r6 = "[Database] deleted %s data %d"
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L64
            java.lang.String r2 = "t_pf"
            r1[r0] = r2     // Catch: java.lang.Throwable -> L64
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L64
            r3 = 1
            r1[r3] = r2     // Catch: java.lang.Throwable -> L64
            com.tencent.bugly.proguard.C12296x.m30571c(r6, r1)     // Catch: java.lang.Throwable -> L64
            if (r5 <= 0) goto L5c
            r0 = 1
        L5c:
            if (r7 == 0) goto L71
        L5e:
            java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L79
            goto L71
        L62:
            r5 = move-exception
            goto L73
        L64:
            r5 = move-exception
            boolean r6 = com.tencent.bugly.proguard.C12296x.m30575a(r5)     // Catch: java.lang.Throwable -> L62
            if (r6 != 0) goto L6e
            r5.printStackTrace()     // Catch: java.lang.Throwable -> L62
        L6e:
            if (r7 == 0) goto L71
            goto L5e
        L71:
            monitor-exit(r4)
            return r0
        L73:
            if (r7 == 0) goto L78
            java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L79
        L78:
            throw r5     // Catch: java.lang.Throwable -> L79
        L79:
            r5 = move-exception
            monitor-exit(r4)
            goto L7d
        L7c:
            throw r5
        L7d:
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C12283p.m30657a(int, java.lang.String, com.tencent.bugly.proguard.o):boolean");
    }

    /* renamed from: d */
    private static ContentValues m30632d(C12286r rVar) {
        if (rVar != null && !C12300z.m30532a(rVar.f41902f)) {
            try {
                ContentValues contentValues = new ContentValues();
                if (rVar.f41897a > 0) {
                    contentValues.put(TransferTable.f7658b, Long.valueOf(rVar.f41897a));
                }
                contentValues.put("_tp", rVar.f41902f);
                contentValues.put("_tm", Long.valueOf(rVar.f41901e));
                if (rVar.f41903g != null) {
                    contentValues.put("_dt", rVar.f41903g);
                }
                return contentValues;
            } catch (Throwable th) {
                if (!C12296x.m30575a(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    private static C12286r m30636b(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            C12286r rVar = new C12286r();
            rVar.f41897a = cursor.getLong(cursor.getColumnIndex(TransferTable.f7658b));
            rVar.f41901e = cursor.getLong(cursor.getColumnIndex("_tm"));
            rVar.f41902f = cursor.getString(cursor.getColumnIndex("_tp"));
            rVar.f41903g = cursor.getBlob(cursor.getColumnIndex("_dt"));
            return rVar;
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.bugly.proguard.p$a */
    /* loaded from: classes5.dex */
    public class C12284a extends Thread {

        /* renamed from: a */
        private int f41875a;

        /* renamed from: b */
        private AbstractC12282o f41876b;

        /* renamed from: c */
        private String f41877c;

        /* renamed from: d */
        private ContentValues f41878d;

        /* renamed from: e */
        private boolean f41879e;

        /* renamed from: f */
        private String[] f41880f;

        /* renamed from: g */
        private String f41881g;

        /* renamed from: h */
        private String[] f41882h;

        /* renamed from: i */
        private String f41883i;

        /* renamed from: j */
        private String f41884j;

        /* renamed from: k */
        private String f41885k;

        /* renamed from: l */
        private String f41886l;

        /* renamed from: m */
        private String f41887m;

        /* renamed from: n */
        private String[] f41888n;

        /* renamed from: o */
        private int f41889o;

        /* renamed from: p */
        private String f41890p;

        /* renamed from: q */
        private byte[] f41891q;

        public C12284a(int i, AbstractC12282o oVar) {
            this.f41875a = i;
            this.f41876b = oVar;
        }

        /* renamed from: a */
        public final void m30630a(boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
            this.f41879e = z;
            this.f41877c = str;
            this.f41880f = strArr;
            this.f41881g = str2;
            this.f41882h = strArr2;
            this.f41883i = str3;
            this.f41884j = str4;
            this.f41885k = str5;
            this.f41886l = str6;
        }

        /* renamed from: a */
        public final void m30631a(int i, String str, byte[] bArr) {
            this.f41889o = i;
            this.f41890p = str;
            this.f41891q = bArr;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            switch (this.f41875a) {
                case 1:
                    C12283p.this.m30644a(this.f41877c, this.f41878d, this.f41876b);
                    return;
                case 2:
                    C12283p.this.m30642a(this.f41877c, this.f41887m, this.f41888n, this.f41876b);
                    return;
                case 3:
                    Cursor a = C12283p.this.m30638a(this.f41879e, this.f41877c, this.f41880f, this.f41881g, this.f41882h, this.f41883i, this.f41884j, this.f41885k, this.f41886l, this.f41876b);
                    if (a != null) {
                        a.close();
                        return;
                    }
                    return;
                case 4:
                    C12283p.this.m30655a(this.f41889o, this.f41890p, this.f41891q, this.f41876b);
                    return;
                case 5:
                    C12283p.this.m30659a(this.f41889o, this.f41876b);
                    return;
                case 6:
                    C12283p.this.m30657a(this.f41889o, this.f41890p, this.f41876b);
                    return;
                default:
                    return;
            }
        }
    }
}
