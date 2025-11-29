package com.alipay.sdk.p087h;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.alipay.sdk.util.C2788e;
import java.lang.ref.WeakReference;

/* renamed from: com.alipay.sdk.h.c */
/* loaded from: classes2.dex */
final class C2778c extends SQLiteOpenHelper {

    /* renamed from: a */
    private static final String f5693a = "msp.db";

    /* renamed from: b */
    private static final int f5694b = 1;

    /* renamed from: c */
    private WeakReference<Context> f5695c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2778c(Context context) {
        super(context, f5693a, (SQLiteDatabase.CursorFactory) null, 1);
        this.f5695c = new WeakReference<>(context);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table if not exists tb_tid (name text primary key, tid text, key_tid text, dt datetime);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("drop table if exists tb_tid");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m66639a() {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabase = getWritableDatabase();
                sQLiteDatabase.execSQL("drop table if exists tb_tid");
                if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                    return;
                }
            } catch (Exception e) {
                C2788e.m66577a(e);
                if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                    return;
                }
            }
            sQLiteDatabase.close();
        } catch (Throwable th) {
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                sQLiteDatabase.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        if (r2.isOpen() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0059, code lost:
        if (r2.isOpen() != false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m66638a(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "select tid from tb_tid where name=?"
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r4.getReadableDatabase()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L4c
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            java.lang.String r5 = r4.m66636c(r5, r6)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r6 = 0
            r3[r6] = r5     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            android.database.Cursor r5 = r2.rawQuery(r0, r3)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            boolean r0 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            if (r0 == 0) goto L1f
            java.lang.String r1 = r5.getString(r6)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
        L1f:
            if (r5 == 0) goto L24
            r5.close()
        L24:
            if (r2 == 0) goto L5c
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L5c
        L2c:
            r2.close()
            goto L5c
        L30:
            r6 = move-exception
            r1 = r5
            goto L3b
        L33:
            goto L4e
        L35:
            r6 = move-exception
            goto L3b
        L37:
            r5 = r1
            goto L4e
        L39:
            r6 = move-exception
            r2 = r1
        L3b:
            if (r1 == 0) goto L40
            r1.close()
        L40:
            if (r2 == 0) goto L4b
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L4b
            r2.close()
        L4b:
            throw r6
        L4c:
            r5 = r1
            r2 = r5
        L4e:
            if (r5 == 0) goto L53
            r5.close()
        L53:
            if (r2 == 0) goto L5c
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L5c
            goto L2c
        L5c:
            boolean r5 = android.text.TextUtils.isEmpty(r1)
            if (r5 != 0) goto L72
            java.lang.ref.WeakReference<android.content.Context> r5 = r4.f5695c
            java.lang.Object r5 = r5.get()
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r5 = com.alipay.sdk.util.C2785b.m66588c(r5)
            java.lang.String r1 = com.alipay.sdk.p081c.C2752b.m66730b(r1, r5)
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p087h.C2778c.m66638a(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        if (r2.isOpen() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0059, code lost:
        if (r2.isOpen() != false) goto L14;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m66637b(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "select key_tid from tb_tid where name=?"
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r4.getReadableDatabase()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L4c
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            java.lang.String r5 = r4.m66636c(r5, r6)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            r6 = 0
            r3[r6] = r5     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            android.database.Cursor r5 = r2.rawQuery(r0, r3)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            boolean r0 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            if (r0 == 0) goto L1f
            java.lang.String r1 = r5.getString(r6)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
        L1f:
            if (r5 == 0) goto L24
            r5.close()
        L24:
            if (r2 == 0) goto L5c
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L5c
        L2c:
            r2.close()
            goto L5c
        L30:
            r6 = move-exception
            r1 = r5
            goto L3b
        L33:
            goto L4e
        L35:
            r6 = move-exception
            goto L3b
        L37:
            r5 = r1
            goto L4e
        L39:
            r6 = move-exception
            r2 = r1
        L3b:
            if (r1 == 0) goto L40
            r1.close()
        L40:
            if (r2 == 0) goto L4b
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L4b
            r2.close()
        L4b:
            throw r6
        L4c:
            r5 = r1
            r2 = r5
        L4e:
            if (r5 == 0) goto L53
            r5.close()
        L53:
            if (r2 == 0) goto L5c
            boolean r5 = r2.isOpen()
            if (r5 == 0) goto L5c
            goto L2c
        L5c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p087h.C2778c.m66637b(java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: c */
    private String m66636c(String str, String str2) {
        return str + str2;
    }
}
