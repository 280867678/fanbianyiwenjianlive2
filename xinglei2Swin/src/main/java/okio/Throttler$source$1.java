package okio;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"okio/Throttler$source$1", "Lokio/ForwardingSource;", "read", "", "sink", "Lokio/Buffer;", "byteCount", "okio"}, k = 1, mv = {1, 1, 16})
public final class Throttler$source$1 extends ForwardingSource {
    final /* synthetic */ Source $source;
    final /* synthetic */ Throttler this$0;

    Throttler$source$1(Throttler throttler, Source source, Source source2) {
        this.this$0 = throttler;
        this.$source = source;
        super(source2);
    }

    public long read(@org.jetbrains.annotations.NotNull okio.Buffer r2, long r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = "sink";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0);
        r0 = r1.this$0;	 Catch:{ InterruptedException -> 0x0010 }
        r3 = r0.take$okio(r3);	 Catch:{ InterruptedException -> 0x0010 }
        r2 = super.read(r2, r3);	 Catch:{ InterruptedException -> 0x0010 }
        return r2;
    L_0x0010:
        r2 = java.lang.Thread.currentThread();
        r2.interrupt();
        r2 = new java.io.InterruptedIOException;
        r3 = "interrupted";
        r2.<init>(r3);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Throttler$source$1.read(okio.Buffer, long):long");
    }
}
