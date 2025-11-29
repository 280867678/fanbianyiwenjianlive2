package com;

/* compiled from: ۖۢۢۖۢۢۢۖۢۖۢۢۢۖۖۖۢۢۖۖۖۢۢۖۖۖۢۖۖۢ */
/* renamed from: com.oS */
/* loaded from: classes6.dex */
public class RunnableC8585oS implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C8586oT f27673a;

    public RunnableC8585oS(C8586oT oTVar) {
        this.f27673a = oTVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            long a = this.f27673a.m42094a(System.nanoTime());
            if (a != -1) {
                if (a > 0) {
                    long j = a / 1000000;
                    long j2 = a - (1000000 * j);
                    synchronized (this.f27673a) {
                        try {
                            this.f27673a.wait(j, (int) j2);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            } else {
                return;
            }
        }
    }
}
