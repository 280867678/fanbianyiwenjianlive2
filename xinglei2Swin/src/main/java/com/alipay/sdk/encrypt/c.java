package com.alipay.sdk.encrypt;

public class c {
    public static byte[] a(byte[] r1) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.sdk.encrypt.c.a(byte[]):byte[]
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
        r1 = new java.io.ByteArrayInputStream;
        r1.<init>(r6);
        r6 = new java.io.ByteArrayOutputStream;
        r6.<init>();
        r2 = new java.util.zip.GZIPOutputStream;
        r2.<init>(r6);
        r0 = 4096; // 0x1000 float:5.74E-42 double:2.0237E-320;
        r0 = new byte[r0];
        r3 = r1.read(r0);
        r4 = -1;
        if (r3 == r4) goto L_0x0020;
        r4 = 0;
        r2.write(r0, r4, r3);
        goto L_0x0014;
        r2.flush();
        r2.finish();
        r0 = r6.toByteArray();
        r1.close();
    L_0x002d:
        r6.close();
    L_0x0030:
        r2.close();
    L_0x0033:
        return r0;
    L_0x0034:
        r0 = move-exception;
        goto L_0x0043;
    L_0x0036:
        r2 = move-exception;
        r5 = r2;
        r2 = r0;
        r0 = r5;
        goto L_0x0043;
    L_0x003b:
        r6 = move-exception;
        r2 = r0;
        goto L_0x0041;
    L_0x003e:
        r6 = move-exception;
        r1 = r0;
        r2 = r1;
        r0 = r6;
        r6 = r2;
        if (r1 == 0) goto L_0x004a;
        r1.close();
        goto L_0x004a;
        if (r6 == 0) goto L_0x0051;
        r6.close();
        goto L_0x0051;
        if (r2 == 0) goto L_0x0056;
        r2.close();
        goto L_0x0058;
        throw r0;
        goto L_0x0057;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.encrypt.c.a(byte[]):byte[]");
    }

    public static byte[] b(byte[] r6) throws java.io.IOException {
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
        r0 = 0;
        r1 = new java.io.ByteArrayInputStream;	 Catch:{ all -> 0x003b }
        r1.<init>(r6);	 Catch:{ all -> 0x003b }
        r6 = new java.util.zip.GZIPInputStream;	 Catch:{ all -> 0x0038 }
        r6.<init>(r1);	 Catch:{ all -> 0x0038 }
        r2 = 4096; // 0x1000 float:5.74E-42 double:2.0237E-320;
        r2 = new byte[r2];	 Catch:{ all -> 0x0034 }
        r3 = new java.io.ByteArrayOutputStream;	 Catch:{ all -> 0x0034 }
        r3.<init>();	 Catch:{ all -> 0x0034 }
    L_0x0014:
        r0 = r2.length;	 Catch:{ all -> 0x0032 }
        r4 = 0;	 Catch:{ all -> 0x0032 }
        r0 = r6.read(r2, r4, r0);	 Catch:{ all -> 0x0032 }
        r5 = -1;	 Catch:{ all -> 0x0032 }
        if (r0 == r5) goto L_0x0021;	 Catch:{ all -> 0x0032 }
    L_0x001d:
        r3.write(r2, r4, r0);	 Catch:{ all -> 0x0032 }
        goto L_0x0014;	 Catch:{ all -> 0x0032 }
    L_0x0021:
        r3.flush();	 Catch:{ all -> 0x0032 }
        r0 = r3.toByteArray();	 Catch:{ all -> 0x0032 }
        r3.close();	 Catch:{ Exception -> 0x002b }
    L_0x002b:
        r6.close();	 Catch:{ Exception -> 0x002e }
    L_0x002e:
        r1.close();	 Catch:{ Exception -> 0x0031 }
    L_0x0031:
        return r0;
    L_0x0032:
        r0 = move-exception;
        goto L_0x0040;
    L_0x0034:
        r2 = move-exception;
        r3 = r0;
        r0 = r2;
        goto L_0x0040;
    L_0x0038:
        r6 = move-exception;
        r3 = r0;
        goto L_0x003e;
    L_0x003b:
        r6 = move-exception;
        r1 = r0;
        r3 = r1;
    L_0x003e:
        r0 = r6;
        r6 = r3;
    L_0x0040:
        r3.close();	 Catch:{ Exception -> 0x0043 }
    L_0x0043:
        r6.close();	 Catch:{ Exception -> 0x0046 }
    L_0x0046:
        r1.close();	 Catch:{ Exception -> 0x0049 }
    L_0x0049:
        goto L_0x004b;
    L_0x004a:
        throw r0;
    L_0x004b:
        goto L_0x004a;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.encrypt.c.b(byte[]):byte[]");
    }
}
