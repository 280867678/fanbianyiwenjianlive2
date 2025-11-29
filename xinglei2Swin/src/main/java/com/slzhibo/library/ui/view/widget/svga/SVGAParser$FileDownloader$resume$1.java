package com.slzhibo.library.ui.view.widget.svga;

import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref.BooleanRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class SVGAParser$FileDownloader$resume$1 implements Runnable {
    final /* synthetic */ BooleanRef $cancelled;
    final /* synthetic */ Function1 $complete;
    final /* synthetic */ Function1 $failure;
    final /* synthetic */ URL $url;
    final /* synthetic */ SVGAParser$FileDownloader this$0;

    SVGAParser$FileDownloader$resume$1(SVGAParser$FileDownloader sVGAParser$FileDownloader, URL url, BooleanRef booleanRef, Function1 function1, Function1 function12) {
        this.this$0 = sVGAParser$FileDownloader;
        this.$url = url;
        this.$cancelled = booleanRef;
        this.$complete = function1;
        this.$failure = function12;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
        r10 = this;
        r0 = "SVGAParser";
        r1 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ Exception -> 0x00b5 }
        r2 = "================ svga file download start ================";
        r1.info(r0, r2);	 Catch:{ Exception -> 0x00b5 }
        r1 = android.net.http.HttpResponseCache.getInstalled();	 Catch:{ Exception -> 0x00b5 }
        if (r1 != 0) goto L_0x0025;
    L_0x000f:
        r1 = r10.this$0;	 Catch:{ Exception -> 0x00b5 }
        r1 = r1.getNoCache();	 Catch:{ Exception -> 0x00b5 }
        if (r1 != 0) goto L_0x0025;
    L_0x0017:
        r1 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ Exception -> 0x00b5 }
        r2 = "SVGAParser can not handle cache before install HttpResponseCache. see https://github.com/yyued/SVGAPlayer-Android#cache";
        r1.error(r0, r2);	 Catch:{ Exception -> 0x00b5 }
        r1 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ Exception -> 0x00b5 }
        r2 = "在配置 HttpResponseCache 前 SVGAParser 无法缓存. 查看 https://github.com/yyued/SVGAPlayer-Android#cache ";
        r1.error(r0, r2);	 Catch:{ Exception -> 0x00b5 }
    L_0x0025:
        r1 = r10.$url;	 Catch:{ Exception -> 0x00b5 }
        r1 = r1.openConnection();	 Catch:{ Exception -> 0x00b5 }
        r2 = r1 instanceof java.net.HttpURLConnection;	 Catch:{ Exception -> 0x00b5 }
        r3 = 0;
        if (r2 != 0) goto L_0x0031;
    L_0x0030:
        r1 = r3;
    L_0x0031:
        r1 = (java.net.HttpURLConnection) r1;	 Catch:{ Exception -> 0x00b5 }
        if (r1 == 0) goto L_0x00df;
    L_0x0035:
        r2 = 20000; // 0x4e20 float:2.8026E-41 double:9.8813E-320;
        r1.setConnectTimeout(r2);	 Catch:{ Exception -> 0x00b5 }
        r2 = "GET";
        r1.setRequestMethod(r2);	 Catch:{ Exception -> 0x00b5 }
        r1.connect();	 Catch:{ Exception -> 0x00b5 }
        r1 = r1.getInputStream();	 Catch:{ Exception -> 0x00b5 }
        r2 = new java.io.ByteArrayOutputStream;	 Catch:{ all -> 0x00ae }
        r2.<init>();	 Catch:{ all -> 0x00ae }
        r4 = 4096; // 0x1000 float:5.74E-42 double:2.0237E-320;
        r5 = new byte[r4];	 Catch:{ all -> 0x00a7 }
    L_0x004f:
        r6 = r10.$cancelled;	 Catch:{ all -> 0x00a7 }
        r6 = r6.element;	 Catch:{ all -> 0x00a7 }
        r7 = "================ svga file download canceled ================";
        if (r6 == 0) goto L_0x005d;
    L_0x0057:
        r4 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ all -> 0x00a7 }
        r4.warn(r0, r7);	 Catch:{ all -> 0x00a7 }
        goto L_0x0065;
    L_0x005d:
        r6 = 0;
        r8 = r1.read(r5, r6, r4);	 Catch:{ all -> 0x00a7 }
        r9 = -1;
        if (r8 != r9) goto L_0x00a3;
    L_0x0065:
        r4 = r10.$cancelled;	 Catch:{ all -> 0x00a7 }
        r4 = r4.element;	 Catch:{ all -> 0x00a7 }
        if (r4 == 0) goto L_0x0077;
    L_0x006b:
        r4 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ all -> 0x00a7 }
        r4.warn(r0, r7);	 Catch:{ all -> 0x00a7 }
        kotlin.io.CloseableKt.closeFinally(r2, r3);	 Catch:{ all -> 0x00ae }
        kotlin.io.CloseableKt.closeFinally(r1, r3);	 Catch:{ Exception -> 0x00b5 }
        return;
    L_0x0077:
        r4 = new java.io.ByteArrayInputStream;	 Catch:{ all -> 0x00a7 }
        r5 = r2.toByteArray();	 Catch:{ all -> 0x00a7 }
        r4.<init>(r5);	 Catch:{ all -> 0x00a7 }
        r5 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ all -> 0x009c }
        r6 = "================ svga file download complete ================";
        r5.info(r0, r6);	 Catch:{ all -> 0x009c }
        r5 = r10.$complete;	 Catch:{ all -> 0x009c }
        r5.invoke(r4);	 Catch:{ all -> 0x009c }
        r5 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x009c }
        kotlin.io.CloseableKt.closeFinally(r4, r3);	 Catch:{ all -> 0x00a7 }
        r4 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00a7 }
        kotlin.io.CloseableKt.closeFinally(r2, r3);	 Catch:{ all -> 0x00ae }
        r2 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00ae }
        kotlin.io.CloseableKt.closeFinally(r1, r3);	 Catch:{ Exception -> 0x00b5 }
        goto L_0x00df;
    L_0x009c:
        r3 = move-exception;
        throw r3;	 Catch:{ all -> 0x009e }
    L_0x009e:
        r5 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r4, r3);	 Catch:{ all -> 0x00a7 }
        throw r5;	 Catch:{ all -> 0x00a7 }
    L_0x00a3:
        r2.write(r5, r6, r8);	 Catch:{ all -> 0x00a7 }
        goto L_0x004f;
    L_0x00a7:
        r3 = move-exception;
        throw r3;	 Catch:{ all -> 0x00a9 }
    L_0x00a9:
        r4 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r2, r3);	 Catch:{ all -> 0x00ae }
        throw r4;	 Catch:{ all -> 0x00ae }
    L_0x00ae:
        r2 = move-exception;
        throw r2;	 Catch:{ all -> 0x00b0 }
    L_0x00b0:
        r3 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r1, r2);	 Catch:{ Exception -> 0x00b5 }
        throw r3;	 Catch:{ Exception -> 0x00b5 }
    L_0x00b5:
        r1 = move-exception;
        r2 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;
        r3 = "================ svga file download fail ================";
        r2.error(r0, r3);
        r2 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "error: ";
        r3.append(r4);
        r4 = r1.getMessage();
        r3.append(r4);
        r3 = r3.toString();
        r2.error(r0, r3);
        r1.printStackTrace();
        r0 = r10.$failure;
        r0.invoke(r1);
    L_0x00df:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.SVGAParser$FileDownloader$resume$1.run():void");
    }
}
