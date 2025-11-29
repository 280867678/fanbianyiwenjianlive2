package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: ForwardingTimeout.java */
/* loaded from: classes2.dex */
public class i extends s {
    private s a;

    public i(s sVar) {
        if (sVar != null) {
            this.a = sVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public final s a() {
        return this.a;
    }

    @Override // okio.s
    public s clearDeadline() {
        return this.a.clearDeadline();
    }

    @Override // okio.s
    public s clearTimeout() {
        return this.a.clearTimeout();
    }

    @Override // okio.s
    public long deadlineNanoTime() {
        return this.a.deadlineNanoTime();
    }

    @Override // okio.s
    public boolean hasDeadline() {
        return this.a.hasDeadline();
    }

    @Override // okio.s
    public void throwIfReached() throws IOException {
        this.a.throwIfReached();
    }

    @Override // okio.s
    public s timeout(long j, TimeUnit timeUnit) {
        return this.a.timeout(j, timeUnit);
    }

    @Override // okio.s
    public long timeoutNanos() {
        return this.a.timeoutNanos();
    }

    public final i a(s sVar) {
        if (sVar != null) {
            this.a = sVar;
            return this;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // okio.s
    public s deadlineNanoTime(long j) {
        return this.a.deadlineNanoTime(j);
    }
}
