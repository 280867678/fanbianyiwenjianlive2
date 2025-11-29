package p471rx.internal.util;

import java.util.concurrent.atomic.AtomicLong;
import p471rx.Producer;

/* renamed from: rx.internal.util.BackpressureDrainManager */
/* loaded from: classes2.dex */
public final class BackpressureDrainManager extends AtomicLong implements Producer {
    private static final long serialVersionUID = 2826241102729529449L;
    final BackpressureQueueCallback actual;
    boolean emitting;
    Throwable exception;
    volatile boolean terminated;

    /* renamed from: rx.internal.util.BackpressureDrainManager$BackpressureQueueCallback */
    /* loaded from: classes2.dex */
    public interface BackpressureQueueCallback {
        boolean accept(Object obj);

        void complete(Throwable th);

        Object peek();

        Object poll();
    }

    public BackpressureDrainManager(BackpressureQueueCallback backpressureQueueCallback) {
        this.actual = backpressureQueueCallback;
    }

    public boolean isTerminated() {
        return this.terminated;
    }

    public void terminate() {
        this.terminated = true;
    }

    public void terminate(Throwable th) {
        if (!this.terminated) {
            this.exception = th;
            this.terminated = true;
        }
    }

    public void terminateAndDrain() {
        this.terminated = true;
        drain();
    }

    public void terminateAndDrain(Throwable th) {
        if (!this.terminated) {
            this.exception = th;
            this.terminated = true;
            drain();
        }
    }

    @Override // p471rx.Producer
    public void request(long j) {
        long j2;
        boolean z;
        long j3;
        if (j != 0) {
            do {
                j2 = get();
                z = j2 == 0;
                j3 = Long.MAX_VALUE;
                if (j2 == Long.MAX_VALUE) {
                    break;
                } else if (j == Long.MAX_VALUE) {
                    j3 = j;
                    z = true;
                } else if (j2 <= Long.MAX_VALUE - j) {
                    j3 = j2 + j;
                }
            } while (!compareAndSet(j2, j3));
            if (z) {
                drain();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002d, code lost:
        if (r9 == 0) goto L_0x0036;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0036, code lost:
        monitor-enter(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0037, code lost:
        r1 = r13.terminated;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003d, code lost:
        if (r5.peek() == null) goto L_0x0041;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003f, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0041, code lost:
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004d, code lost:
        if (get() != Long.MAX_VALUE) goto L_0x0059;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004f, code lost:
        if (r2 != false) goto L_0x0057;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0051, code lost:
        if (r1 != false) goto L_0x0057;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0053, code lost:
        r13.emitting = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0055, code lost:
        monitor-exit(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0056, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0057, code lost:
        r2 = Long.MAX_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x005b, code lost:
        r9 = addAndGet(-r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0061, code lost:
        if (r9 == 0) goto L_0x0065;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0063, code lost:
        if (r2 != false) goto L_0x006a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0065, code lost:
        if (r1 == false) goto L_0x006d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0067, code lost:
        if (r2 == false) goto L_0x006a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x006a, code lost:
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x006d, code lost:
        r13.emitting = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x006f, code lost:
        monitor-exit(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0070, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0071, code lost:
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0073, code lost:
        monitor-exit(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0074, code lost:
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void drain() {
        /*
            r13 = this;
            monitor-enter(r13)
            boolean r0 = r13.emitting     // Catch: all -> 0x0091
            if (r0 == 0) goto L_0x0007
            monitor-exit(r13)     // Catch: all -> 0x0091
            return
        L_0x0007:
            r0 = 1
            r13.emitting = r0     // Catch: all -> 0x0091
            boolean r1 = r13.terminated     // Catch: all -> 0x0091
            monitor-exit(r13)     // Catch: all -> 0x0091
            long r2 = r13.get()
            r4 = 0
            rx.internal.util.BackpressureDrainManager$BackpressureQueueCallback r5 = r13.actual     // Catch: all -> 0x0084
        L_0x0014:
            r6 = 0
        L_0x0015:
            r7 = 0
            int r9 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r9 > 0) goto L_0x001d
            if (r1 == 0) goto L_0x0036
        L_0x001d:
            if (r1 == 0) goto L_0x0030
            java.lang.Object r10 = r5.peek()     // Catch: all -> 0x0084
            if (r10 != 0) goto L_0x002d
            java.lang.Throwable r1 = r13.exception     // Catch: all -> 0x002b
            r5.complete(r1)     // Catch: all -> 0x002b
            return
        L_0x002b:
            r1 = move-exception
            goto L_0x0086
        L_0x002d:
            if (r9 != 0) goto L_0x0030
            goto L_0x0036
        L_0x0030:
            java.lang.Object r9 = r5.poll()     // Catch: all -> 0x0084
            if (r9 != 0) goto L_0x0077
        L_0x0036:
            monitor-enter(r13)     // Catch: all -> 0x0084
            boolean r1 = r13.terminated     // Catch: all -> 0x0071
            java.lang.Object r2 = r5.peek()     // Catch: all -> 0x0071
            if (r2 == 0) goto L_0x0041
            r2 = 1
            goto L_0x0042
        L_0x0041:
            r2 = 0
        L_0x0042:
            long r9 = r13.get()     // Catch: all -> 0x0071
            r11 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r3 != 0) goto L_0x0059
            if (r2 != 0) goto L_0x0057
            if (r1 != 0) goto L_0x0057
            r13.emitting = r4     // Catch: all -> 0x0075
            monitor-exit(r13)     // Catch: all -> 0x0075
            return
        L_0x0057:
            r2 = r11
            goto L_0x006b
        L_0x0059:
            int r3 = -r6
            long r9 = (long) r3
            long r9 = r13.addAndGet(r9)     // Catch: all -> 0x0071
            int r3 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r3 == 0) goto L_0x0065
            if (r2 != 0) goto L_0x006a
        L_0x0065:
            if (r1 == 0) goto L_0x006d
            if (r2 == 0) goto L_0x006a
            goto L_0x006d
        L_0x006a:
            r2 = r9
        L_0x006b:
            monitor-exit(r13)     // Catch: all -> 0x0071
            goto L_0x0014
        L_0x006d:
            r13.emitting = r4     // Catch: all -> 0x0075
            monitor-exit(r13)     // Catch: all -> 0x0075
            return
        L_0x0071:
            r1 = move-exception
            r0 = 0
        L_0x0073:
            monitor-exit(r13)     // Catch: all -> 0x0075
            throw r1     // Catch: all -> 0x002b
        L_0x0075:
            r1 = move-exception
            goto L_0x0073
        L_0x0077:
            boolean r7 = r5.accept(r9)     // Catch: all -> 0x0084
            if (r7 == 0) goto L_0x007e
            return
        L_0x007e:
            r7 = 1
            long r2 = r2 - r7
            int r6 = r6 + 1
            goto L_0x0015
        L_0x0084:
            r1 = move-exception
            r0 = 0
        L_0x0086:
            if (r0 != 0) goto L_0x0090
            monitor-enter(r13)
            r13.emitting = r4     // Catch: all -> 0x008d
            monitor-exit(r13)     // Catch: all -> 0x008d
            goto L_0x0090
        L_0x008d:
            r0 = move-exception
            monitor-exit(r13)     // Catch: all -> 0x008d
            throw r0
        L_0x0090:
            throw r1
        L_0x0091:
            r0 = move-exception
            monitor-exit(r13)     // Catch: all -> 0x0091
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p471rx.internal.util.BackpressureDrainManager.drain():void");
    }
}
