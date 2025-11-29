package okio;

import com.seven.movie.commonservice.api.ApiConstant.SEARCH_RESULT;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\u0000H\u0016J\b\u0010\t\u001a\u00020\u0000H\u0016J\u0016\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u001f\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012H\bJ\b\u0010\u0013\u001a\u00020\u000fH\u0016J\u0018\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lokio/Timeout;", "", "()V", "deadlineNanoTime", "", "hasDeadline", "", "timeoutNanos", "clearDeadline", "clearTimeout", "deadline", "duration", "unit", "Ljava/util/concurrent/TimeUnit;", "intersectWith", "", "other", "block", "Lkotlin/Function0;", "throwIfReached", "timeout", "waitUntilNotified", "monitor", "Companion", "okio"}, k = 1, mv = {1, 1, 16})
public class Timeout {
    public static final Companion Companion = new Companion();
    @NotNull
    @JvmField
    public static final Timeout NONE = new Timeout$Companion$NONE$1();
    private long deadlineNanoTime;
    private boolean hasDeadline;
    private long timeoutNanos;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lokio/Timeout$Companion;", "", "()V", "NONE", "Lokio/Timeout;", "minTimeout", "", "aNanos", "bNanos", "okio"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        public final long minTimeout(long j, long j2) {
            if (j != 0) {
                if (j2 == 0) {
                    return j;
                }
                if (j < j2) {
                    return j;
                }
            }
            return j2;
        }

        private Companion() {
        }
    }

    @NotNull
    public Timeout timeout(long j, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkParameterIsNotNull(timeUnit, "unit");
        if ((j >= 0 ? 1 : null) != null) {
            this.timeoutNanos = timeUnit.toNanos(j);
            return this;
        }
        timeUnit = new StringBuilder();
        timeUnit.append("timeout < 0: ");
        timeUnit.append(j);
        throw new IllegalArgumentException(timeUnit.toString().toString());
    }

    public long timeoutNanos() {
        return this.timeoutNanos;
    }

    public boolean hasDeadline() {
        return this.hasDeadline;
    }

    public long deadlineNanoTime() {
        if (this.hasDeadline) {
            return this.deadlineNanoTime;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    @NotNull
    public Timeout deadlineNanoTime(long j) {
        this.hasDeadline = true;
        this.deadlineNanoTime = j;
        return this;
    }

    @NotNull
    public final Timeout deadline(long j, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkParameterIsNotNull(timeUnit, "unit");
        if ((j > 0 ? 1 : null) != null) {
            return deadlineNanoTime(System.nanoTime() + timeUnit.toNanos(j));
        }
        timeUnit = new StringBuilder();
        timeUnit.append("duration <= 0: ");
        timeUnit.append(j);
        throw new IllegalArgumentException(timeUnit.toString().toString());
    }

    @NotNull
    public Timeout clearTimeout() {
        this.timeoutNanos = 0;
        return this;
    }

    @NotNull
    public Timeout clearDeadline() {
        this.hasDeadline = false;
        return this;
    }

    public void throwIfReached() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (!this.hasDeadline) {
        } else {
            if (this.deadlineNanoTime - System.nanoTime() <= 0) {
                throw new InterruptedIOException("deadline reached");
            }
        }
    }

    public final void waitUntilNotified(@org.jetbrains.annotations.NotNull java.lang.Object r10) throws java.io.InterruptedIOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = "monitor";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r10, r0);
        r0 = r9.hasDeadline();	 Catch:{ InterruptedException -> 0x005b }
        r1 = r9.timeoutNanos();	 Catch:{ InterruptedException -> 0x005b }
        r3 = 0;	 Catch:{ InterruptedException -> 0x005b }
        if (r0 != 0) goto L_0x0019;	 Catch:{ InterruptedException -> 0x005b }
    L_0x0011:
        r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));	 Catch:{ InterruptedException -> 0x005b }
        if (r5 != 0) goto L_0x0019;	 Catch:{ InterruptedException -> 0x005b }
    L_0x0015:
        r10.wait();	 Catch:{ InterruptedException -> 0x005b }
        return;	 Catch:{ InterruptedException -> 0x005b }
    L_0x0019:
        r5 = java.lang.System.nanoTime();	 Catch:{ InterruptedException -> 0x005b }
        if (r0 == 0) goto L_0x002d;	 Catch:{ InterruptedException -> 0x005b }
    L_0x001f:
        r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));	 Catch:{ InterruptedException -> 0x005b }
        if (r7 == 0) goto L_0x002d;	 Catch:{ InterruptedException -> 0x005b }
    L_0x0023:
        r7 = r9.deadlineNanoTime();	 Catch:{ InterruptedException -> 0x005b }
        r7 = r7 - r5;	 Catch:{ InterruptedException -> 0x005b }
        r1 = java.lang.Math.min(r1, r7);	 Catch:{ InterruptedException -> 0x005b }
        goto L_0x0035;	 Catch:{ InterruptedException -> 0x005b }
    L_0x002d:
        if (r0 == 0) goto L_0x0035;	 Catch:{ InterruptedException -> 0x005b }
    L_0x002f:
        r0 = r9.deadlineNanoTime();	 Catch:{ InterruptedException -> 0x005b }
        r0 = r0 - r5;	 Catch:{ InterruptedException -> 0x005b }
        r1 = r0;	 Catch:{ InterruptedException -> 0x005b }
    L_0x0035:
        r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));	 Catch:{ InterruptedException -> 0x005b }
        if (r0 <= 0) goto L_0x004e;	 Catch:{ InterruptedException -> 0x005b }
    L_0x0039:
        r3 = 1000000; // 0xf4240 float:1.401298E-39 double:4.940656E-318;	 Catch:{ InterruptedException -> 0x005b }
        r7 = r1 / r3;	 Catch:{ InterruptedException -> 0x005b }
        java.lang.Long.signum(r7);
        r3 = r3 * r7;
        r3 = r1 - r3;
        r0 = (int) r3;
        r10.wait(r7, r0);	 Catch:{ InterruptedException -> 0x005b }
        r3 = java.lang.System.nanoTime();	 Catch:{ InterruptedException -> 0x005b }
        r3 = r3 - r5;	 Catch:{ InterruptedException -> 0x005b }
    L_0x004e:
        r10 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1));	 Catch:{ InterruptedException -> 0x005b }
        if (r10 >= 0) goto L_0x0053;	 Catch:{ InterruptedException -> 0x005b }
    L_0x0052:
        return;	 Catch:{ InterruptedException -> 0x005b }
    L_0x0053:
        r10 = new java.io.InterruptedIOException;	 Catch:{ InterruptedException -> 0x005b }
        r0 = "timeout";	 Catch:{ InterruptedException -> 0x005b }
        r10.<init>(r0);	 Catch:{ InterruptedException -> 0x005b }
        throw r10;	 Catch:{ InterruptedException -> 0x005b }
    L_0x005b:
        r10 = java.lang.Thread.currentThread();
        r10.interrupt();
        r10 = new java.io.InterruptedIOException;
        r0 = "interrupted";
        r10.<init>(r0);
        throw r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Timeout.waitUntilNotified(java.lang.Object):void");
    }

    public final void intersectWith(@NotNull Timeout timeout, @NotNull Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(timeout, SEARCH_RESULT.OTHER);
        Intrinsics.checkParameterIsNotNull(function0, "block");
        long timeoutNanos = timeoutNanos();
        timeout(Companion.minTimeout(timeout.timeoutNanos(), timeoutNanos()), TimeUnit.NANOSECONDS);
        if (hasDeadline()) {
            long deadlineNanoTime = deadlineNanoTime();
            if (timeout.hasDeadline()) {
                deadlineNanoTime(Math.min(deadlineNanoTime(), timeout.deadlineNanoTime()));
            }
            try {
                function0.invoke();
            } finally {
                InlineMarker.finallyStart(1);
                timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                if (timeout.hasDeadline() != null) {
                    deadlineNanoTime(deadlineNanoTime);
                }
                InlineMarker.finallyEnd(1);
            }
        } else {
            if (timeout.hasDeadline()) {
                deadlineNanoTime(timeout.deadlineNanoTime());
            }
            try {
                function0.invoke();
            } finally {
                InlineMarker.finallyStart(1);
                timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                if (timeout.hasDeadline() != null) {
                    clearDeadline();
                }
                InlineMarker.finallyEnd(1);
            }
        }
    }
}
