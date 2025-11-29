package org.greenrobot.eventbus;

import java.util.logging.Level;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.b */
/* loaded from: classes3.dex */
public final class RunnableC21093b implements Runnable, AbstractC21110k {

    /* renamed from: a */
    private final C21109j f65482a = new C21109j();

    /* renamed from: b */
    private final C21094c f65483b;

    /* renamed from: c */
    private volatile boolean f65484c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC21093b(C21094c cVar) {
        this.f65483b = cVar;
    }

    @Override // org.greenrobot.eventbus.AbstractC21110k
    /* renamed from: a */
    public void mo2849a(C21116p pVar, Object obj) {
        C21108i a = C21108i.m2853a(pVar, obj);
        synchronized (this) {
            this.f65482a.m2850a(a);
            if (!this.f65484c) {
                this.f65484c = true;
                this.f65483b.m2885e().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                C21108i a = this.f65482a.m2851a(1000);
                if (a == null) {
                    synchronized (this) {
                        a = this.f65482a.m2852a();
                        if (a == null) {
                            return;
                        }
                    }
                }
                this.f65483b.m2899a(a);
            } catch (InterruptedException e) {
                AbstractC21101f f = this.f65483b.m2883f();
                Level level = Level.WARNING;
                f.mo2857a(level, Thread.currentThread().getName() + " was interruppted", e);
                return;
            } finally {
                this.f65484c = false;
            }
        }
    }
}
