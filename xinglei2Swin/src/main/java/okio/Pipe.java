package okio;

import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\nJ\r\u0010\u0011\u001a\u00020\nH\u0007¢\u0006\u0002\b J\r\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\b!J&\u0010\"\u001a\u00020\u001f*\u00020\n2\u0017\u0010#\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001f0$¢\u0006\u0002\b%H\bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u00020\n8G¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u001a\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u00020\u00198G¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017¨\u0006&"}, d2 = {"Lokio/Pipe;", "", "maxBufferSize", "", "(J)V", "buffer", "Lokio/Buffer;", "getBuffer$okio", "()Lokio/Buffer;", "foldedSink", "Lokio/Sink;", "getFoldedSink$okio", "()Lokio/Sink;", "setFoldedSink$okio", "(Lokio/Sink;)V", "getMaxBufferSize$okio", "()J", "sink", "sinkClosed", "", "getSinkClosed$okio", "()Z", "setSinkClosed$okio", "(Z)V", "source", "Lokio/Source;", "()Lokio/Source;", "sourceClosed", "getSourceClosed$okio", "setSourceClosed$okio", "fold", "", "-deprecated_sink", "-deprecated_source", "forward", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "okio"}, k = 1, mv = {1, 1, 16})
public final class Pipe {
    @NotNull
    private final Buffer buffer = new Buffer();
    @Nullable
    private Sink foldedSink;
    private final long maxBufferSize;
    @NotNull
    private final Sink sink;
    private boolean sinkClosed;
    @NotNull
    private final Source source;
    private boolean sourceClosed;

    public Pipe(long j) {
        this.maxBufferSize = j;
        if ((this.maxBufferSize >= 1 ? 1 : null) != null) {
            this.sink = new Pipe$sink$1(this);
            this.source = new Pipe$source$1(this);
            return;
        }
        j = new StringBuilder();
        j.append("maxBufferSize < 1: ");
        j.append(this.maxBufferSize);
        throw new IllegalArgumentException(j.toString().toString());
    }

    public final long getMaxBufferSize$okio() {
        return this.maxBufferSize;
    }

    @NotNull
    public final Buffer getBuffer$okio() {
        return this.buffer;
    }

    public final boolean getSinkClosed$okio() {
        return this.sinkClosed;
    }

    public final void setSinkClosed$okio(boolean z) {
        this.sinkClosed = z;
    }

    public final boolean getSourceClosed$okio() {
        return this.sourceClosed;
    }

    public final void setSourceClosed$okio(boolean z) {
        this.sourceClosed = z;
    }

    @Nullable
    public final Sink getFoldedSink$okio() {
        return this.foldedSink;
    }

    public final void setFoldedSink$okio(@Nullable Sink sink) {
        this.foldedSink = sink;
    }

    @NotNull
    @JvmName(name = "sink")
    public final Sink sink() {
        return this.sink;
    }

    @NotNull
    @JvmName(name = "source")
    public final Source source() {
        return this.source;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void fold(@org.jetbrains.annotations.NotNull okio.Sink r8) throws java.io.IOException {
        /*
        r7 = this;
        r0 = "sink";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r8, r0);
    L_0x0005:
        r0 = r7.buffer;
        monitor-enter(r0);
        r1 = r7.foldedSink;	 Catch:{ all -> 0x007d }
        r2 = 1;
        if (r1 != 0) goto L_0x000f;
    L_0x000d:
        r1 = 1;
        goto L_0x0010;
    L_0x000f:
        r1 = 0;
    L_0x0010:
        if (r1 == 0) goto L_0x0071;
    L_0x0012:
        r1 = r7.buffer;	 Catch:{ all -> 0x007d }
        r1 = r1.exhausted();	 Catch:{ all -> 0x007d }
        if (r1 == 0) goto L_0x0020;
    L_0x001a:
        r7.sourceClosed = r2;	 Catch:{ all -> 0x007d }
        r7.foldedSink = r8;	 Catch:{ all -> 0x007d }
        monitor-exit(r0);
        return;
    L_0x0020:
        r1 = r7.sinkClosed;	 Catch:{ all -> 0x007d }
        r3 = new okio.Buffer;	 Catch:{ all -> 0x007d }
        r3.<init>();	 Catch:{ all -> 0x007d }
        r4 = r7.buffer;	 Catch:{ all -> 0x007d }
        r5 = r7.buffer;	 Catch:{ all -> 0x007d }
        r5 = r5.size();	 Catch:{ all -> 0x007d }
        r3.write(r4, r5);	 Catch:{ all -> 0x007d }
        r4 = r7.buffer;	 Catch:{ all -> 0x007d }
        if (r4 == 0) goto L_0x0069;
    L_0x0036:
        r4.notifyAll();	 Catch:{ all -> 0x007d }
        r4 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x007d }
        monitor-exit(r0);
        r4 = r3.size();	 Catch:{ all -> 0x004d }
        r8.write(r3, r4);	 Catch:{ all -> 0x004d }
        if (r1 == 0) goto L_0x0049;
    L_0x0045:
        r8.close();	 Catch:{ all -> 0x004d }
        goto L_0x0005;
    L_0x0049:
        r8.flush();	 Catch:{ all -> 0x004d }
        goto L_0x0005;
    L_0x004d:
        r8 = move-exception;
        r0 = r7.buffer;
        monitor-enter(r0);
        r7.sourceClosed = r2;	 Catch:{ all -> 0x0066 }
        r1 = r7.buffer;	 Catch:{ all -> 0x0066 }
        if (r1 != 0) goto L_0x005f;
    L_0x0057:
        r8 = new kotlin.TypeCastException;	 Catch:{ all -> 0x0066 }
        r1 = "null cannot be cast to non-null type java.lang.Object";
        r8.<init>(r1);	 Catch:{ all -> 0x0066 }
        throw r8;	 Catch:{ all -> 0x0066 }
    L_0x005f:
        r1.notifyAll();	 Catch:{ all -> 0x0066 }
        r1 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0066 }
        monitor-exit(r0);
        throw r8;
    L_0x0066:
        r8 = move-exception;
        monitor-exit(r0);
        throw r8;
    L_0x0069:
        r8 = new kotlin.TypeCastException;	 Catch:{ all -> 0x007d }
        r1 = "null cannot be cast to non-null type java.lang.Object";
        r8.<init>(r1);	 Catch:{ all -> 0x007d }
        throw r8;	 Catch:{ all -> 0x007d }
    L_0x0071:
        r8 = "sink already folded";
        r1 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x007d }
        r8 = r8.toString();	 Catch:{ all -> 0x007d }
        r1.<init>(r8);	 Catch:{ all -> 0x007d }
        throw r1;	 Catch:{ all -> 0x007d }
    L_0x007d:
        r8 = move-exception;
        monitor-exit(r0);
        goto L_0x0081;
    L_0x0080:
        throw r8;
    L_0x0081:
        goto L_0x0080;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.fold(okio.Sink):void");
    }

    private final void forward(@NotNull Sink sink, Function1<? super Sink, Unit> function1) {
        Timeout timeout = sink.timeout();
        Timeout timeout2 = sink().timeout();
        long timeoutNanos = timeout.timeoutNanos();
        timeout.timeout(Timeout.Companion.minTimeout(timeout2.timeoutNanos(), timeout.timeoutNanos()), TimeUnit.NANOSECONDS);
        if (timeout.hasDeadline()) {
            long deadlineNanoTime = timeout.deadlineNanoTime();
            if (timeout2.hasDeadline()) {
                timeout.deadlineNanoTime(Math.min(timeout.deadlineNanoTime(), timeout2.deadlineNanoTime()));
            }
            try {
                function1.invoke(sink);
            } finally {
                InlineMarker.finallyStart(1);
                timeout.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                if (timeout2.hasDeadline() != null) {
                    timeout.deadlineNanoTime(deadlineNanoTime);
                }
                InlineMarker.finallyEnd(1);
            }
        } else {
            if (timeout2.hasDeadline()) {
                timeout.deadlineNanoTime(timeout2.deadlineNanoTime());
            }
            try {
                function1.invoke(sink);
            } finally {
                InlineMarker.finallyStart(1);
                timeout.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                if (timeout2.hasDeadline() != null) {
                    timeout.clearDeadline();
                }
                InlineMarker.finallyEnd(1);
            }
        }
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "sink", imports = {}))
    @JvmName(name = "-deprecated_sink")
    public final Sink -deprecated_sink() {
        return this.sink;
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "source", imports = {}))
    @JvmName(name = "-deprecated_source")
    public final Source -deprecated_source() {
        return this.source;
    }
}
