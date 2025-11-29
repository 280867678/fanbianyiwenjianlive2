package com;

/* compiled from: ۖۖۢۢۢۢۢۖۢۖۢۖۢۢۖۖۢۢۢۢۢۖۖۖۢۖۢۖۢۖ */
/* renamed from: com.ry */
/* loaded from: classes6.dex */
public final class C11471ry extends Thread {
    public C11471ry() {
        super("Okio Watchdog");
        setDaemon(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
        r1.mo52379h();
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r3 = this;
        L0:
            java.lang.Class<com.cm> r0 = com.C3992cm.class
            monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
            com.cm r1 = com.C3992cm.m57172i()     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            goto L0
        Lb:
            com.cm r2 = com.C3992cm.f11677j     // Catch: java.lang.Throwable -> L19
            if (r1 != r2) goto L14
            r1 = 0
            com.C3992cm.f11677j = r1     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return
        L14:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            r1.mo52379h()     // Catch: java.lang.InterruptedException -> L0
            goto L0
        L19:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            goto L1d
        L1c:
            throw r1
        L1d:
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C11471ry.run():void");
    }
}
