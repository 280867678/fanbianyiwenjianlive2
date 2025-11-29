package tencent.p735wt;

import java.util.logging.Level;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.wt.b */
/* loaded from: classes.dex */
public final class BackgroundPoster implements Runnable, Poster {

    /* renamed from: a */
    public final PendingPostQueue f23949a = new PendingPostQueue();

    /* renamed from: b */
    public final C6308c f23950b;

    /* renamed from: c */
    public volatile boolean f23951c;

    public BackgroundPoster(C6308c cVar) {
        this.f23950b = cVar;
    }

    @Override // tencent.p735wt.Poster
    /* renamed from: a */
    public void mo1708a(Subscription qVar, Object obj) {
        PendingPost a = PendingPost.m1711a(qVar, obj);
        synchronized (this) {
            this.f23949a.m1710a(a);
            if (!this.f23951c) {
                this.f23951c = true;
                this.f23950b.f23964j.execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost b;
        while (true) {
            try {
                PendingPostQueue kVar = this.f23949a;
                synchronized (kVar) {
                    if (kVar.f23988a == null) {
                        kVar.wait((long) IjkMediaCodecInfo.RANK_MAX);
                    }
                    b = kVar.m1709b();
                }
                if (b == null) {
                    synchronized (this) {
                        b = this.f23949a.m1709b();
                        if (b == null) {
                            return;
                        }
                    }
                }
                this.f23950b.m1724c(b);
            } catch (InterruptedException e) {
                AbstractC6311g gVar = this.f23950b.f23970p;
                Level level = Level.WARNING;
                gVar.mo1712b(level, Thread.currentThread().getName() + " was interruppted", e);
                return;
            } finally {
                this.f23951c = false;
            }
        }
    }
}
