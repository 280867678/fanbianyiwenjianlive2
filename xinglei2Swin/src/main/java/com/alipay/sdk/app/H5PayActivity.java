package com.alipay.sdk.app;

import android.app.Activity;
import android.content.res.Configuration;
import com.alipay.sdk.util.c;
import com.alipay.sdk.widget.g;
import com.alipay.sdk.widget.h;

public class H5PayActivity extends Activity {
    private g a;
    private String b;
    private String c;
    private String d;
    private String e;
    private boolean f;
    private String g;

    protected void onCreate(android.os.Bundle r5) {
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
        r4.b();
        super.onCreate(r5);
        r5 = r4.getIntent();	 Catch:{ Exception -> 0x00c2 }
        r5 = com.alipay.sdk.sys.a.a.a(r5);	 Catch:{ Exception -> 0x00c2 }
        if (r5 != 0) goto L_0x0014;	 Catch:{ Exception -> 0x00c2 }
    L_0x0010:
        r4.finish();	 Catch:{ Exception -> 0x00c2 }
        return;
    L_0x0014:
        r0 = com.alipay.sdk.data.a.j();
        r0 = r0.b();
        if (r0 != 0) goto L_0x0023;
    L_0x001e:
        r0 = 1;
        r4.setRequestedOrientation(r0);
        goto L_0x0027;
    L_0x0023:
        r0 = 3;
        r4.setRequestedOrientation(r0);
    L_0x0027:
        r0 = r4.getIntent();	 Catch:{ Exception -> 0x00be }
        r0 = r0.getExtras();	 Catch:{ Exception -> 0x00be }
        r1 = "url";	 Catch:{ Exception -> 0x00be }
        r2 = 0;	 Catch:{ Exception -> 0x00be }
        r1 = r0.getString(r1, r2);	 Catch:{ Exception -> 0x00be }
        r4.b = r1;	 Catch:{ Exception -> 0x00be }
        r1 = r4.b;	 Catch:{ Exception -> 0x00be }
        r1 = com.alipay.sdk.util.n.d(r1);	 Catch:{ Exception -> 0x00be }
        if (r1 != 0) goto L_0x0044;	 Catch:{ Exception -> 0x00be }
    L_0x0040:
        r4.finish();	 Catch:{ Exception -> 0x00be }
        return;	 Catch:{ Exception -> 0x00be }
    L_0x0044:
        r1 = "cookie";	 Catch:{ Exception -> 0x00be }
        r1 = r0.getString(r1, r2);	 Catch:{ Exception -> 0x00be }
        r4.d = r1;	 Catch:{ Exception -> 0x00be }
        r1 = "method";	 Catch:{ Exception -> 0x00be }
        r1 = r0.getString(r1, r2);	 Catch:{ Exception -> 0x00be }
        r4.c = r1;	 Catch:{ Exception -> 0x00be }
        r1 = "title";	 Catch:{ Exception -> 0x00be }
        r1 = r0.getString(r1, r2);	 Catch:{ Exception -> 0x00be }
        r4.e = r1;	 Catch:{ Exception -> 0x00be }
        r1 = "version";	 Catch:{ Exception -> 0x00be }
        r2 = "v1";	 Catch:{ Exception -> 0x00be }
        r1 = r0.getString(r1, r2);	 Catch:{ Exception -> 0x00be }
        r4.g = r1;	 Catch:{ Exception -> 0x00be }
        r1 = "backisexit";	 Catch:{ Exception -> 0x00be }
        r2 = 0;	 Catch:{ Exception -> 0x00be }
        r0 = r0.getBoolean(r1, r2);	 Catch:{ Exception -> 0x00be }
        r4.f = r0;	 Catch:{ Exception -> 0x00be }
        r0 = "v2";	 Catch:{ all -> 0x00b2 }
        r1 = r4.g;	 Catch:{ all -> 0x00b2 }
        r0 = r0.equals(r1);	 Catch:{ all -> 0x00b2 }
        if (r0 == 0) goto L_0x0095;	 Catch:{ all -> 0x00b2 }
    L_0x007c:
        r0 = new com.alipay.sdk.widget.j;	 Catch:{ all -> 0x00b2 }
        r0.<init>(r4, r5);	 Catch:{ all -> 0x00b2 }
        r4.setContentView(r0);	 Catch:{ all -> 0x00b2 }
        r1 = r4.e;	 Catch:{ all -> 0x00b2 }
        r2 = r4.c;	 Catch:{ all -> 0x00b2 }
        r3 = r4.f;	 Catch:{ all -> 0x00b2 }
        r0.a(r1, r2, r3);	 Catch:{ all -> 0x00b2 }
        r1 = r4.b;	 Catch:{ all -> 0x00b2 }
        r0.a(r1);	 Catch:{ all -> 0x00b2 }
        r4.a = r0;	 Catch:{ all -> 0x00b2 }
        goto L_0x00b1;	 Catch:{ all -> 0x00b2 }
    L_0x0095:
        r0 = new com.alipay.sdk.widget.h;	 Catch:{ all -> 0x00b2 }
        r0.<init>(r4, r5);	 Catch:{ all -> 0x00b2 }
        r4.a = r0;	 Catch:{ all -> 0x00b2 }
        r0 = r4.a;	 Catch:{ all -> 0x00b2 }
        r4.setContentView(r0);	 Catch:{ all -> 0x00b2 }
        r0 = r4.a;	 Catch:{ all -> 0x00b2 }
        r1 = r4.b;	 Catch:{ all -> 0x00b2 }
        r2 = r4.d;	 Catch:{ all -> 0x00b2 }
        r0.a(r1, r2);	 Catch:{ all -> 0x00b2 }
        r0 = r4.a;	 Catch:{ all -> 0x00b2 }
        r1 = r4.b;	 Catch:{ all -> 0x00b2 }
        r0.a(r1);	 Catch:{ all -> 0x00b2 }
    L_0x00b1:
        return;
    L_0x00b2:
        r0 = move-exception;
        r1 = "biz";
        r2 = "GetInstalledAppEx";
        com.alipay.sdk.app.statistic.a.a(r5, r1, r2, r0);
        r4.finish();
        return;
    L_0x00be:
        r4.finish();
        return;
    L_0x00c2:
        r4.finish();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.H5PayActivity.onCreate(android.os.Bundle):void");
    }

    private void b() {
        try {
            super.requestWindowFeature(1);
        } catch (Throwable th) {
            c.a(th);
        }
    }

    public void onBackPressed() {
        g gVar = this.a;
        if (gVar instanceof h) {
            gVar.b();
            return;
        }
        if (!gVar.b()) {
            super.onBackPressed();
        }
        j.a(j.c());
        finish();
    }

    public void finish() {
        a();
        super.finish();
    }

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
        r0 = com.alipay.sdk.app.PayTask.a;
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
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.H5PayActivity.a():void");
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    protected void onDestroy() {
        super.onDestroy();
        g gVar = this.a;
        if (gVar != null) {
            gVar.a();
        }
    }

    public void setRequestedOrientation(int r4) {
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
        super.setRequestedOrientation(r4);	 Catch:{ all -> 0x0004 }
        goto L_0x0014;
    L_0x0004:
        r4 = move-exception;
        r0 = r3.getIntent();	 Catch:{ all -> 0x0014 }
        r0 = com.alipay.sdk.sys.a.a.a(r0);	 Catch:{ all -> 0x0014 }
        r1 = "biz";	 Catch:{ all -> 0x0014 }
        r2 = "H5PayDataAnalysisError";	 Catch:{ all -> 0x0014 }
        com.alipay.sdk.app.statistic.a.a(r0, r1, r2, r4);	 Catch:{ all -> 0x0014 }
    L_0x0014:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.H5PayActivity.setRequestedOrientation(int):void");
    }
}
