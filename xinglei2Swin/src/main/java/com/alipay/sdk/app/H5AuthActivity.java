package com.alipay.sdk.app;

public class H5AuthActivity extends H5PayActivity {
    public void a() {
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
        r2 = this;
        r0 = com.alipay.sdk.app.AuthTask.a;
        monitor-enter(r0);
        r0.notify();	 Catch:{ Exception -> 0x0009 }
        goto L_0x0009;
    L_0x0007:
        r1 = move-exception;
        goto L_0x000b;
    L_0x0009:
        monitor-exit(r0);	 Catch:{ all -> 0x0007 }
        return;	 Catch:{ all -> 0x0007 }
    L_0x000b:
        monitor-exit(r0);	 Catch:{ all -> 0x0007 }
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.H5AuthActivity.a():void");
    }
}
