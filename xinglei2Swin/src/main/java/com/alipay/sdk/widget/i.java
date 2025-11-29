package com.alipay.sdk.widget;

import android.webkit.DownloadListener;

class i implements DownloadListener {
    final /* synthetic */ h a;

    i(h hVar) {
        this.a = hVar;
    }

    public void onDownloadStart(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, long r5) {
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
        r0 = this;
        r1 = android.net.Uri.parse(r1);	 Catch:{ all -> 0x0017 }
        r2 = new android.content.Intent;	 Catch:{ all -> 0x0017 }
        r3 = "android.intent.action.VIEW";	 Catch:{ all -> 0x0017 }
        r2.<init>(r3, r1);	 Catch:{ all -> 0x0017 }
        r1 = 268435456; // 0x10000000 float:2.5243549E-29 double:1.32624737E-315;	 Catch:{ all -> 0x0017 }
        r2.setFlags(r1);	 Catch:{ all -> 0x0017 }
        r1 = r0.a;	 Catch:{ all -> 0x0017 }
        r1 = r1.a;	 Catch:{ all -> 0x0017 }
        r1.startActivity(r2);	 Catch:{ all -> 0x0017 }
    L_0x0017:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.widget.i.onDownloadStart(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long):void");
    }
}
