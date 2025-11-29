package com.tencent.open.p414b;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.tencent.open.utils.C4234e;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.b.f */
/* loaded from: classes.dex */
public class C4206f extends SQLiteOpenHelper {

    /* renamed from: a */
    protected static final String[] f18918a = {"key"};

    /* renamed from: b */
    protected static C4206f f18919b;

    /* renamed from: a */
    public static synchronized C4206f m5555a() {
        C4206f fVar;
        synchronized (C4206f.class) {
            if (f18919b == null) {
                f18919b = new C4206f(C4234e.m5503a());
            }
            fVar = f18919b;
        }
        return fVar;
    }

    public C4206f(Context context) {
        super(context, "sdk_report.db", (SQLiteDatabase.CursorFactory) null, 2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS via_cgi_report( _id INTEGER PRIMARY KEY,key TEXT,type TEXT,blob BLOB);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS via_cgi_report");
        onCreate(sQLiteDatabase);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0087, code lost:
        if (r1 == null) goto L_0x00a0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0089, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009d, code lost:
        if (r1 != null) goto L_0x0089;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a1, code lost:
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073 A[Catch: all -> 0x007d, Exception -> 0x007f, TRY_ENTER, TryCatch #15 {Exception -> 0x007f, all -> 0x007d, blocks: (B:14:0x0030, B:16:0x0036, B:17:0x0039, B:20:0x0053, B:21:0x0056, B:26:0x0060, B:27:0x0063, B:28:0x0066, B:31:0x006a, B:32:0x006d, B:35:0x0073, B:36:0x0076), top: B:84:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0084 A[Catch: all -> 0x00ad, TRY_ENTER, TryCatch #6 {, blocks: (B:3:0x0001, B:7:0x0012, B:42:0x0084, B:44:0x0089, B:50:0x009a, B:55:0x00a4, B:57:0x00a9, B:58:0x00ac), top: B:79:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0082 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<java.io.Serializable> m5554a(java.lang.String r12) {
        /*
            r11 = this;
            monitor-enter(r11)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: all -> 0x00ad
            r0.<init>()     // Catch: all -> 0x00ad
            java.util.List r0 = java.util.Collections.synchronizedList(r0)     // Catch: all -> 0x00ad
            boolean r1 = android.text.TextUtils.isEmpty(r12)     // Catch: all -> 0x00ad
            if (r1 == 0) goto L_0x0012
            monitor-exit(r11)
            return r0
        L_0x0012:
            android.database.sqlite.SQLiteDatabase r1 = r11.getReadableDatabase()     // Catch: all -> 0x00ad
            if (r1 != 0) goto L_0x001a
            monitor-exit(r11)
            return r0
        L_0x001a:
            r10 = 0
            java.lang.String r3 = "via_cgi_report"
            r4 = 0
            java.lang.String r5 = "type = ?"
            r2 = 1
            java.lang.String[] r6 = new java.lang.String[r2]     // Catch: all -> 0x008d, Exception -> 0x0090
            r2 = 0
            r6[r2] = r12     // Catch: all -> 0x008d, Exception -> 0x0090
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r1
            android.database.Cursor r12 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: all -> 0x008d, Exception -> 0x0090
            if (r12 == 0) goto L_0x0082
            int r2 = r12.getCount()     // Catch: all -> 0x007d, Exception -> 0x007f
            if (r2 <= 0) goto L_0x0082
            r12.moveToFirst()     // Catch: all -> 0x007d, Exception -> 0x007f
        L_0x0039:
            java.lang.String r2 = "blob"
            int r2 = r12.getColumnIndex(r2)     // Catch: all -> 0x007d, Exception -> 0x007f
            byte[] r2 = r12.getBlob(r2)     // Catch: all -> 0x007d, Exception -> 0x007f
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch: all -> 0x007d, Exception -> 0x007f
            r3.<init>(r2)     // Catch: all -> 0x007d, Exception -> 0x007f
            java.io.ObjectInputStream r2 = new java.io.ObjectInputStream     // Catch: all -> 0x005c, Exception -> 0x0067
            r2.<init>(r3)     // Catch: all -> 0x005c, Exception -> 0x0067
            java.lang.Object r4 = r2.readObject()     // Catch: all -> 0x005a, Exception -> 0x0068
            java.io.Serializable r4 = (java.io.Serializable) r4     // Catch: all -> 0x005a, Exception -> 0x0068
            r2.close()     // Catch: IOException -> 0x0056, all -> 0x007d, Exception -> 0x007f
        L_0x0056:
            r3.close()     // Catch: IOException -> 0x0071, all -> 0x007d, Exception -> 0x007f
            goto L_0x0071
        L_0x005a:
            r4 = move-exception
            goto L_0x005e
        L_0x005c:
            r4 = move-exception
            r2 = r10
        L_0x005e:
            if (r2 == 0) goto L_0x0063
            r2.close()     // Catch: IOException -> 0x0063, all -> 0x007d, Exception -> 0x007f
        L_0x0063:
            r3.close()     // Catch: IOException -> 0x0066, all -> 0x007d, Exception -> 0x007f
        L_0x0066:
            throw r4     // Catch: all -> 0x007d, Exception -> 0x007f
        L_0x0067:
            r2 = r10
        L_0x0068:
            if (r2 == 0) goto L_0x006d
            r2.close()     // Catch: IOException -> 0x006d, all -> 0x007d, Exception -> 0x007f
        L_0x006d:
            r3.close()     // Catch: IOException -> 0x0070, all -> 0x007d, Exception -> 0x007f
        L_0x0070:
            r4 = r10
        L_0x0071:
            if (r4 == 0) goto L_0x0076
            r0.add(r4)     // Catch: all -> 0x007d, Exception -> 0x007f
        L_0x0076:
            boolean r2 = r12.moveToNext()     // Catch: all -> 0x007d, Exception -> 0x007f
            if (r2 != 0) goto L_0x0039
            goto L_0x0082
        L_0x007d:
            r0 = move-exception
            goto L_0x00a2
        L_0x007f:
            r2 = move-exception
            r10 = r12
            goto L_0x0091
        L_0x0082:
            if (r12 == 0) goto L_0x0087
            r12.close()     // Catch: all -> 0x00ad
        L_0x0087:
            if (r1 == 0) goto L_0x00a0
        L_0x0089:
            r1.close()     // Catch: all -> 0x00ad
            goto L_0x00a0
        L_0x008d:
            r0 = move-exception
            r12 = r10
            goto L_0x00a2
        L_0x0090:
            r2 = move-exception
        L_0x0091:
            java.lang.String r12 = "openSDK_LOG.ReportDatabaseHelper"
            java.lang.String r3 = "getReportItemFromDB has exception."
            com.tencent.open.p413a.C4195f.m5593b(r12, r3, r2)     // Catch: all -> 0x008d
            if (r10 == 0) goto L_0x009d
            r10.close()     // Catch: all -> 0x00ad
        L_0x009d:
            if (r1 == 0) goto L_0x00a0
            goto L_0x0089
        L_0x00a0:
            monitor-exit(r11)
            return r0
        L_0x00a2:
            if (r12 == 0) goto L_0x00a7
            r12.close()     // Catch: all -> 0x00ad
        L_0x00a7:
            if (r1 == 0) goto L_0x00ac
            r1.close()     // Catch: all -> 0x00ad
        L_0x00ac:
            throw r0     // Catch: all -> 0x00ad
        L_0x00ad:
            r12 = move-exception
            monitor-exit(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.open.p414b.C4206f.m5554a(java.lang.String):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0080, code lost:
        if (r1 != null) goto L_0x0082;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0082, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0092, code lost:
        if (r1 == null) goto L_0x0095;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0096, code lost:
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m5553a(java.lang.String r9, java.util.List<java.io.Serializable> r10) {
        /*
            r8 = this;
            monitor-enter(r8)
            int r0 = r10.size()     // Catch: all -> 0x00a0
            if (r0 != 0) goto L_0x0009
            monitor-exit(r8)
            return
        L_0x0009:
            r1 = 20
            if (r0 > r1) goto L_0x000e
            goto L_0x0010
        L_0x000e:
            r0 = 20
        L_0x0010:
            boolean r1 = android.text.TextUtils.isEmpty(r9)     // Catch: all -> 0x00a0
            if (r1 == 0) goto L_0x0018
            monitor-exit(r8)
            return
        L_0x0018:
            r8.m5552b(r9)     // Catch: all -> 0x00a0
            android.database.sqlite.SQLiteDatabase r1 = r8.getWritableDatabase()     // Catch: all -> 0x00a0
            if (r1 != 0) goto L_0x0023
            monitor-exit(r8)
            return
        L_0x0023:
            r1.beginTransaction()     // Catch: all -> 0x00a0
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: all -> 0x0086, Exception -> 0x0088
            r2.<init>()     // Catch: all -> 0x0086, Exception -> 0x0088
            r3 = 0
        L_0x002c:
            if (r3 >= r0) goto L_0x007a
            java.lang.Object r4 = r10.get(r3)     // Catch: all -> 0x0086, Exception -> 0x0088
            java.io.Serializable r4 = (java.io.Serializable) r4     // Catch: all -> 0x0086, Exception -> 0x0088
            if (r4 == 0) goto L_0x0074
            java.lang.String r5 = "type"
            r2.put(r5, r9)     // Catch: all -> 0x0086, Exception -> 0x0088
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x0086, Exception -> 0x0088
            r6 = 512(0x200, float:7.175E-43)
            r5.<init>(r6)     // Catch: all -> 0x0086, Exception -> 0x0088
            r6 = 0
            java.io.ObjectOutputStream r7 = new java.io.ObjectOutputStream     // Catch: all -> 0x0055, IOException -> 0x005f
            r7.<init>(r5)     // Catch: all -> 0x0055, IOException -> 0x005f
            r7.writeObject(r4)     // Catch: all -> 0x0052, IOException -> 0x0060
            r7.close()     // Catch: IOException -> 0x004e, all -> 0x0086, Exception -> 0x0088
        L_0x004e:
            r5.close()     // Catch: IOException -> 0x0066, all -> 0x0086, Exception -> 0x0088
            goto L_0x0066
        L_0x0052:
            r9 = move-exception
            r6 = r7
            goto L_0x0056
        L_0x0055:
            r9 = move-exception
        L_0x0056:
            if (r6 == 0) goto L_0x005b
            r6.close()     // Catch: IOException -> 0x005b, all -> 0x0086, Exception -> 0x0088
        L_0x005b:
            r5.close()     // Catch: IOException -> 0x005e, all -> 0x0086, Exception -> 0x0088
        L_0x005e:
            throw r9     // Catch: all -> 0x0086, Exception -> 0x0088
        L_0x005f:
            r7 = r6
        L_0x0060:
            if (r7 == 0) goto L_0x004e
            r7.close()     // Catch: IOException -> 0x004e, all -> 0x0086, Exception -> 0x0088
            goto L_0x004e
        L_0x0066:
            java.lang.String r4 = "blob"
            byte[] r5 = r5.toByteArray()     // Catch: all -> 0x0086, Exception -> 0x0088
            r2.put(r4, r5)     // Catch: all -> 0x0086, Exception -> 0x0088
            java.lang.String r4 = "via_cgi_report"
            r1.insert(r4, r6, r2)     // Catch: all -> 0x0086, Exception -> 0x0088
        L_0x0074:
            r2.clear()     // Catch: all -> 0x0086, Exception -> 0x0088
            int r3 = r3 + 1
            goto L_0x002c
        L_0x007a:
            r1.setTransactionSuccessful()     // Catch: all -> 0x0086, Exception -> 0x0088
            r1.endTransaction()     // Catch: all -> 0x00a0
            if (r1 == 0) goto L_0x0095
        L_0x0082:
            r1.close()     // Catch: all -> 0x00a0
            goto L_0x0095
        L_0x0086:
            r9 = move-exception
            goto L_0x0097
        L_0x0088:
            java.lang.String r9 = "openSDK_LOG.ReportDatabaseHelper"
            java.lang.String r10 = "saveReportItemToDB has exception."
            com.tencent.open.p413a.C4195f.m5588e(r9, r10)     // Catch: all -> 0x0086
            r1.endTransaction()     // Catch: all -> 0x00a0
            if (r1 == 0) goto L_0x0095
            goto L_0x0082
        L_0x0095:
            monitor-exit(r8)
            return
        L_0x0097:
            r1.endTransaction()     // Catch: all -> 0x00a0
            if (r1 == 0) goto L_0x009f
            r1.close()     // Catch: all -> 0x00a0
        L_0x009f:
            throw r9     // Catch: all -> 0x00a0
        L_0x00a0:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.open.p414b.C4206f.m5553a(java.lang.String, java.util.List):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
        if (r0 != null) goto L_0x0020;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
        if (r0 == null) goto L_0x0031;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        return;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m5552b(java.lang.String r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: all -> 0x0039
            if (r0 == 0) goto L_0x0009
            monitor-exit(r5)
            return
        L_0x0009:
            android.database.sqlite.SQLiteDatabase r0 = r5.getWritableDatabase()     // Catch: all -> 0x0039
            if (r0 != 0) goto L_0x0011
            monitor-exit(r5)
            return
        L_0x0011:
            java.lang.String r1 = "via_cgi_report"
            java.lang.String r2 = "type = ?"
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: all -> 0x0024, Exception -> 0x0026
            r4 = 0
            r3[r4] = r6     // Catch: all -> 0x0024, Exception -> 0x0026
            r0.delete(r1, r2, r3)     // Catch: all -> 0x0024, Exception -> 0x0026
            if (r0 == 0) goto L_0x0031
        L_0x0020:
            r0.close()     // Catch: all -> 0x0039
            goto L_0x0031
        L_0x0024:
            r6 = move-exception
            goto L_0x0033
        L_0x0026:
            r6 = move-exception
            java.lang.String r1 = "openSDK_LOG.ReportDatabaseHelper"
            java.lang.String r2 = "clearReportItem has exception."
            com.tencent.open.p413a.C4195f.m5593b(r1, r2, r6)     // Catch: all -> 0x0024
            if (r0 == 0) goto L_0x0031
            goto L_0x0020
        L_0x0031:
            monitor-exit(r5)
            return
        L_0x0033:
            if (r0 == 0) goto L_0x0038
            r0.close()     // Catch: all -> 0x0039
        L_0x0038:
            throw r6     // Catch: all -> 0x0039
        L_0x0039:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.open.p414b.C4206f.m5552b(java.lang.String):void");
    }
}
