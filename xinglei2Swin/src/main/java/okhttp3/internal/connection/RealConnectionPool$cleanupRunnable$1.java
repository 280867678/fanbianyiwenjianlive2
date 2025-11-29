package okhttp3.internal.connection;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"okhttp3/internal/connection/RealConnectionPool$cleanupRunnable$1", "Ljava/lang/Runnable;", "run", "", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class RealConnectionPool$cleanupRunnable$1 implements Runnable {
    final /* synthetic */ RealConnectionPool this$0;

    RealConnectionPool$cleanupRunnable$1(RealConnectionPool realConnectionPool) {
        this.this$0 = realConnectionPool;
    }

    public void run() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
    L_0x0000:
        r0 = r5.this$0;
        r1 = java.lang.System.nanoTime();
        r0 = r0.cleanup(r1);
        r2 = -1;
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 != 0) goto L_0x0011;
    L_0x0010:
        return;
    L_0x0011:
        r2 = r5.this$0;	 Catch:{ InterruptedException -> 0x0017 }
        okhttp3.internal.Util.lockAndWaitNanos(r2, r0);	 Catch:{ InterruptedException -> 0x0017 }
        goto L_0x0000;
    L_0x0017:
        r0 = r5.this$0;
        r0.evictAll();
        goto L_0x0000;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnectionPool$cleanupRunnable$1.run():void");
    }
}
