package org.greenrobot.eventbus;

import java.util.logging.Level;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.b */
/* loaded from: classes2.dex */
public final class RunnableC7785b implements Runnable, AbstractC7801l {

    /* renamed from: a */
    private final C7800k f30728a = new C7800k();

    /* renamed from: b */
    private final C7786c f30729b;

    /* renamed from: c */
    private volatile boolean f30730c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC7785b(C7786c c7786c) {
        this.f30729b = c7786c;
    }

    @Override // org.greenrobot.eventbus.AbstractC7801l
    /* renamed from: a */
    public void mo147a(C7807q c7807q, Object obj) {
        C7799j m152a = C7799j.m152a(c7807q, obj);
        synchronized (this) {
            this.f30728a.m150a(m152a);
            if (!this.f30730c) {
                this.f30730c = true;
                this.f30729b.m176d().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                C7799j m148c = this.f30728a.m148c(IjkMediaCodecInfo.RANK_MAX);
                if (m148c == null) {
                    synchronized (this) {
                        m148c = this.f30728a.m149b();
                        if (m148c == null) {
                            return;
                        }
                    }
                }
                this.f30729b.m173g(m148c);
            } catch (InterruptedException e) {
                AbstractC7793g m175e = this.f30729b.m175e();
                Level level = Level.WARNING;
                m175e.mo132b(level, Thread.currentThread().getName() + " was interruppted", e);
                return;
            } finally {
                this.f30730c = false;
            }
        }
    }
}
