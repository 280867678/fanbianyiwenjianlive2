package com.youdao.sdk.app.other;

import java.util.concurrent.atomic.AtomicLong;

public class z {
    private static final AtomicLong a = new AtomicLong(1);

    public static java.lang.String a(java.lang.String r7) {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "SHA-1";	 Catch:{ Exception -> 0x003e }
        r1 = java.security.MessageDigest.getInstance(r1);	 Catch:{ Exception -> 0x003e }
        r2 = "UTF-8";	 Catch:{ Exception -> 0x003e }
        r7 = r7.getBytes(r2);	 Catch:{ Exception -> 0x003e }
        r2 = r7.length;	 Catch:{ Exception -> 0x003e }
        r3 = 0;	 Catch:{ Exception -> 0x003e }
        r1.update(r7, r3, r2);	 Catch:{ Exception -> 0x003e }
        r7 = r1.digest();	 Catch:{ Exception -> 0x003e }
        r1 = r7.length;	 Catch:{ Exception -> 0x003e }
        r2 = 0;	 Catch:{ Exception -> 0x003e }
    L_0x001c:
        if (r2 >= r1) goto L_0x0035;	 Catch:{ Exception -> 0x003e }
    L_0x001e:
        r4 = r7[r2];	 Catch:{ Exception -> 0x003e }
        r5 = "%02X";	 Catch:{ Exception -> 0x003e }
        r6 = 1;	 Catch:{ Exception -> 0x003e }
        r6 = new java.lang.Object[r6];	 Catch:{ Exception -> 0x003e }
        r4 = java.lang.Byte.valueOf(r4);	 Catch:{ Exception -> 0x003e }
        r6[r3] = r4;	 Catch:{ Exception -> 0x003e }
        r4 = java.lang.String.format(r5, r6);	 Catch:{ Exception -> 0x003e }
        r0.append(r4);	 Catch:{ Exception -> 0x003e }
        r2 = r2 + 1;	 Catch:{ Exception -> 0x003e }
        goto L_0x001c;	 Catch:{ Exception -> 0x003e }
    L_0x0035:
        r7 = r0.toString();	 Catch:{ Exception -> 0x003e }
        r7 = r7.toLowerCase();	 Catch:{ Exception -> 0x003e }
        return r7;
    L_0x003e:
        r7 = "";
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.other.z.a(java.lang.String):java.lang.String");
    }
}
