package com.io.liquidlink.f;

import android.content.Context;
import com.pm.liquidlink.c.d;

public class c extends a {
    private d b = d.a(c.class);

    public c(Context context) {
        super(context);
    }

    public boolean b(java.lang.String r9, java.lang.String r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = r8.a(r9);
        r1 = "utf-8";
        r1 = java.nio.charset.Charset.forName(r1);
        r1 = r10.getBytes(r1);
        r2 = 0;
        r1 = android.util.Base64.encodeToString(r1, r2);
        r3 = android.text.TextUtils.isEmpty(r0);
        r4 = "title";
        r5 = "external";
        r6 = 1;
        if (r3 == 0) goto L_0x0047;
    L_0x001e:
        r10 = r8.a;
        r10 = r10.getContentResolver();
        r0 = android.provider.MediaStore.Files.getContentUri(r5);
        r3 = new android.content.ContentValues;
        r3.<init>();
        r5 = android.os.Build.VERSION.SDK_INT;
        r7 = 28;
        if (r5 > r7) goto L_0x0038;
    L_0x0033:
        r5 = "_data";
        r3.put(r5, r9);
    L_0x0038:
        r3.put(r4, r1);
        r1 = "_display_name";
        r3.put(r1, r9);
        r9 = r10.insert(r0, r3);	 Catch:{ Exception -> 0x0046 }
        if (r9 != 0) goto L_0x006c;
    L_0x0046:
        return r2;
    L_0x0047:
        r10 = r0.equalsIgnoreCase(r10);
        if (r10 != 0) goto L_0x006c;
    L_0x004d:
        r10 = r8.a;
        r10 = r10.getContentResolver();
        r0 = android.provider.MediaStore.Files.getContentUri(r5);
        r3 = new android.content.ContentValues;
        r3.<init>();
        r3.put(r4, r1);
        r1 = "_display_name=?";	 Catch:{ Exception -> 0x006b }
        r4 = new java.lang.String[r6];	 Catch:{ Exception -> 0x006b }
        r4[r2] = r9;	 Catch:{ Exception -> 0x006b }
        r9 = r10.update(r0, r3, r1, r4);	 Catch:{ Exception -> 0x006b }
        if (r9 >= r6) goto L_0x006c;
    L_0x006b:
        return r2;
    L_0x006c:
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.f.c.b(java.lang.String, java.lang.String):boolean");
    }

    public java.lang.String c(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.io.liquidlink.f.c.c(java.lang.String):java.lang.String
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
        r0 = "title";
        r1 = r9.a;
        r2 = r1.getContentResolver();
        r1 = "external";
        r3 = android.provider.MediaStore.Files.getContentUri(r1);
        r1 = 0;
        r4 = "_display_name";
        r4 = new java.lang.String[]{r4, r0};
        r5 = "_display_name=?";
        r6 = 1;
        r6 = new java.lang.String[r6];
        r8 = 0;
        r6[r8] = r10;
        r7 = 0;
        r10 = r2.query(r3, r4, r5, r6, r7);
        if (r10 == 0) goto L_0x004c;
        r2 = r10.getCount();
        if (r2 <= 0) goto L_0x004c;
        r10.moveToFirst();
        r0 = r10.getColumnIndex(r0);
        r0 = r10.getString(r0);
        r0 = com.io.liquidlink.i.a.a(r0, r8);
        r10.close();
        if (r10 == 0) goto L_0x0047;
        r1 = r10.isClosed();
        if (r1 != 0) goto L_0x0047;
        r10.close();
        return r0;
        r0 = move-exception;
        goto L_0x0057;
        goto L_0x0064;
        if (r10 == 0) goto L_0x006f;
        r0 = r10.isClosed();
        if (r0 != 0) goto L_0x006f;
        goto L_0x006c;
    L_0x0055:
        r0 = move-exception;
        r10 = r1;
        if (r10 == 0) goto L_0x0062;
        r1 = r10.isClosed();
        if (r1 != 0) goto L_0x0062;
        r10.close();
        throw r0;
    L_0x0063:
        r10 = r1;
        if (r10 == 0) goto L_0x006f;
        r0 = r10.isClosed();
        if (r0 != 0) goto L_0x006f;
        r10.close();
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.f.c.c(java.lang.String):java.lang.String");
    }

    public boolean d(java.lang.String r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r6.a;
        r0 = r0.getContentResolver();
        r1 = "external";
        r1 = android.provider.MediaStore.Files.getContentUri(r1);
        r2 = 0;
        r3 = "_display_name=?";	 Catch:{ Exception -> 0x001b }
        r4 = 1;	 Catch:{ Exception -> 0x001b }
        r5 = new java.lang.String[r4];	 Catch:{ Exception -> 0x001b }
        r5[r2] = r7;	 Catch:{ Exception -> 0x001b }
        r7 = r0.delete(r1, r3, r5);	 Catch:{ Exception -> 0x001b }
        if (r7 <= 0) goto L_0x001b;
    L_0x001a:
        r2 = 1;
    L_0x001b:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.f.c.d(java.lang.String):boolean");
    }
}
