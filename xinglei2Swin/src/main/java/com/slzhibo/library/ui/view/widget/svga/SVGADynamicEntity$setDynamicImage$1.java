package com.slzhibo.library.ui.view.widget.svga;

import android.os.Handler;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class SVGADynamicEntity$setDynamicImage$1 implements Runnable {
    final /* synthetic */ String $forKey;
    final /* synthetic */ Handler $handler;
    final /* synthetic */ String $url;
    final /* synthetic */ SVGADynamicEntity this$0;

    SVGADynamicEntity$setDynamicImage$1(SVGADynamicEntity sVGADynamicEntity, String str, Handler handler, String str2) {
        this.this$0 = sVGADynamicEntity;
        this.$url = str;
        this.$handler = handler;
        this.$forKey = str2;
    }

    public final void run() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = new java.net.URL;
        r1 = r6.$url;
        r0.<init>(r1);
        r0 = r0.openConnection();
        r1 = r0 instanceof java.net.HttpURLConnection;
        r2 = 0;
        if (r1 != 0) goto L_0x0011;
    L_0x0010:
        r0 = r2;
    L_0x0011:
        r0 = (java.net.HttpURLConnection) r0;
        if (r0 == 0) goto L_0x0053;
    L_0x0015:
        r1 = 20000; // 0x4e20 float:2.8026E-41 double:9.8813E-320;
        r0.setConnectTimeout(r1);	 Catch:{ Exception -> 0x004a }
        r1 = "GET";	 Catch:{ Exception -> 0x004a }
        r0.setRequestMethod(r1);	 Catch:{ Exception -> 0x004a }
        r0.connect();	 Catch:{ Exception -> 0x004a }
        r1 = r0.getInputStream();	 Catch:{ Exception -> 0x004a }
        r3 = android.graphics.BitmapFactory.decodeStream(r1);	 Catch:{ all -> 0x0041 }
        if (r3 == 0) goto L_0x003a;	 Catch:{ all -> 0x0041 }
    L_0x002c:
        r4 = r6.$handler;	 Catch:{ all -> 0x0041 }
        r5 = new com.slzhibo.library.ui.view.widget.svga.SVGADynamicEntity$setDynamicImage$1$$special$$inlined$let$lambda$2;	 Catch:{ all -> 0x0041 }
        r5.<init>(r3, r6);	 Catch:{ all -> 0x0041 }
        r3 = r4.post(r5);	 Catch:{ all -> 0x0041 }
        java.lang.Boolean.valueOf(r3);	 Catch:{ all -> 0x0041 }
    L_0x003a:
        kotlin.io.CloseableKt.closeFinally(r1, r2);	 Catch:{ Exception -> 0x004a }
    L_0x003d:
        r0.disconnect();	 Catch:{ all -> 0x0053 }
        goto L_0x0053;
    L_0x0041:
        r2 = move-exception;
        throw r2;	 Catch:{ all -> 0x0043 }
    L_0x0043:
        r3 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r1, r2);	 Catch:{ Exception -> 0x004a }
        throw r3;	 Catch:{ Exception -> 0x004a }
    L_0x0048:
        r1 = move-exception;
        goto L_0x004f;
    L_0x004a:
        r1 = move-exception;
        r1.printStackTrace();	 Catch:{ all -> 0x0048 }
        goto L_0x003d;
    L_0x004f:
        r0.disconnect();	 Catch:{ all -> 0x0052 }
    L_0x0052:
        throw r1;
    L_0x0053:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.SVGADynamicEntity$setDynamicImage$1.run():void");
    }
}
