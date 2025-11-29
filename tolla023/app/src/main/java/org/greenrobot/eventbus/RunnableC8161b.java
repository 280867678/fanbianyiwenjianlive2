package org.greenrobot.eventbus;

import java.util.logging.Level;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.b */
/* loaded from: classes2.dex */
public final class RunnableC8161b implements Runnable, AbstractC8177l {

    /* renamed from: a */
    private final C8176k f31626a = new C8176k();

    /* renamed from: b */
    private final C8162c f31627b;

    /* renamed from: c */
    private volatile boolean f31628c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC8161b(C8162c c8162c) {
        this.f31627b = c8162c;
    }

    @Override // org.greenrobot.eventbus.AbstractC8177l
    /* renamed from: a */
    public void mo147a(C8183q c8183q, Object obj) {
        C8175j m152a = C8175j.m152a(c8183q, obj);
        synchronized (this) {
            this.f31626a.m150a(m152a);
            if (!this.f31628c) {
                this.f31628c = true;
                this.f31627b.m176d().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                C8175j m148c = this.f31626a.m148c(IjkMediaCodecInfo.RANK_MAX);
                if (m148c == null) {
                    synchronized (this) {
                        m148c = this.f31626a.m149b();
                        if (m148c == null) {
                            return;
                        }
                    }
                }
                this.f31627b.m173g(m148c);
            } catch (InterruptedException e) {
                AbstractC8169g m175e = this.f31627b.m175e();
                Level level = Level.WARNING;
                m175e.mo132b(level, Thread.currentThread().getName() + " was interruppted", e);
                return;
            } finally {
                this.f31628c = false;
            }
        }
    }
}
