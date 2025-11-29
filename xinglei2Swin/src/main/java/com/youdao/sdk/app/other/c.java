package com.youdao.sdk.app.other;

import com.youdao.sdk.app.HttpHelper.HttpJsonListener;
import java.util.Map;

public final class c implements Runnable {
    final /* synthetic */ Map a;
    final /* synthetic */ String b;
    final /* synthetic */ int c;
    final /* synthetic */ HttpJsonListener d;

    public void run() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Can't find block by offset: 0x007d in list []
	at jadx.core.utils.BlockUtils.getBlockByOffset(BlockUtils.java:43)
	at jadx.core.dex.instructions.IfNode.initBlocks(IfNode.java:60)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.initBlocksInIfNodes(BlockFinish.java:48)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.visit(BlockFinish.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r5 = this;
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = r5.a;
        r1 = r1.entrySet();
        r1 = r1.iterator();
    L_0x000f:
        r2 = r1.hasNext();
        if (r2 == 0) goto L_0x0032;
    L_0x0015:
        r2 = r1.next();
        r2 = (java.util.Map.Entry) r2;
        r3 = r2.getKey();
        r3 = (java.lang.String) r3;
        r2 = r2.getValue();
        r2 = (java.lang.String) r2;
        if (r2 == 0) goto L_0x000f;
    L_0x0029:
        r4 = new org.apache.http.message.BasicNameValuePair;
        r4.<init>(r3, r2);
        r0.add(r4);
        goto L_0x000f;
    L_0x0032:
        r1 = new org.apache.http.client.methods.HttpPost;
        r2 = r5.b;
        r1.<init>(r2);
        r2 = "Content-Type";
        r3 = "application/x-www-form-urlencoded; charset=utf-8";
        r1.setHeader(r2, r3);
        r2 = 0;
        r3 = new org.apache.http.client.entity.UrlEncodedFormEntity;	 Catch:{ Exception -> 0x006b, all -> 0x0069 }
        r4 = "utf-8";	 Catch:{ Exception -> 0x006b, all -> 0x0069 }
        r3.<init>(r0, r4);	 Catch:{ Exception -> 0x006b, all -> 0x0069 }
        r1.setEntity(r3);	 Catch:{ Exception -> 0x006b, all -> 0x0069 }
        r0 = r5.c;	 Catch:{ Exception -> 0x006b, all -> 0x0069 }
        r2 = com.youdao.sdk.common.HttpClient.getHttpClient(r0);	 Catch:{ Exception -> 0x006b, all -> 0x0069 }
        r0 = r2.execute(r1);	 Catch:{ Exception -> 0x006b, all -> 0x0069 }
        r1 = new com.youdao.sdk.common.DownloadResponse;	 Catch:{ Exception -> 0x006b, all -> 0x0069 }
        r1.<init>(r0);	 Catch:{ Exception -> 0x006b, all -> 0x0069 }
        if (r2 == 0) goto L_0x005f;
    L_0x005c:
        r2.close();
    L_0x005f:
        r0 = r5.d;
        r1 = com.youdao.sdk.common.HttpResponses.asResponseString(r1);
        r0.onResult(r1);
        return;
    L_0x0069:
        r0 = move-exception;
        goto L_0x007e;
    L_0x006b:
        r0 = move-exception;
        r1 = "Download task threw an internal exception";	 Catch:{ Exception -> 0x006b, all -> 0x0069 }
        com.youdao.sdk.common.YouDaoLog.e(r1, r0);	 Catch:{ Exception -> 0x006b, all -> 0x0069 }
        r0 = r5.d;	 Catch:{ Exception -> 0x006b, all -> 0x0069 }
        r1 = com.youdao.sdk.app.HttpErrorCode.REQUEST_ERROR;	 Catch:{ Exception -> 0x006b, all -> 0x0069 }
        r0.onError(r1);	 Catch:{ Exception -> 0x006b, all -> 0x0069 }
        if (r2 == 0) goto L_0x007d;
    L_0x007a:
        r2.close();
    L_0x007d:
        return;
    L_0x007e:
        if (r2 == 0) goto L_0x0083;
    L_0x0080:
        r2.close();
    L_0x0083:
        goto L_0x0085;
    L_0x0084:
        throw r0;
    L_0x0085:
        goto L_0x0084;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.other.c.run():void");
    }

    public c(Map map, String str, int i, HttpJsonListener httpJsonListener) {
        this.a = map;
        this.b = str;
        this.c = i;
        this.d = httpJsonListener;
    }
}
