package com.alipay.sdk.tid;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.alipay.sdk.util.c;
import java.lang.ref.WeakReference;

final class a extends SQLiteOpenHelper {
    private static final String a = "msp.db";
    private static final int b = 1;
    private WeakReference<Context> c;

    java.lang.String a(java.lang.String r1, java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.sdk.tid.a.a(java.lang.String, java.lang.String):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = "select tid from tb_tid where name=?";
        r1 = 0;
        r2 = r4.getReadableDatabase();
        r3 = 1;
        r3 = new java.lang.String[r3];
        r5 = r4.c(r5, r6);
        r6 = 0;
        r3[r6] = r5;
        r5 = r2.rawQuery(r0, r3);
        r0 = r5.moveToFirst();
        if (r0 == 0) goto L_0x001f;
        r1 = r5.getString(r6);
        if (r5 == 0) goto L_0x0024;
        r5.close();
        if (r2 == 0) goto L_0x005c;
        r5 = r2.isOpen();
        if (r5 == 0) goto L_0x005c;
        r2.close();
        goto L_0x005c;
        r6 = move-exception;
        r1 = r5;
        goto L_0x003b;
        goto L_0x004e;
    L_0x0035:
        r6 = move-exception;
        goto L_0x003b;
    L_0x0037:
        r5 = r1;
        goto L_0x004e;
    L_0x0039:
        r6 = move-exception;
        r2 = r1;
        if (r1 == 0) goto L_0x0040;
        r1.close();
        if (r2 == 0) goto L_0x004b;
        r5 = r2.isOpen();
        if (r5 == 0) goto L_0x004b;
        r2.close();
        throw r6;
    L_0x004c:
        r5 = r1;
        r2 = r5;
        if (r5 == 0) goto L_0x0053;
        r5.close();
        if (r2 == 0) goto L_0x005c;
        r5 = r2.isOpen();
        if (r5 == 0) goto L_0x005c;
        goto L_0x002c;
        r5 = android.text.TextUtils.isEmpty(r1);
        if (r5 != 0) goto L_0x0072;
        r5 = r4.c;
        r5 = r5.get();
        r5 = (android.content.Context) r5;
        r5 = com.alipay.sdk.util.a.c(r5);
        r1 = com.alipay.sdk.encrypt.b.b(r1, r5);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.tid.a.a(java.lang.String, java.lang.String):java.lang.String");
    }

    java.lang.String b(java.lang.String r1, java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.sdk.tid.a.b(java.lang.String, java.lang.String):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = "select key_tid from tb_tid where name=?";
        r1 = 0;
        r2 = r4.getReadableDatabase();
        r3 = 1;
        r3 = new java.lang.String[r3];
        r5 = r4.c(r5, r6);
        r6 = 0;
        r3[r6] = r5;
        r5 = r2.rawQuery(r0, r3);
        r0 = r5.moveToFirst();
        if (r0 == 0) goto L_0x001f;
        r1 = r5.getString(r6);
        if (r5 == 0) goto L_0x0024;
        r5.close();
        if (r2 == 0) goto L_0x005c;
        r5 = r2.isOpen();
        if (r5 == 0) goto L_0x005c;
        r2.close();
        goto L_0x005c;
        r6 = move-exception;
        r1 = r5;
        goto L_0x003b;
        goto L_0x004e;
    L_0x0035:
        r6 = move-exception;
        goto L_0x003b;
    L_0x0037:
        r5 = r1;
        goto L_0x004e;
    L_0x0039:
        r6 = move-exception;
        r2 = r1;
        if (r1 == 0) goto L_0x0040;
        r1.close();
        if (r2 == 0) goto L_0x004b;
        r5 = r2.isOpen();
        if (r5 == 0) goto L_0x004b;
        r2.close();
        throw r6;
    L_0x004c:
        r5 = r1;
        r2 = r5;
        if (r5 == 0) goto L_0x0053;
        r5.close();
        if (r2 == 0) goto L_0x005c;
        r5 = r2.isOpen();
        if (r5 == 0) goto L_0x005c;
        goto L_0x002c;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.tid.a.b(java.lang.String, java.lang.String):java.lang.String");
    }

    a(Context context) {
        super(context, a, null, 1);
        this.c = new WeakReference(context);
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table if not exists tb_tid (name text primary key, tid text, key_tid text, dt datetime);");
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("drop table if exists tb_tid");
    }

    void a() {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabase = getWritableDatabase();
            sQLiteDatabase.execSQL("drop table if exists tb_tid");
            if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            }
        } catch (Throwable e) {
            c.a(e);
        } finally {
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                sQLiteDatabase.close();
            }
        }
    }

    private String c(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(str2);
        return stringBuilder.toString();
    }
}
