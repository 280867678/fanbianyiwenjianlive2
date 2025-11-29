package com.alipay.security.mobile.module.d;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

public final class d {
    private static String a = "";
    private static String b = "";
    private static String c = "";

    public static synchronized void a(String str) {
        synchronized (d.class) {
            List arrayList = new ArrayList();
            arrayList.add(str);
            a(arrayList);
        }
    }

    public static synchronized void a(String str, String str2, String str3) {
        synchronized (d.class) {
            a = str;
            b = str2;
            c = str3;
        }
    }

    public static synchronized void a(Throwable th) {
        synchronized (d.class) {
            Object obj;
            List arrayList = new ArrayList();
            if (th != null) {
                Writer stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                obj = stringWriter.toString();
            } else {
                obj = "";
            }
            arrayList.add(obj);
            a(arrayList);
        }
    }

    private static synchronized void a(java.util.List<java.lang.String> r7) {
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
        r0 = com.alipay.security.mobile.module.d.d.class;
        monitor-enter(r0);
        r1 = b;	 Catch:{ all -> 0x0098 }
        r1 = com.alipay.security.mobile.module.a.a.a(r1);	 Catch:{ all -> 0x0098 }
        if (r1 != 0) goto L_0x0096;	 Catch:{ all -> 0x0098 }
    L_0x000b:
        r1 = c;	 Catch:{ all -> 0x0098 }
        r1 = com.alipay.security.mobile.module.a.a.a(r1);	 Catch:{ all -> 0x0098 }
        if (r1 == 0) goto L_0x0015;	 Catch:{ all -> 0x0098 }
    L_0x0013:
        goto L_0x0096;	 Catch:{ all -> 0x0098 }
    L_0x0015:
        r1 = new java.lang.StringBuffer;	 Catch:{ all -> 0x0098 }
        r1.<init>();	 Catch:{ all -> 0x0098 }
        r2 = c;	 Catch:{ all -> 0x0098 }
        r1.append(r2);	 Catch:{ all -> 0x0098 }
        r7 = r7.iterator();	 Catch:{ all -> 0x0098 }
    L_0x0023:
        r2 = r7.hasNext();	 Catch:{ all -> 0x0098 }
        if (r2 == 0) goto L_0x0041;	 Catch:{ all -> 0x0098 }
    L_0x0029:
        r2 = r7.next();	 Catch:{ all -> 0x0098 }
        r2 = (java.lang.String) r2;	 Catch:{ all -> 0x0098 }
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0098 }
        r4 = ", ";	 Catch:{ all -> 0x0098 }
        r3.<init>(r4);	 Catch:{ all -> 0x0098 }
        r3.append(r2);	 Catch:{ all -> 0x0098 }
        r2 = r3.toString();	 Catch:{ all -> 0x0098 }
        r1.append(r2);	 Catch:{ all -> 0x0098 }
        goto L_0x0023;	 Catch:{ all -> 0x0098 }
    L_0x0041:
        r7 = "\n";	 Catch:{ all -> 0x0098 }
        r1.append(r7);	 Catch:{ all -> 0x0098 }
        r7 = new java.io.File;	 Catch:{ Exception -> 0x0094 }
        r2 = a;	 Catch:{ Exception -> 0x0094 }
        r7.<init>(r2);	 Catch:{ Exception -> 0x0094 }
        r2 = r7.exists();	 Catch:{ Exception -> 0x0094 }
        if (r2 != 0) goto L_0x0056;	 Catch:{ Exception -> 0x0094 }
    L_0x0053:
        r7.mkdirs();	 Catch:{ Exception -> 0x0094 }
    L_0x0056:
        r7 = new java.io.File;	 Catch:{ Exception -> 0x0094 }
        r2 = a;	 Catch:{ Exception -> 0x0094 }
        r3 = b;	 Catch:{ Exception -> 0x0094 }
        r7.<init>(r2, r3);	 Catch:{ Exception -> 0x0094 }
        r2 = r7.exists();	 Catch:{ Exception -> 0x0094 }
        if (r2 != 0) goto L_0x0068;	 Catch:{ Exception -> 0x0094 }
    L_0x0065:
        r7.createNewFile();	 Catch:{ Exception -> 0x0094 }
    L_0x0068:
        r2 = r7.length();	 Catch:{ Exception -> 0x0094 }
        r4 = r1.length();	 Catch:{ Exception -> 0x0094 }
        r4 = (long) r4;	 Catch:{ Exception -> 0x0094 }
        r4 = r4 + r2;	 Catch:{ Exception -> 0x0094 }
        r2 = 51200; // 0xc800 float:7.1746E-41 double:2.5296E-319;	 Catch:{ Exception -> 0x0094 }
        r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1));	 Catch:{ Exception -> 0x0094 }
        if (r6 > 0) goto L_0x0080;	 Catch:{ Exception -> 0x0094 }
    L_0x0079:
        r2 = new java.io.FileWriter;	 Catch:{ Exception -> 0x0094 }
        r3 = 1;	 Catch:{ Exception -> 0x0094 }
        r2.<init>(r7, r3);	 Catch:{ Exception -> 0x0094 }
        goto L_0x0085;	 Catch:{ Exception -> 0x0094 }
    L_0x0080:
        r2 = new java.io.FileWriter;	 Catch:{ Exception -> 0x0094 }
        r2.<init>(r7);	 Catch:{ Exception -> 0x0094 }
    L_0x0085:
        r7 = r1.toString();	 Catch:{ Exception -> 0x0094 }
        r2.write(r7);	 Catch:{ Exception -> 0x0094 }
        r2.flush();	 Catch:{ Exception -> 0x0094 }
        r2.close();	 Catch:{ Exception -> 0x0094 }
        monitor-exit(r0);
        return;
    L_0x0094:
        monitor-exit(r0);
        return;
    L_0x0096:
        monitor-exit(r0);
        return;
    L_0x0098:
        r7 = move-exception;
        monitor-exit(r0);
        goto L_0x009c;
    L_0x009b:
        throw r7;
    L_0x009c:
        goto L_0x009b;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.d.d.a(java.util.List):void");
    }
}
