package okio;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lokio/PeekSource;", "Lokio/Source;", "upstream", "Lokio/BufferedSource;", "(Lokio/BufferedSource;)V", "buffer", "Lokio/Buffer;", "closed", "", "expectedPos", "", "expectedSegment", "Lokio/Segment;", "pos", "", "close", "", "read", "sink", "byteCount", "timeout", "Lokio/Timeout;", "okio"}, k = 1, mv = {1, 1, 16})
public final class PeekSource implements Source {
    private final Buffer buffer = this.upstream.getBuffer();
    private boolean closed;
    private int expectedPos;
    private Segment expectedSegment;
    private long pos;
    private final BufferedSource upstream;

    public PeekSource(@NotNull BufferedSource bufferedSource) {
        Intrinsics.checkParameterIsNotNull(bufferedSource, "upstream");
        this.upstream = bufferedSource;
        bufferedSource = this.buffer.head;
        this.expectedSegment = bufferedSource;
        this.expectedPos = bufferedSource != null ? bufferedSource.pos : -1;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long read(@org.jetbrains.annotations.NotNull okio.Buffer r9, long r10) {
        /*
        r8 = this;
        r0 = "sink";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r9, r0);
        r0 = 0;
        r1 = 1;
        r2 = 0;
        r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1));
        if (r4 < 0) goto L_0x000f;
    L_0x000d:
        r4 = 1;
        goto L_0x0010;
    L_0x000f:
        r4 = 0;
    L_0x0010:
        if (r4 == 0) goto L_0x008d;
    L_0x0012:
        r4 = r8.closed;
        r4 = r4 ^ r1;
        if (r4 == 0) goto L_0x0081;
    L_0x0017:
        r4 = r8.expectedSegment;
        if (r4 == 0) goto L_0x002c;
    L_0x001b:
        r5 = r8.buffer;
        r5 = r5.head;
        if (r4 != r5) goto L_0x002d;
    L_0x0021:
        r4 = r8.expectedPos;
        if (r5 != 0) goto L_0x0028;
    L_0x0025:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0028:
        r5 = r5.pos;
        if (r4 != r5) goto L_0x002d;
    L_0x002c:
        r0 = 1;
    L_0x002d:
        if (r0 == 0) goto L_0x0075;
    L_0x002f:
        r0 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1));
        if (r0 != 0) goto L_0x0034;
    L_0x0033:
        return r2;
    L_0x0034:
        r0 = r8.upstream;
        r1 = r8.pos;
        r3 = 1;
        r1 = r1 + r3;
        r0 = r0.request(r1);
        if (r0 != 0) goto L_0x0044;
    L_0x0041:
        r9 = -1;
        return r9;
    L_0x0044:
        r0 = r8.expectedSegment;
        if (r0 != 0) goto L_0x0059;
    L_0x0048:
        r0 = r8.buffer;
        r0 = r0.head;
        if (r0 == 0) goto L_0x0059;
    L_0x004e:
        r8.expectedSegment = r0;
        if (r0 != 0) goto L_0x0055;
    L_0x0052:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0055:
        r0 = r0.pos;
        r8.expectedPos = r0;
    L_0x0059:
        r0 = r8.buffer;
        r0 = r0.size();
        r2 = r8.pos;
        r0 = r0 - r2;
        r10 = java.lang.Math.min(r10, r0);
        r2 = r8.buffer;
        r4 = r8.pos;
        r3 = r9;
        r6 = r10;
        r2.copyTo(r3, r4, r6);
        r0 = r8.pos;
        r0 = r0 + r10;
        r8.pos = r0;
        return r10;
    L_0x0075:
        r9 = new java.lang.IllegalStateException;
        r10 = "Peek source is invalid because upstream source was used";
        r10 = r10.toString();
        r9.<init>(r10);
        throw r9;
    L_0x0081:
        r9 = new java.lang.IllegalStateException;
        r10 = "closed";
        r10 = r10.toString();
        r9.<init>(r10);
        throw r9;
    L_0x008d:
        r9 = new java.lang.StringBuilder;
        r9.<init>();
        r0 = "byteCount < 0: ";
        r9.append(r0);
        r9.append(r10);
        r9 = r9.toString();
        r10 = new java.lang.IllegalArgumentException;
        r9 = r9.toString();
        r10.<init>(r9);
        throw r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.PeekSource.read(okio.Buffer, long):long");
    }

    @NotNull
    public Timeout timeout() {
        return this.upstream.timeout();
    }

    public void close() {
        this.closed = true;
    }
}
