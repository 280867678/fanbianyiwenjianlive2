package com.google.android.exoplayer2.util;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: com.google.android.exoplayer2.util.dz */
/* loaded from: classes5.dex */
public final class C1340dz extends C1622lz {
    public static final AtomicIntegerFieldUpdater OooO0OO = AtomicIntegerFieldUpdater.newUpdater(C1340dz.class, "_resumed");
    public volatile int _resumed;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C1340dz(com.google.android.exoplayer2.util.AbstractC1476hu<?> r3, java.lang.Throwable r4, boolean r5) {
        /*
            r2 = this;
            if (r4 == 0) goto L3
            goto L1e
        L3:
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Continuation "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = " was cancelled normally"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
        L1e:
            r2.<init>(r4, r5)
            r3 = 0
            r2._resumed = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C1340dz.<init>(com.google.android.exoplayer2.util.hu, java.lang.Throwable, boolean):void");
    }

    public final boolean OooO0OO() {
        return OooO0OO.compareAndSet(this, 0, 1);
    }
}
