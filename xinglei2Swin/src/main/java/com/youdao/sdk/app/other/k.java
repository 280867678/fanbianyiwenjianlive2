package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.common.DownloadTask.DownloadTaskListener;

public final class k implements Runnable {
    final /* synthetic */ Iterable a;
    final /* synthetic */ Context b;
    final /* synthetic */ DownloadTaskListener c;

    public k(Iterable iterable, Context context, DownloadTaskListener downloadTaskListener) {
        this.a = iterable;
        this.b = context;
        this.c = downloadTaskListener;
    }

    public void run() {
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
        r0 = r6.a;
        r0 = r0.iterator();
    L_0x0006:
        r1 = r0.hasNext();
        if (r1 == 0) goto L_0x003e;
    L_0x000c:
        r1 = r0.next();
        r1 = (java.lang.String) r1;
        r2 = r6.b;	 Catch:{ Exception -> 0x0029 }
        r2 = com.youdao.sdk.common.HttpClient.initializeHttpGet(r1, r2);	 Catch:{ Exception -> 0x0029 }
        r3 = new com.youdao.sdk.common.DownloadTask;	 Catch:{ Exception -> 0x0029 }
        r4 = r6.c;	 Catch:{ Exception -> 0x0029 }
        r3.<init>(r4);	 Catch:{ Exception -> 0x0029 }
        r4 = 1;	 Catch:{ Exception -> 0x0029 }
        r4 = new org.apache.http.client.methods.HttpUriRequest[r4];	 Catch:{ Exception -> 0x0029 }
        r5 = 0;	 Catch:{ Exception -> 0x0029 }
        r4[r5] = r2;	 Catch:{ Exception -> 0x0029 }
        com.youdao.sdk.common.util.AsyncTasks.safeExecuteOnExecutor(r3, r4);	 Catch:{ Exception -> 0x0029 }
        goto L_0x0006;
    L_0x0029:
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Failed to hit tracking endpoint: ";
        r2.append(r3);
        r2.append(r1);
        r1 = r2.toString();
        com.youdao.sdk.common.YouDaoLog.d(r1);
        goto L_0x0006;
    L_0x003e:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.other.k.run():void");
    }
}
