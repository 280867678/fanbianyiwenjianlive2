package com.google.android.exoplayer2.util;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes5.dex */
public final class b40 extends v00 implements f40, Executor {
    public static final AtomicIntegerFieldUpdater OooO = AtomicIntegerFieldUpdater.newUpdater(b40.class, "inFlightTasks");
    public final int OooO0o;
    public final z30 OooO0o0;
    public final String OooO0oO;
    public final int OooO0oo;
    public final ConcurrentLinkedQueue<Runnable> OooO0Oo = new ConcurrentLinkedQueue<>();
    public volatile int inFlightTasks = 0;

    public b40(z30 z30Var, int i, String str, int i2) {
        this.OooO0o0 = z30Var;
        this.OooO0o = i;
        this.OooO0oO = str;
        this.OooO0oo = i2;
    }

    @Override // com.google.android.exoplayer2.util.f40
    public void OooO0O0() {
        Runnable poll = this.OooO0Oo.poll();
        if (poll != null) {
            this.OooO0o0.OooOOo0(poll, this, true);
            return;
        }
        OooO.decrementAndGet(this);
        Runnable poll2 = this.OooO0Oo.poll();
        if (poll2 != null) {
            OooOOOo(poll2, true);
        }
    }

    @Override // com.google.android.exoplayer2.util.f40
    public int OooO0oo() {
        return this.OooO0oo;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void OooOOOo(java.lang.Runnable r3, boolean r4) {
        /*
            r2 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = com.google.android.exoplayer2.util.b40.OooO
            int r0 = r0.incrementAndGet(r2)
            int r1 = r2.OooO0o
            if (r0 > r1) goto L10
            com.google.android.exoplayer2.util.z30 r0 = r2.OooO0o0
            r0.OooOOo0(r3, r2, r4)
            return
        L10:
            java.util.concurrent.ConcurrentLinkedQueue<java.lang.Runnable> r0 = r2.OooO0Oo
            r0.add(r3)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = com.google.android.exoplayer2.util.b40.OooO
            int r3 = r3.decrementAndGet(r2)
            int r0 = r2.OooO0o
            if (r3 < r0) goto L20
            return
        L20:
            java.util.concurrent.ConcurrentLinkedQueue<java.lang.Runnable> r3 = r2.OooO0Oo
            java.lang.Object r3 = r3.poll()
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            if (r3 == 0) goto L2b
            goto L0
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.b40.OooOOOo(java.lang.Runnable, boolean):void");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Close cannot be invoked on LimitingBlockingDispatcher".toString());
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public void dispatch(AbstractC1582ku kuVar, Runnable runnable) {
        OooOOOo(runnable, false);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public void dispatchYield(AbstractC1582ku kuVar, Runnable runnable) {
        OooOOOo(runnable, true);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        OooOOOo(runnable, false);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public String toString() {
        String str = this.OooO0oO;
        if (str != null) {
            return str;
        }
        return super.toString() + "[dispatcher = " + this.OooO0o0 + ']';
    }
}
