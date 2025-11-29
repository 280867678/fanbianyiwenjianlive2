package com.io.liquidlink.p069d;

import java.util.concurrent.TimeUnit;

/* access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.d.b */
public class RunnableC2069b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C2068a f1451a;

    RunnableC2069b(C2068a aVar) {
        this.f1451a = aVar;
    }

    public void run() {
        while (this.f1451a.f1445c) {
            try {
                this.f1451a.f1444a.poll(10, TimeUnit.SECONDS);
                this.f1451a.f1450h.mo33440g();
            } catch (InterruptedException unused) {
            }
        }
    }
}
