package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.FileUtil;
import java.io.File;

public class j {
    public static final String a = CookieManager.LOGTAG;
    static File b;

    public static File a(Context context) {
        String str = "Cookies";
        if (b == null && context != null) {
            b = new File(context.getDir("webview", 0), str);
        }
        if (b == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("/data/data/");
            stringBuilder.append(context.getPackageName());
            stringBuilder.append(File.separator);
            stringBuilder.append("app_webview");
            stringBuilder.append(File.separator);
            stringBuilder.append(str);
            b = new File(stringBuilder.toString());
        }
        return b;
    }

    private static java.lang.String a(android.database.sqlite.SQLiteDatabase r4, java.lang.String r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "select * from ";
        r0.append(r1);
        r0.append(r5);
        r5 = r0.toString();
        r0 = 0;
        r4 = r4.rawQuery(r5, r0);
        r5 = r4.getCount();
        r0 = r4.getColumnCount();
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "raws:";
        r2.append(r3);
        r2.append(r5);
        r3 = ",columns:";
        r2.append(r3);
        r2.append(r0);
        r3 = "\n";
        r2.append(r3);
        r2 = r2.toString();
        r1.append(r2);
        if (r5 <= 0) goto L_0x006a;
    L_0x0046:
        r5 = r4.moveToFirst();
        if (r5 == 0) goto L_0x006a;
    L_0x004c:
        r1.append(r3);
        r5 = 0;
    L_0x0050:
        if (r5 >= r0) goto L_0x0061;
    L_0x0052:
        r2 = r4.getString(r5);	 Catch:{ Exception -> 0x005e }
        r1.append(r2);
        r2 = ",";
        r1.append(r2);
    L_0x005e:
        r5 = r5 + 1;
        goto L_0x0050;
    L_0x0061:
        r1.append(r3);
        r5 = r4.moveToNext();
        if (r5 != 0) goto L_0x004c;
    L_0x006a:
        r4 = r1.toString();
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.j.a(android.database.sqlite.SQLiteDatabase, java.lang.String):java.lang.String");
    }

    public static java.util.ArrayList<java.lang.String> a(android.database.sqlite.SQLiteDatabase r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.j.a(android.database.sqlite.SQLiteDatabase):java.util.ArrayList<java.lang.String>
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r4 != 0) goto L_0x0004;
        return r0;
        r1 = new java.util.ArrayList;
        r1.<init>();
        r2 = "select * from sqlite_master where type='table'";
        r0 = r4.rawQuery(r2, r0);
        r2 = r0.moveToFirst();
        if (r2 == 0) goto L_0x002a;
        r2 = 1;
        r2 = r0.getString(r2);
        r3 = 4;
        r0.getString(r3);
        r1.add(r2);
        a(r4, r2);
        r2 = r0.moveToNext();
        if (r2 != 0) goto L_0x0015;
        if (r0 == 0) goto L_0x002f;
        r0.close();
        if (r4 == 0) goto L_0x0049;
        r0 = r4.isOpen();
        if (r0 == 0) goto L_0x0049;
        goto L_0x0046;
        if (r0 == 0) goto L_0x003e;
        r0.close();
        if (r4 == 0) goto L_0x0049;
        r0 = r4.isOpen();
        if (r0 == 0) goto L_0x0049;
        r4.close();
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.j.a(android.database.sqlite.SQLiteDatabase):java.util.ArrayList<java.lang.String>");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(android.content.Context r9, com.tencent.smtt.sdk.CookieManager.a r10, java.lang.String r11, boolean r12, boolean r13) {
        /*
        r13 = ";";
        if (r9 != 0) goto L_0x0005;
    L_0x0004:
        return;
    L_0x0005:
        r0 = com.tencent.smtt.sdk.CookieManager.a.MODE_KEYS;
        if (r10 != r0) goto L_0x0010;
    L_0x0009:
        r0 = android.text.TextUtils.isEmpty(r11);
        if (r0 == 0) goto L_0x0010;
    L_0x000f:
        return;
    L_0x0010:
        r0 = ",";
        r11 = r11.split(r0);
        if (r11 == 0) goto L_0x0159;
    L_0x0018:
        r0 = r11.length;
        r1 = 1;
        if (r0 >= r1) goto L_0x001e;
    L_0x001c:
        goto L_0x0159;
    L_0x001e:
        r0 = c(r9);
        if (r0 != 0) goto L_0x0025;
    L_0x0024:
        return;
    L_0x0025:
        r2 = new java.util.HashMap;
        r2.<init>();
        r3 = 0;
        r4 = "select * from cookies";
        r3 = r0.rawQuery(r4, r3);	 Catch:{ all -> 0x00c0 }
        r4 = r3.getCount();	 Catch:{ all -> 0x00c0 }
        if (r4 <= 0) goto L_0x00af;
    L_0x0037:
        r4 = r3.moveToFirst();	 Catch:{ all -> 0x00c0 }
        if (r4 == 0) goto L_0x00af;
    L_0x003d:
        r4 = "host_key";
        r4 = r3.getColumnIndex(r4);	 Catch:{ all -> 0x00c0 }
        r4 = r3.getString(r4);	 Catch:{ all -> 0x00c0 }
        r5 = com.tencent.smtt.sdk.CookieManager.a.MODE_KEYS;	 Catch:{ all -> 0x00c0 }
        if (r10 != r5) goto L_0x0060;
    L_0x004b:
        r5 = r11.length;	 Catch:{ all -> 0x00c0 }
        r6 = 0;
        r7 = 0;
    L_0x004e:
        if (r7 >= r5) goto L_0x005d;
    L_0x0050:
        r8 = r11[r7];	 Catch:{ all -> 0x00c0 }
        r8 = r4.equals(r8);	 Catch:{ all -> 0x00c0 }
        if (r8 == 0) goto L_0x005a;
    L_0x0058:
        r6 = 1;
        goto L_0x005d;
    L_0x005a:
        r7 = r7 + 1;
        goto L_0x004e;
    L_0x005d:
        if (r6 != 0) goto L_0x0060;
    L_0x005f:
        goto L_0x00a9;
    L_0x0060:
        r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00c0 }
        r5.<init>();	 Catch:{ all -> 0x00c0 }
        r6 = "value";
        r6 = r3.getColumnIndex(r6);	 Catch:{ all -> 0x00c0 }
        r6 = r3.getString(r6);	 Catch:{ all -> 0x00c0 }
        r5.append(r6);	 Catch:{ all -> 0x00c0 }
        r5.append(r13);	 Catch:{ all -> 0x00c0 }
        r6 = "name";
        r6 = r3.getColumnIndex(r6);	 Catch:{ all -> 0x00c0 }
        r6 = r3.getString(r6);	 Catch:{ all -> 0x00c0 }
        r5.append(r6);	 Catch:{ all -> 0x00c0 }
        r5.append(r13);	 Catch:{ all -> 0x00c0 }
        r6 = "expires_utc";
        r6 = r3.getColumnIndex(r6);	 Catch:{ all -> 0x00c0 }
        r6 = r3.getInt(r6);	 Catch:{ all -> 0x00c0 }
        r5.append(r6);	 Catch:{ all -> 0x00c0 }
        r5.append(r13);	 Catch:{ all -> 0x00c0 }
        r6 = "priority";
        r6 = r3.getColumnIndex(r6);	 Catch:{ all -> 0x00c0 }
        r6 = r3.getInt(r6);	 Catch:{ all -> 0x00c0 }
        r5.append(r6);	 Catch:{ all -> 0x00c0 }
        r5 = r5.toString();	 Catch:{ all -> 0x00c0 }
        r2.put(r4, r5);	 Catch:{ all -> 0x00c0 }
    L_0x00a9:
        r4 = r3.moveToNext();	 Catch:{ all -> 0x00c0 }
        if (r4 != 0) goto L_0x003d;
    L_0x00af:
        if (r3 == 0) goto L_0x00b4;
    L_0x00b1:
        r3.close();
    L_0x00b4:
        if (r0 == 0) goto L_0x00e9;
    L_0x00b6:
        r10 = r0.isOpen();
        if (r10 == 0) goto L_0x00e9;
    L_0x00bc:
        r0.close();
        goto L_0x00e9;
    L_0x00c0:
        r10 = move-exception;
        r11 = a;	 Catch:{ all -> 0x0147 }
        r13 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0147 }
        r13.<init>();	 Catch:{ all -> 0x0147 }
        r4 = "getCookieDBVersion exception:";
        r13.append(r4);	 Catch:{ all -> 0x0147 }
        r10 = r10.toString();	 Catch:{ all -> 0x0147 }
        r13.append(r10);	 Catch:{ all -> 0x0147 }
        r10 = r13.toString();	 Catch:{ all -> 0x0147 }
        android.util.Log.e(r11, r10);	 Catch:{ all -> 0x0147 }
        if (r3 == 0) goto L_0x00e0;
    L_0x00dd:
        r3.close();
    L_0x00e0:
        if (r0 == 0) goto L_0x00e9;
    L_0x00e2:
        r10 = r0.isOpen();
        if (r10 == 0) goto L_0x00e9;
    L_0x00e8:
        goto L_0x00bc;
    L_0x00e9:
        r10 = r2.isEmpty();
        if (r10 == 0) goto L_0x00f0;
    L_0x00ef:
        return;
    L_0x00f0:
        b(r9);
        r10 = r2.entrySet();
        r10 = r10.iterator();
    L_0x00fb:
        r11 = r10.hasNext();
        if (r11 == 0) goto L_0x011b;
    L_0x0101:
        r11 = r10.next();
        r11 = (java.util.Map.Entry) r11;
        r13 = r11.getKey();
        r13 = (java.lang.String) r13;
        r11 = r11.getValue();
        r11 = (java.lang.String) r11;
        r0 = com.tencent.smtt.sdk.CookieManager.getInstance();
        r0.setCookie(r13, r11, r1);
        goto L_0x00fb;
    L_0x011b:
        r10 = android.os.Build.VERSION.SDK_INT;
        r11 = 21;
        if (r10 < r11) goto L_0x0129;
    L_0x0121:
        r10 = com.tencent.smtt.sdk.CookieManager.getInstance();
        r10.flush();
        goto L_0x0130;
    L_0x0129:
        r10 = com.tencent.smtt.sdk.CookieSyncManager.getInstance();
        r10.sync();
    L_0x0130:
        if (r12 == 0) goto L_0x0146;
    L_0x0132:
        r10 = c(r9);
        a(r10);
        r10 = d(r9);
        r11 = -1;
        if (r10 == r11) goto L_0x0146;
    L_0x0140:
        com.tencent.smtt.sdk.CookieManager.getInstance();
        com.tencent.smtt.sdk.CookieManager.setROMCookieDBVersion(r9, r10);
    L_0x0146:
        return;
    L_0x0147:
        r9 = move-exception;
        if (r3 == 0) goto L_0x014d;
    L_0x014a:
        r3.close();
    L_0x014d:
        if (r0 == 0) goto L_0x0158;
    L_0x014f:
        r10 = r0.isOpen();
        if (r10 == 0) goto L_0x0158;
    L_0x0155:
        r0.close();
    L_0x0158:
        throw r9;
    L_0x0159:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.j.a(android.content.Context, com.tencent.smtt.sdk.CookieManager$a, java.lang.String, boolean, boolean):void");
    }

    public static boolean b(Context context) {
        if (context == null) {
            return false;
        }
        FileUtil.a(a(context), false);
        return true;
    }

    public static android.database.sqlite.SQLiteDatabase c(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.j.c(android.content.Context):android.database.sqlite.SQLiteDatabase
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r2 != 0) goto L_0x0004;
        return r0;
        r2 = a(r2);
        if (r2 != 0) goto L_0x000b;
        return r0;
        r2 = r2.getAbsolutePath();
        r1 = 0;
        r0 = android.database.sqlite.SQLiteDatabase.openDatabase(r2, r0, r1);
        goto L_0x0016;
        if (r0 != 0) goto L_0x001f;
        r2 = a;
        r1 = "dbPath is not exist!";
        com.tencent.smtt.utils.TbsLog.i(r2, r1);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.j.c(android.content.Context):android.database.sqlite.SQLiteDatabase");
    }

    public static int d(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.j.d(android.content.Context):int
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        java.lang.System.currentTimeMillis();
        r0 = 0;
        r1 = 0;
        r4 = c(r4);
        if (r4 != 0) goto L_0x0018;
        r0 = -1;
        if (r4 == 0) goto L_0x0017;
        r1 = r4.isOpen();
        if (r1 == 0) goto L_0x0017;
        r4.close();
        return r0;
        r2 = "select * from meta";
        r1 = r4.rawQuery(r2, r1);
        r2 = r1.getCount();
        r1.getColumnCount();
        if (r2 <= 0) goto L_0x0049;
        r2 = r1.moveToFirst();
        if (r2 == 0) goto L_0x0049;
        r2 = r1.getString(r0);
        r3 = "version";
        r2 = r2.equals(r3);
        if (r2 == 0) goto L_0x0043;
        r2 = 1;
        r2 = r1.getString(r2);
        r0 = java.lang.Integer.parseInt(r2);
        goto L_0x0049;
        r2 = r1.moveToNext();
        if (r2 != 0) goto L_0x002d;
        if (r1 == 0) goto L_0x004e;
        r1.close();
        if (r4 == 0) goto L_0x006b;
        r1 = r4.isOpen();
        if (r1 == 0) goto L_0x006b;
        r4.close();
        goto L_0x006b;
        goto L_0x005d;
    L_0x005c:
        r4 = r1;
        if (r1 == 0) goto L_0x0062;
        r1.close();
        if (r4 == 0) goto L_0x006b;
        r1 = r4.isOpen();
        if (r1 == 0) goto L_0x006b;
        goto L_0x0056;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.j.d(android.content.Context):int");
    }
}
