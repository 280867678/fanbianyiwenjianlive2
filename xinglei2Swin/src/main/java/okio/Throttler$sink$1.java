package okio;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"okio/Throttler$sink$1", "Lokio/ForwardingSink;", "write", "", "source", "Lokio/Buffer;", "byteCount", "", "okio"}, k = 1, mv = {1, 1, 16})
public final class Throttler$sink$1 extends ForwardingSink {
    final /* synthetic */ Sink $sink;
    final /* synthetic */ Throttler this$0;

    Throttler$sink$1(Throttler throttler, Sink sink, Sink sink2) {
        this.this$0 = throttler;
        this.$sink = sink;
        super(sink2);
    }

    public void write(@org.jetbrains.annotations.NotNull okio.Buffer r4, long r5) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = "source";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0);
    L_0x0005:
        r0 = 0;
        r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1));
        if (r2 <= 0) goto L_0x0025;
    L_0x000b:
        r0 = r3.this$0;	 Catch:{ InterruptedException -> 0x0016 }
        r0 = r0.take$okio(r5);	 Catch:{ InterruptedException -> 0x0016 }
        super.write(r4, r0);	 Catch:{ InterruptedException -> 0x0016 }
        r5 = r5 - r0;
        goto L_0x0005;
    L_0x0016:
        r4 = java.lang.Thread.currentThread();
        r4.interrupt();
        r4 = new java.io.InterruptedIOException;
        r5 = "interrupted";
        r4.<init>(r5);
        throw r4;
    L_0x0025:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Throttler$sink$1.write(okio.Buffer, long):void");
    }
}
