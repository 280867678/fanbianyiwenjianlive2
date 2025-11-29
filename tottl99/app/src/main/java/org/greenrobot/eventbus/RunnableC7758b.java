package org.greenrobot.eventbus;

import java.util.logging.Level;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.b */
/* loaded from: classes2.dex */
public final class RunnableC7758b implements Runnable, AbstractC7774l {

    /* renamed from: a */
    private final C7773k f27879a = new C7773k();

    /* renamed from: b */
    private final C7759c f27880b;

    /* renamed from: c */
    private volatile boolean f27881c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC7758b(C7759c c7759c) {
        this.f27880b = c7759c;
    }

    @Override // org.greenrobot.eventbus.AbstractC7774l
    /* renamed from: a */
    public void mo26417a(C7780q c7780q, Object obj) {
        C7772j m32715a = C7772j.m32715a(c7780q, obj);
        synchronized (this) {
            this.f27879a.mo26438a(m32715a);
            if (!this.f27881c) {
                this.f27881c = true;
                this.f27880b.mo26420d().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                C7772j mo26440c = this.f27879a.mo26440c(IjkMediaCodecInfo.RANK_MAX);
                if (mo26440c == null) {
                    synchronized (this) {
                        mo26440c = this.f27879a.mo26439b();
                        if (mo26440c == null) {
                            return;
                        }
                    }
                }
                this.f27880b.mo26422g(mo26440c);
            } catch (InterruptedException e) {
                AbstractC7766g mo26421e = this.f27880b.mo26421e();
                Level level = Level.WARNING;
                mo26421e.mo26435b(level, Thread.currentThread().getName() + " was interruppted", e);
                return;
            } finally {
                this.f27881c = false;
            }
        }
    }
}
