package com.io.liquidlink.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class b implements Runnable {
    final /* synthetic */ a a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar) {
        this.a = aVar;
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0006 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r4 = this;
        L_0x0000:
            com.io.liquidlink.d.a r0 = r4.a
            boolean r0 = com.io.liquidlink.d.a.a(r0)
            if (r0 == 0) goto L_0x0021
            com.io.liquidlink.d.a r0 = r4.a     // Catch: InterruptedException -> 0x001f
            java.util.concurrent.LinkedBlockingQueue r0 = com.io.liquidlink.d.a.b(r0)     // Catch: InterruptedException -> 0x001f
            r1 = 10
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS     // Catch: InterruptedException -> 0x001f
            r0.poll(r1, r3)     // Catch: InterruptedException -> 0x001f
            com.io.liquidlink.d.a r0 = r4.a     // Catch: InterruptedException -> 0x001f
            com.io.liquidlink.e.p r0 = com.io.liquidlink.d.a.c(r0)     // Catch: InterruptedException -> 0x001f
            r0.g()     // Catch: InterruptedException -> 0x001f
            goto L_0x0000
        L_0x001f:
            goto L_0x0000
        L_0x0021:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.d.b.run():void");
    }
}
