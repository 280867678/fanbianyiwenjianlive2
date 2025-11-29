package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.common.DownloadTask.DownloadTaskListener;
import java.util.Map;

public final class m implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ Context b;
    final /* synthetic */ Map c;
    final /* synthetic */ DownloadTaskListener d;

    public m(String str, Context context, Map map, DownloadTaskListener downloadTaskListener) {
        this.a = str;
        this.b = context;
        this.c = map;
        this.d = downloadTaskListener;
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
        r4 = this;
        r0 = r4.a;	 Catch:{ Exception -> 0x0027 }
        r1 = r4.b;	 Catch:{ Exception -> 0x0027 }
        r0 = com.youdao.sdk.common.HttpClient.initializeHttpPost(r0, r1);	 Catch:{ Exception -> 0x0027 }
        r1 = r4.c;	 Catch:{ Exception -> 0x0027 }
        r1 = com.youdao.sdk.app.other.q.a(r1);	 Catch:{ Exception -> 0x0027 }
        r2 = new org.apache.http.client.entity.UrlEncodedFormEntity;	 Catch:{ Exception -> 0x0027 }
        r2.<init>(r1);	 Catch:{ Exception -> 0x0027 }
        r0.setEntity(r2);	 Catch:{ Exception -> 0x0027 }
        r1 = new com.youdao.sdk.common.DownloadTask;	 Catch:{ Exception -> 0x0027 }
        r2 = r4.d;	 Catch:{ Exception -> 0x0027 }
        r1.<init>(r2);	 Catch:{ Exception -> 0x0027 }
        r2 = 1;	 Catch:{ Exception -> 0x0027 }
        r2 = new org.apache.http.client.methods.HttpUriRequest[r2];	 Catch:{ Exception -> 0x0027 }
        r3 = 0;	 Catch:{ Exception -> 0x0027 }
        r2[r3] = r0;	 Catch:{ Exception -> 0x0027 }
        com.youdao.sdk.common.util.AsyncTasks.safeExecuteOnExecutor(r1, r2);	 Catch:{ Exception -> 0x0027 }
        goto L_0x003d;
    L_0x0027:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Failed to hit tracking endpoint: ";
        r0.append(r1);
        r1 = r4.a;
        r0.append(r1);
        r0 = r0.toString();
        com.youdao.sdk.common.YouDaoLog.d(r0);
    L_0x003d:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.other.m.run():void");
    }
}
