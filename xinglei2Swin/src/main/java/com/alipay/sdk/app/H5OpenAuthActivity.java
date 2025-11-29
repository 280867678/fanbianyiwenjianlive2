package com.alipay.sdk.app;

public class H5OpenAuthActivity extends H5PayActivity {
    private boolean a = false;

    public void a() {
    }

    public void startActivity(android.content.Intent r5) {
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
        r4 = this;
        r0 = com.alipay.sdk.sys.a.a.a(r5);	 Catch:{ all -> 0x0046 }
        if (r0 != 0) goto L_0x000a;	 Catch:{ all -> 0x0046 }
    L_0x0006:
        r4.finish();	 Catch:{ all -> 0x0046 }
        return;
    L_0x000a:
        super.startActivity(r5);	 Catch:{ all -> 0x0027 }
        if (r5 == 0) goto L_0x0014;
    L_0x000f:
        r5 = r5.getData();
        goto L_0x0015;
    L_0x0014:
        r5 = 0;
    L_0x0015:
        if (r5 == 0) goto L_0x0026;
    L_0x0017:
        r5 = r5.toString();
        r0 = "alipays://platformapi/startapp";
        r5 = r5.startsWith(r0);
        if (r5 == 0) goto L_0x0026;
    L_0x0023:
        r4.finish();
    L_0x0026:
        return;
    L_0x0027:
        r1 = move-exception;
        if (r5 == 0) goto L_0x0039;
    L_0x002a:
        r2 = r5.getData();
        if (r2 == 0) goto L_0x0039;
    L_0x0030:
        r5 = r5.getData();
        r5 = r5.toString();
        goto L_0x003b;
    L_0x0039:
        r5 = "null";
    L_0x003b:
        r2 = "biz";
        r3 = "StartActivityEx";
        com.alipay.sdk.app.statistic.a.a(r0, r2, r3, r1, r5);
        r5 = 1;
        r4.a = r5;
        throw r1;
    L_0x0046:
        r4.finish();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.H5OpenAuthActivity.startActivity(android.content.Intent):void");
    }

    protected void onDestroy() {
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
        r0 = r3.a;
        if (r0 == 0) goto L_0x0015;
    L_0x0004:
        r0 = r3.getIntent();	 Catch:{ all -> 0x0015 }
        r0 = com.alipay.sdk.sys.a.a.a(r0);	 Catch:{ all -> 0x0015 }
        if (r0 == 0) goto L_0x0015;	 Catch:{ all -> 0x0015 }
    L_0x000e:
        r1 = "";	 Catch:{ all -> 0x0015 }
        r2 = r0.p;	 Catch:{ all -> 0x0015 }
        com.alipay.sdk.app.statistic.a.b(r3, r0, r1, r2);	 Catch:{ all -> 0x0015 }
    L_0x0015:
        super.onDestroy();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.H5OpenAuthActivity.onDestroy():void");
    }
}
