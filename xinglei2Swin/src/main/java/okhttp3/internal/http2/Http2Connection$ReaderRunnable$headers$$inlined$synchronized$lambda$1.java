package okhttp3.internal.http2;

import java.util.List;
import kotlin.Metadata;
import okhttp3.internal.http2.Http2Connection.ReaderRunnable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0004"}, d2 = {"<anonymous>", "", "run", "okhttp3/internal/Util$execute$1", "okhttp3/internal/http2/Http2Connection$ReaderRunnable$$special$$inlined$execute$1"}, k = 3, mv = {1, 1, 15})
public final class Http2Connection$ReaderRunnable$headers$$inlined$synchronized$lambda$1 implements Runnable {
    final /* synthetic */ List $headerBlock$inlined;
    final /* synthetic */ boolean $inFinished$inlined;
    final /* synthetic */ String $name;
    final /* synthetic */ Http2Stream $newStream$inlined;
    final /* synthetic */ Http2Stream $stream$inlined;
    final /* synthetic */ int $streamId$inlined;
    final /* synthetic */ ReaderRunnable this$0;

    public Http2Connection$ReaderRunnable$headers$$inlined$synchronized$lambda$1(String str, Http2Stream http2Stream, ReaderRunnable readerRunnable, Http2Stream http2Stream2, int i, List list, boolean z) {
        this.$name = str;
        this.$newStream$inlined = http2Stream;
        this.this$0 = readerRunnable;
        this.$stream$inlined = http2Stream2;
        this.$streamId$inlined = i;
        this.$headerBlock$inlined = list;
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
        r0 = r7.this$0;	 Catch:{ IOException -> 0x0022 }
        r0 = r0.this$0;	 Catch:{ IOException -> 0x0022 }
        r0 = r0.getListener$okhttp();	 Catch:{ IOException -> 0x0022 }
        r3 = r7.$newStream$inlined;	 Catch:{ IOException -> 0x0022 }
        r0.onStream(r3);	 Catch:{ IOException -> 0x0022 }
        goto L_0x004d;
    L_0x0020:
        r0 = move-exception;
        goto L_0x0051;
    L_0x0022:
        r0 = move-exception;
        r3 = okhttp3.internal.platform.Platform.Companion;	 Catch:{ all -> 0x0020 }
        r3 = r3.get();	 Catch:{ all -> 0x0020 }
        r4 = 4;	 Catch:{ all -> 0x0020 }
        r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0020 }
        r5.<init>();	 Catch:{ all -> 0x0020 }
        r6 = "Http2Connection.Listener failure for ";	 Catch:{ all -> 0x0020 }
        r5.append(r6);	 Catch:{ all -> 0x0020 }
        r6 = r7.this$0;	 Catch:{ all -> 0x0020 }
        r6 = r6.this$0;	 Catch:{ all -> 0x0020 }
        r6 = r6.getConnectionName$okhttp();	 Catch:{ all -> 0x0020 }
        r5.append(r6);	 Catch:{ all -> 0x0020 }
        r5 = r5.toString();	 Catch:{ all -> 0x0020 }
        r3.log(r4, r5, r0);	 Catch:{ all -> 0x0020 }
        r3 = r7.$newStream$inlined;	 Catch:{ IOException -> 0x004d }
        r4 = okhttp3.internal.http2.ErrorCode.PROTOCOL_ERROR;	 Catch:{ IOException -> 0x004d }
        r3.close(r4, r0);	 Catch:{ IOException -> 0x004d }
    L_0x004d:
        r1.setName(r2);
        return;
    L_0x0051:
        r1.setName(r2);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection$ReaderRunnable$headers$$inlined$synchronized$lambda$1.run():void");
    }
}
