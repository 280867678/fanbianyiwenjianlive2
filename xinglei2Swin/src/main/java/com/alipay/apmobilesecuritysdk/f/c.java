package com.alipay.apmobilesecuritysdk.f;

final class c implements Runnable {
    final /* synthetic */ b a;

    c(b bVar) {
        this.a = bVar;
    }

    public final void run() {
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
        r3 = this;
        r0 = 0;
        android.os.Process.setThreadPriority(r0);	 Catch:{ Exception -> 0x002b, all -> 0x0031 }
    L_0x0004:
        r1 = r3.a;	 Catch:{ Exception -> 0x002b, all -> 0x0031 }
        r1 = r1.c;	 Catch:{ Exception -> 0x002b, all -> 0x0031 }
        r1 = r1.isEmpty();	 Catch:{ Exception -> 0x002b, all -> 0x0031 }
        if (r1 != 0) goto L_0x002b;	 Catch:{ Exception -> 0x002b, all -> 0x0031 }
    L_0x0010:
        r1 = r3.a;	 Catch:{ Exception -> 0x002b, all -> 0x0031 }
        r1 = r1.c;	 Catch:{ Exception -> 0x002b, all -> 0x0031 }
        r1 = r1.get(r0);	 Catch:{ Exception -> 0x002b, all -> 0x0031 }
        r1 = (java.lang.Runnable) r1;	 Catch:{ Exception -> 0x002b, all -> 0x0031 }
        r2 = r3.a;	 Catch:{ Exception -> 0x002b, all -> 0x0031 }
        r2 = r2.c;	 Catch:{ Exception -> 0x002b, all -> 0x0031 }
        r2.remove(r0);	 Catch:{ Exception -> 0x002b, all -> 0x0031 }
        if (r1 == 0) goto L_0x0004;	 Catch:{ Exception -> 0x002b, all -> 0x0031 }
    L_0x0027:
        r1.run();	 Catch:{ Exception -> 0x002b, all -> 0x0031 }
        goto L_0x0004;
    L_0x002b:
        r0 = r3.a;
        r0.b = null;
        return;
    L_0x0031:
        r0 = move-exception;
        r1 = r3.a;
        r1.b = null;
        goto L_0x0039;
    L_0x0038:
        throw r0;
    L_0x0039:
        goto L_0x0038;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.f.c.run():void");
    }
}
