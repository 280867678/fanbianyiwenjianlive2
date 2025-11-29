package com.slzhibo.library.ui.view.widget.svga;

import java.io.InputStream;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class SVGAParser$decodeFromInputStream$1 implements Runnable {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ SVGAParser$ParseCompletion $callback;
    final /* synthetic */ boolean $closeInputStream;
    final /* synthetic */ InputStream $inputStream;
    final /* synthetic */ SVGAParser this$0;

    SVGAParser$decodeFromInputStream$1(SVGAParser sVGAParser, InputStream inputStream, String str, SVGAParser$ParseCompletion sVGAParser$ParseCompletion, boolean z) {
        this.this$0 = sVGAParser;
        this.$inputStream = inputStream;
        this.$cacheKey = str;
        this.$callback = sVGAParser$ParseCompletion;
        this.$closeInputStream = z;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
        r6 = this;
        r0 = r6.this$0;	 Catch:{ Exception -> 0x0104 }
        r1 = r6.$inputStream;	 Catch:{ Exception -> 0x0104 }
        r0 = com.slzhibo.library.ui.view.widget.svga.SVGAParser.access$readAsBytes(r0, r1);	 Catch:{ Exception -> 0x0104 }
        if (r0 == 0) goto L_0x00ea;
    L_0x000a:
        r1 = r0.length;	 Catch:{ Exception -> 0x0104 }
        r2 = 4;
        if (r1 <= r2) goto L_0x009c;
    L_0x000e:
        r1 = 0;
        r3 = r0[r1];	 Catch:{ Exception -> 0x0104 }
        r4 = 80;
        if (r3 != r4) goto L_0x009c;
    L_0x0015:
        r3 = 1;
        r4 = r0[r3];	 Catch:{ Exception -> 0x0104 }
        r5 = 75;
        if (r4 != r5) goto L_0x009c;
    L_0x001c:
        r4 = 2;
        r4 = r0[r4];	 Catch:{ Exception -> 0x0104 }
        r5 = 3;
        if (r4 != r5) goto L_0x009c;
    L_0x0022:
        r4 = r0[r5];	 Catch:{ Exception -> 0x0104 }
        if (r4 != r2) goto L_0x009c;
    L_0x0026:
        r2 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ Exception -> 0x0104 }
        r4 = "SVGAParser";
        r5 = "decode from zip file";
        r2.info(r4, r5);	 Catch:{ Exception -> 0x0104 }
        r2 = com.slzhibo.library.ui.view.widget.svga.SVGACache.INSTANCE;	 Catch:{ Exception -> 0x0104 }
        r4 = r6.$cacheKey;	 Catch:{ Exception -> 0x0104 }
        r2 = r2.buildCacheDir(r4);	 Catch:{ Exception -> 0x0104 }
        r2 = r2.exists();	 Catch:{ Exception -> 0x0104 }
        if (r2 == 0) goto L_0x0043;
    L_0x003d:
        r2 = com.slzhibo.library.ui.view.widget.svga.SVGAParserKt.isUnzipping;	 Catch:{ Exception -> 0x0104 }
        if (r2 == 0) goto L_0x008f;
    L_0x0043:
        r2 = com.slzhibo.library.ui.view.widget.svga.SVGAParserKt.fileLock;	 Catch:{ Exception -> 0x0104 }
        r2 = java.lang.Integer.valueOf(r2);	 Catch:{ Exception -> 0x0104 }
        monitor-enter(r2);	 Catch:{ Exception -> 0x0104 }
        r4 = com.slzhibo.library.ui.view.widget.svga.SVGACache.INSTANCE;	 Catch:{ all -> 0x0099 }
        r5 = r6.$cacheKey;	 Catch:{ all -> 0x0099 }
        r4 = r4.buildCacheDir(r5);	 Catch:{ all -> 0x0099 }
        r4 = r4.exists();	 Catch:{ all -> 0x0099 }
        if (r4 != 0) goto L_0x008c;
    L_0x005a:
        com.slzhibo.library.ui.view.widget.svga.SVGAParserKt.isUnzipping = r3;	 Catch:{ all -> 0x0099 }
        r3 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ all -> 0x0099 }
        r4 = "SVGAParser";
        r5 = "no cached, prepare to unzip";
        r3.info(r4, r5);	 Catch:{ all -> 0x0099 }
        r3 = new java.io.ByteArrayInputStream;	 Catch:{ all -> 0x0099 }
        r3.<init>(r0);	 Catch:{ all -> 0x0099 }
        r0 = 0;
        r4 = r6.this$0;	 Catch:{ all -> 0x0085 }
        r5 = r6.$cacheKey;	 Catch:{ all -> 0x0085 }
        com.slzhibo.library.ui.view.widget.svga.SVGAParser.access$unzip(r4, r3, r5);	 Catch:{ all -> 0x0085 }
        com.slzhibo.library.ui.view.widget.svga.SVGAParserKt.isUnzipping = r1;	 Catch:{ all -> 0x0085 }
        r1 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ all -> 0x0085 }
        r4 = "SVGAParser";
        r5 = "unzip success";
        r1.info(r4, r5);	 Catch:{ all -> 0x0085 }
        r1 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0085 }
        kotlin.io.CloseableKt.closeFinally(r3, r0);	 Catch:{ all -> 0x0099 }
        goto L_0x008c;
    L_0x0085:
        r0 = move-exception;
        throw r0;	 Catch:{ all -> 0x0087 }
    L_0x0087:
        r1 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r3, r0);	 Catch:{ all -> 0x0099 }
        throw r1;	 Catch:{ all -> 0x0099 }
    L_0x008c:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0099 }
        monitor-exit(r2);	 Catch:{ Exception -> 0x0104 }
    L_0x008f:
        r0 = r6.this$0;	 Catch:{ Exception -> 0x0104 }
        r1 = r6.$cacheKey;	 Catch:{ Exception -> 0x0104 }
        r2 = r6.$callback;	 Catch:{ Exception -> 0x0104 }
        com.slzhibo.library.ui.view.widget.svga.SVGAParser.access$decodeFromCacheKey(r0, r1, r2);	 Catch:{ Exception -> 0x0104 }
        goto L_0x00f8;
    L_0x0099:
        r0 = move-exception;
        monitor-exit(r2);	 Catch:{ Exception -> 0x0104 }
        throw r0;	 Catch:{ Exception -> 0x0104 }
    L_0x009c:
        r1 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ Exception -> 0x0104 }
        r2 = "SVGAParser";
        r3 = "decode from input stream, inflate start";
        r1.info(r2, r3);	 Catch:{ Exception -> 0x0104 }
        r1 = r6.this$0;	 Catch:{ Exception -> 0x0104 }
        r0 = com.slzhibo.library.ui.view.widget.svga.SVGAParser.access$inflate(r1, r0);	 Catch:{ Exception -> 0x0104 }
        if (r0 == 0) goto L_0x00db;
    L_0x00ad:
        r1 = new com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;	 Catch:{ Exception -> 0x0104 }
        r2 = com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity.ADAPTER;	 Catch:{ Exception -> 0x0104 }
        r0 = r2.decode(r0);	 Catch:{ Exception -> 0x0104 }
        r2 = "MovieEntity.ADAPTER.decode(it)";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2);	 Catch:{ Exception -> 0x0104 }
        r0 = (com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity) r0;	 Catch:{ Exception -> 0x0104 }
        r2 = new java.io.File;	 Catch:{ Exception -> 0x0104 }
        r3 = r6.$cacheKey;	 Catch:{ Exception -> 0x0104 }
        r2.<init>(r3);	 Catch:{ Exception -> 0x0104 }
        r3 = r6.this$0;	 Catch:{ Exception -> 0x0104 }
        r3 = com.slzhibo.library.ui.view.widget.svga.SVGAParser.access$getMFrameWidth$p(r3);	 Catch:{ Exception -> 0x0104 }
        r4 = r6.this$0;	 Catch:{ Exception -> 0x0104 }
        r4 = com.slzhibo.library.ui.view.widget.svga.SVGAParser.access$getMFrameHeight$p(r4);	 Catch:{ Exception -> 0x0104 }
        r1.<init>(r0, r2, r3, r4);	 Catch:{ Exception -> 0x0104 }
        r0 = new com.slzhibo.library.ui.view.widget.svga.SVGAParser$decodeFromInputStream$1$$special$$inlined$let$lambda$2;	 Catch:{ Exception -> 0x0104 }
        r0.<init>(r1, r6);	 Catch:{ Exception -> 0x0104 }
        r1.prepare$TomatoLiveLibrary_zmRelease(r0);	 Catch:{ Exception -> 0x0104 }
        goto L_0x00f8;
    L_0x00db:
        r0 = r6.this$0;	 Catch:{ Exception -> 0x0104 }
        r1 = new java.lang.Exception;	 Catch:{ Exception -> 0x0104 }
        r2 = "inflate(bytes) cause exception";
        r1.<init>(r2);	 Catch:{ Exception -> 0x0104 }
        r2 = r6.$callback;	 Catch:{ Exception -> 0x0104 }
        com.slzhibo.library.ui.view.widget.svga.SVGAParser.access$invokeErrorCallback(r0, r1, r2);	 Catch:{ Exception -> 0x0104 }
        goto L_0x00f8;
    L_0x00ea:
        r0 = r6.this$0;	 Catch:{ Exception -> 0x0104 }
        r1 = new java.lang.Exception;	 Catch:{ Exception -> 0x0104 }
        r2 = "readAsBytes(inputStream) cause exception";
        r1.<init>(r2);	 Catch:{ Exception -> 0x0104 }
        r2 = r6.$callback;	 Catch:{ Exception -> 0x0104 }
        com.slzhibo.library.ui.view.widget.svga.SVGAParser.access$invokeErrorCallback(r0, r1, r2);	 Catch:{ Exception -> 0x0104 }
    L_0x00f8:
        r0 = r6.$closeInputStream;
        if (r0 == 0) goto L_0x0111;
    L_0x00fc:
        r0 = r6.$inputStream;
        r0.close();
        goto L_0x0111;
    L_0x0102:
        r0 = move-exception;
        goto L_0x0112;
    L_0x0104:
        r0 = move-exception;
        r1 = r6.this$0;	 Catch:{ all -> 0x0102 }
        r2 = r6.$callback;	 Catch:{ all -> 0x0102 }
        com.slzhibo.library.ui.view.widget.svga.SVGAParser.access$invokeErrorCallback(r1, r0, r2);	 Catch:{ all -> 0x0102 }
        r0 = r6.$closeInputStream;
        if (r0 == 0) goto L_0x0111;
    L_0x0110:
        goto L_0x00fc;
    L_0x0111:
        return;
    L_0x0112:
        r1 = r6.$closeInputStream;
        if (r1 == 0) goto L_0x011b;
    L_0x0116:
        r1 = r6.$inputStream;
        r1.close();
    L_0x011b:
        goto L_0x011d;
    L_0x011c:
        throw r0;
    L_0x011d:
        goto L_0x011c;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.SVGAParser$decodeFromInputStream$1.run():void");
    }
}
