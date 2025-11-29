package org1.greenrobot.eventbus;

import java.util.logging.Level;

/* renamed from: h.a.a.b */
/* loaded from: classes2.dex */
public final class BackgroundPoster implements Runnable, Poster {

    /* renamed from: b */
    public final PendingPostQueue f20922b = new PendingPostQueue();

    /* renamed from: c */
    public final EventBus f20923c;

    /* renamed from: d */
    public volatile boolean f20924d;

    public BackgroundPoster(EventBus cVar) {
        this.f20923c = cVar;
    }

    @Override // p522h.p523a.p524a.Poster
    /* renamed from: a */
    public void mo295a(Subscription pVar, Object obj) {
        PendingPost a = PendingPost.m299a(pVar, obj);
        synchronized (this) {
            this.f20922b.m296a(a);
            if (!this.f20924d) {
                this.f20924d = true;
                this.f20923c.m326a().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                PendingPost a = this.f20922b.m297a(1000);
                if (a == null) {
                    synchronized (this) {
                        a = this.f20922b.m298a();
                        if (a == null) {
                            return;
                        }
                    }
                }
                this.f20923c.m325a(a);
            } catch (InterruptedException e) {
                Logger b = this.f20923c.m314b();
                Level level = Level.WARNING;
                b.mo278a(level, Thread.currentThread().getName() + " was interruppted", e);
                return;
            } finally {
                this.f20924d = false;
            }
        }
    }
}
