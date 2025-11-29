package com.gg.ssp.video.a;

import java.util.concurrent.Callable;

/* access modifiers changed from: package-private */
/* compiled from: Pinger */
public class r implements Callable<Boolean> {
    final /* synthetic */ p a;

    private r(p pVar) {
        this.a = pVar;
    }

    /* renamed from: a */
    public Boolean call() {
        return Boolean.valueOf(p.a(this.a));
    }
}
