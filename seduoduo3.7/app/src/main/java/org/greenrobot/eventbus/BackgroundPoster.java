package org.greenrobot.eventbus;

import java.util.logging.Level;

/* loaded from: classes3.dex */
public final class BackgroundPoster implements Runnable, Poster {

    /* renamed from: a */
    public final PendingPostQueue f44228a = new PendingPostQueue();

    /* renamed from: b */
    public final EventBus f44229b;

    /* renamed from: c */
    public volatile boolean f44230c;

    public BackgroundPoster(EventBus eventBus) {
        this.f44229b = eventBus;
    }

    @Override // org.greenrobot.eventbus.Poster
    /* renamed from: a */
    public void mo388a(Subscription subscription, Object obj) {
        PendingPost a = PendingPost.m392a(subscription, obj);
        synchronized (this) {
            this.f44228a.m389a(a);
            if (!this.f44230c) {
                this.f44230c = true;
                this.f44229b.m408b().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                PendingPost a = this.f44228a.m390a(1000);
                if (a == null) {
                    synchronized (this) {
                        a = this.f44228a.m391a();
                        if (a == null) {
                            return;
                        }
                    }
                }
                this.f44229b.m412a(a);
            } catch (InterruptedException e) {
                Logger c = this.f44229b.m405c();
                Level level = Level.WARNING;
                c.mo396a(level, Thread.currentThread().getName() + " was interruppted", e);
                return;
            } finally {
                this.f44230c = false;
            }
        }
    }
}
