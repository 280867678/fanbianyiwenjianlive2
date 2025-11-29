package okhttp3.internal.http2;

import kotlin.Metadata;
import okio.Buffer;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "okhttp3/internal/Util$execute$1"}, k = 3, mv = {1, 1, 15})
public final class Http2Connection$pushDataLater$$inlined$execute$1 implements Runnable {
    final /* synthetic */ Buffer $buffer$inlined;
    final /* synthetic */ int $byteCount$inlined;
    final /* synthetic */ boolean $inFinished$inlined;
    final /* synthetic */ String $name;
    final /* synthetic */ int $streamId$inlined;
    final /* synthetic */ Http2Connection this$0;

    public Http2Connection$pushDataLater$$inlined$execute$1(String str, Http2Connection http2Connection, int i, Buffer buffer, int i2, boolean z) {
        this.$name = str;
        this.this$0 = http2Connection;
        this.$streamId$inlined = i;
        this.$buffer$inlined = buffer;
        this.$byteCount$inlined = i2;
        this.$inFinished$inlined = z;
    }

    public final void run() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = r7.$name;
        r1 = java.lang.Thread.currentThread();
        r2 = "currentThread";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r2);
        r2 = r1.getName();
        r1.setName(r0);
        r0 = r7.this$0;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        r0 = r0.pushObserver;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        r3 = r7.$streamId$inlined;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        r4 = r7.$buffer$inlined;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        r5 = r7.$byteCount$inlined;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        r6 = r7.$inFinished$inlined;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        r0 = r0.onData(r3, r4, r5, r6);	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        if (r0 == 0) goto L_0x0033;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
    L_0x0026:
        r3 = r7.this$0;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        r3 = r3.getWriter();	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        r4 = r7.$streamId$inlined;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        r5 = okhttp3.internal.http2.ErrorCode.CANCEL;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        r3.rstStream(r4, r5);	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
    L_0x0033:
        if (r0 != 0) goto L_0x0039;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
    L_0x0035:
        r0 = r7.$inFinished$inlined;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        if (r0 == 0) goto L_0x0055;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
    L_0x0039:
        r0 = r7.this$0;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        monitor-enter(r0);	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        r3 = r7.this$0;	 Catch:{ all -> 0x004d }
        r3 = r3.currentPushRequests;	 Catch:{ all -> 0x004d }
        r4 = r7.$streamId$inlined;	 Catch:{ all -> 0x004d }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ all -> 0x004d }
        r3.remove(r4);	 Catch:{ all -> 0x004d }
        monitor-exit(r0);	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        goto L_0x0055;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
    L_0x004d:
        r3 = move-exception;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        monitor-exit(r0);	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
        throw r3;	 Catch:{ IOException -> 0x0055, all -> 0x0050 }
    L_0x0050:
        r0 = move-exception;
        r1.setName(r2);
        throw r0;
    L_0x0055:
        r1.setName(r2);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection$pushDataLater$$inlined$execute$1.run():void");
    }
}
