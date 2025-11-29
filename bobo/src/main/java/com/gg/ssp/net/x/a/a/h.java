package com.gg.ssp.net.x.a.a;

/* access modifiers changed from: package-private */
/* compiled from: PriorityRunnable */
public class h implements Runnable {
    long a;
    public final c b;
    private final Runnable c;

    public h(c cVar, Runnable runnable) {
        this.b = cVar == null ? c.DEFAULT : cVar;
        this.c = runnable;
    }

    public final void run() {
        this.c.run();
    }
}
