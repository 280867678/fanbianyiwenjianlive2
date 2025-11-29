package com.gg.ssp.net.x.a.a;

import com.gg.ssp.net.x.a.d;

/* access modifiers changed from: package-private */
/* compiled from: TaskProxy */
public class k implements Runnable {
    final /* synthetic */ j a;

    k(j jVar) {
        this.a = jVar;
    }

    public void run() {
        try {
            if ((this.a.e) || this.a.isCancelled()) {
                throw new d("");
            }
            this.a.onStarted();
            if (!this.a.isCancelled()) {
                this.a.c.setResult(this.a.c.doBackground());
                this.a.setResult(this.a.c.getResult());
                if (!this.a.isCancelled()) {
                    this.a.onSuccess(this.a.c.getResult());
                    this.a.onFinished();
                    return;
                }
                throw new d("");
            }
            throw new d("");
        } catch (d e) {
            this.a.onCancelled(e);
        } catch (Throwable th) {
            this.a.onFinished();
            throw th;
        }
    }
}
