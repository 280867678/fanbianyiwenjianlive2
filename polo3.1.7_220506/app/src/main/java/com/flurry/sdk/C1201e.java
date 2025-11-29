package com.flurry.sdk;

import com.flurry.sdk.AbstractC1320h;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* renamed from: com.flurry.sdk.e */
/* loaded from: classes.dex */
public final class C1201e extends C1285g {

    /* renamed from: b */
    public static Timer f2754b = new Timer("ExecutorQueue Global Timer", true);

    /* renamed from: a */
    public Executor f2755a;

    public C1201e(Executor executor, String str) {
        super(str);
        this.f2755a = executor;
    }

    @Override // com.flurry.sdk.C1350i
    public final synchronized boolean onActive(AbstractC1320h.C1322a aVar) {
        try {
            if (aVar.m19355a()) {
                aVar.run();
            } else {
                this.f2755a.execute(aVar);
            }
        } catch (Exception unused) {
            return false;
        }
        return true;
    }

    @Override // com.flurry.sdk.C1285g, com.flurry.sdk.C1350i, com.flurry.sdk.AbstractC1320h
    public final Future<Void> runAfter(Runnable runnable, long j) {
        final AbstractC1320h.C1322a aVar;
        if (runnable instanceof AbstractC1320h.C1322a) {
            aVar = (AbstractC1320h.C1322a) runnable;
        } else {
            aVar = new AbstractC1320h.C1322a(this, runnable);
        }
        TimerTask timerTask = new TimerTask() { // from class: com.flurry.sdk.e.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                AbstractC1320h.C1322a aVar2 = aVar;
                aVar2.f3013b.runAsync(aVar2);
            }
        };
        aVar.m19354a(timerTask);
        f2754b.schedule(timerTask, j);
        return aVar;
    }
}
