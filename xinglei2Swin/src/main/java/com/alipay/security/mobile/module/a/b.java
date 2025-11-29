package com.alipay.security.mobile.module.a;

public final class b {
    public static java.lang.String a(java.lang.String r1, java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.security.mobile.module.a.b.a(java.lang.String, java.lang.String):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = 0;
        r2 = new java.io.File;
        r2.<init>(r4, r5);
        r4 = r2.exists();
        if (r4 != 0) goto L_0x0012;
        return r1;
        r4 = new java.io.BufferedReader;
        r5 = new java.io.InputStreamReader;
        r3 = new java.io.FileInputStream;
        r3.<init>(r2);
        r2 = "UTF-8";
        r5.<init>(r3, r2);
        r4.<init>(r5);
        r5 = r4.readLine();
        if (r5 == 0) goto L_0x002d;
        r0.append(r5);
        goto L_0x0023;
        r4.close();
        goto L_0x0041;
        r5 = move-exception;
        r1 = r4;
        goto L_0x0037;
        goto L_0x003e;
    L_0x0036:
        r5 = move-exception;
        if (r1 == 0) goto L_0x003c;
        r1.close();
        throw r5;
    L_0x003d:
        r4 = r1;
        if (r4 == 0) goto L_0x0041;
        goto L_0x002d;
        r4 = r0.toString();
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.a.b.a(java.lang.String, java.lang.String):java.lang.String");
    }
}
