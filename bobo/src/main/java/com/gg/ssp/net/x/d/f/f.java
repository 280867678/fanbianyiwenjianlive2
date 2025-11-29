package com.gg.ssp.net.x.d.f;

/* access modifiers changed from: package-private */
/* compiled from: UriRequest */
public class f implements Runnable {
    final /* synthetic */ e a;

    f(e eVar) {
        this.a = eVar;
    }

    public void run() {
        try {
            this.a.e.b(this.a);
        } catch (Throwable th) {
            com.gg.ssp.net.x.a.b.f.b(th.getMessage(), th);
        }
    }
}
