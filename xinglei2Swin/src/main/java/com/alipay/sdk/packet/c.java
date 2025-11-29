package com.alipay.sdk.packet;

import com.alipay.sdk.encrypt.e;
import com.alipay.sdk.encrypt.f;
import com.alipay.sdk.util.n;
import java.util.Locale;

public final class c {
    private boolean a;
    private String b = n.a((int) true);

    private static byte[] a(byte[]... r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.sdk.packet.c.a(byte[][]):byte[]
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
        if (r7 == 0) goto L_0x0063;
        r1 = r7.length;
        if (r1 != 0) goto L_0x0008;
        goto L_0x0063;
        r1 = new java.io.ByteArrayOutputStream;
        r1.<init>();
        r2 = new java.io.DataOutputStream;
        r2.<init>(r1);
        r3 = r7.length;
        r4 = 0;
        if (r4 >= r3) goto L_0x002a;
        r5 = r7[r4];
        r6 = r5.length;
        r6 = a(r6);
        r6 = r6.getBytes();
        r2.write(r6);
        r2.write(r5);
        r4 = r4 + 1;
        goto L_0x0014;
        r2.flush();
        r0 = r1.toByteArray();
        r1.close();
    L_0x0034:
        r2.close();
        goto L_0x0054;
    L_0x0038:
        r7 = move-exception;
        goto L_0x0047;
    L_0x003a:
        r7 = move-exception;
        r2 = r0;
        goto L_0x0056;
    L_0x003d:
        r7 = move-exception;
        r2 = r0;
        goto L_0x0047;
    L_0x0040:
        r7 = move-exception;
        r1 = r0;
        r2 = r1;
        goto L_0x0056;
    L_0x0044:
        r7 = move-exception;
        r1 = r0;
        r2 = r1;
        com.alipay.sdk.util.c.a(r7);
        if (r1 == 0) goto L_0x0051;
        r1.close();
        goto L_0x0051;
        if (r2 == 0) goto L_0x0054;
        goto L_0x0034;
    L_0x0054:
        return r0;
    L_0x0055:
        r7 = move-exception;
        if (r1 == 0) goto L_0x005d;
        r1.close();
        goto L_0x005d;
        if (r2 == 0) goto L_0x0062;
        r2.close();
        throw r7;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.packet.c.a(byte[][]):byte[]");
    }

    public com.alipay.sdk.packet.b a(com.alipay.sdk.packet.d r1, java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.sdk.packet.c.a(com.alipay.sdk.packet.d, java.lang.String):com.alipay.sdk.packet.b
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
        r0 = 0;
        r1 = new java.io.ByteArrayInputStream;
        r2 = r6.b();
        r1.<init>(r2);
        r2 = 5;
        r3 = new byte[r2];
        r1.read(r3);
        r4 = new java.lang.String;
        r4.<init>(r3);
        r3 = a(r4);
        r3 = new byte[r3];
        r1.read(r3);
        r4 = new java.lang.String;
        r4.<init>(r3);
        r2 = new byte[r2];
        r1.read(r2);
        r3 = new java.lang.String;
        r3.<init>(r2);
        r2 = a(r3);
        if (r2 <= 0) goto L_0x0052;
        r2 = new byte[r2];
        r1.read(r2);
        r3 = r5.a;
        if (r3 == 0) goto L_0x0042;
        r3 = r5.b;
        r2 = b(r3, r2, r7);
        r6 = r6.a();
        if (r6 == 0) goto L_0x004c;
        r2 = com.alipay.sdk.encrypt.c.b(r2);
        r6 = new java.lang.String;
        r6.<init>(r2);
        goto L_0x0053;
        r6 = r0;
        r1.close();
        goto L_0x006d;
        goto L_0x006d;
    L_0x0059:
        r6 = move-exception;
        goto L_0x0064;
    L_0x005b:
        r6 = move-exception;
        r4 = r0;
        goto L_0x0064;
    L_0x005e:
        r6 = move-exception;
        r1 = r0;
        goto L_0x0079;
    L_0x0061:
        r6 = move-exception;
        r1 = r0;
        r4 = r1;
        com.alipay.sdk.util.c.a(r6);
        if (r1 == 0) goto L_0x006c;
        r1.close();
        r6 = r0;
        if (r4 != 0) goto L_0x0072;
        if (r6 != 0) goto L_0x0072;
        return r0;
        r7 = new com.alipay.sdk.packet.b;
        r7.<init>(r4, r6);
        return r7;
        r6 = move-exception;
        if (r1 == 0) goto L_0x007e;
        r1.close();
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.packet.c.a(com.alipay.sdk.packet.d, java.lang.String):com.alipay.sdk.packet.b");
    }

    public c(boolean z) {
        this.a = z;
    }

    public com.alipay.sdk.packet.d a(com.alipay.sdk.packet.b r7, boolean r8, java.lang.String r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r6 = this;
        if (r7 != 0) goto L_0x0004;
    L_0x0002:
        r7 = 0;
        return r7;
    L_0x0004:
        r0 = r7.a();
        r0 = r0.getBytes();
        r7 = r7.b();
        r7 = r7.getBytes();
        r1 = 0;
        if (r8 == 0) goto L_0x001d;
    L_0x0017:
        r7 = com.alipay.sdk.encrypt.c.a(r7);	 Catch:{ Exception -> 0x001c }
        goto L_0x001d;
    L_0x001c:
        r8 = 0;
    L_0x001d:
        r2 = r6.a;
        r3 = 1;
        r4 = 2;
        if (r2 == 0) goto L_0x003f;
    L_0x0023:
        r2 = r6.b;
        r5 = com.alipay.sdk.cons.a.e;
        r2 = a(r2, r5);
        r5 = r6.b;
        r7 = a(r5, r7, r9);
        r9 = 3;
        r9 = new byte[r9][];
        r9[r1] = r0;
        r9[r3] = r2;
        r9[r4] = r7;
        r7 = a(r9);
        goto L_0x0049;
    L_0x003f:
        r9 = new byte[r4][];
        r9[r1] = r0;
        r9[r3] = r7;
        r7 = a(r9);
    L_0x0049:
        r9 = new com.alipay.sdk.packet.d;
        r9.<init>(r8, r7);
        return r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.packet.c.a(com.alipay.sdk.packet.b, boolean, java.lang.String):com.alipay.sdk.packet.d");
    }

    private static byte[] a(String str, String str2) {
        return e.a(str, str2);
    }

    private static byte[] a(String str, byte[] bArr, String str2) {
        return f.a(str, bArr, str2);
    }

    private static byte[] b(String str, byte[] bArr, String str2) {
        return f.b(str, bArr, str2);
    }

    private static String a(int i) {
        return String.format(Locale.getDefault(), "%05d", new Object[]{Integer.valueOf(i)});
    }

    private static int a(String str) {
        return Integer.parseInt(str);
    }
}
