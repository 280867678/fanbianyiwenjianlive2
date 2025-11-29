package com.google.android.gms.measurement.internal;

import android.os.Handler;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.internal.measurement.HandlerC3297hw;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.g */
/* loaded from: classes.dex */
public abstract class AbstractC3647g {

    /* renamed from: b */
    private static volatile Handler f21035b;

    /* renamed from: a */
    private final AbstractC3646fz f21036a;

    /* renamed from: c */
    private final Runnable f21037c;

    /* renamed from: d */
    private volatile long f21038d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC3647g(AbstractC3646fz fzVar) {
        C2793aa.m19050a(fzVar);
        this.f21036a = fzVar;
        this.f21037c = new RunnableC3728j(this, fzVar);
    }

    /* renamed from: a */
    public abstract void mo16029a();

    /* renamed from: a */
    public final void m16213a(long j) {
        m16210c();
        if (j >= 0) {
            this.f21038d = this.f21036a.mo15663l().mo18446a();
            if (!m16209d().postDelayed(this.f21037c, j)) {
                this.f21036a.mo15690D_().m16450J_().m16428a("Failed to schedule delayed post. time", Long.valueOf(j));
            }
        }
    }

    /* renamed from: b */
    public final boolean m16211b() {
        return this.f21038d != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m16210c() {
        this.f21038d = 0L;
        m16209d().removeCallbacks(this.f21037c);
    }

    /* renamed from: d */
    private final Handler m16209d() {
        Handler handler;
        if (f21035b != null) {
            return f21035b;
        }
        synchronized (AbstractC3647g.class) {
            if (f21035b == null) {
                f21035b = new HandlerC3297hw(this.f21036a.mo15686H_().getMainLooper());
            }
            handler = f21035b;
        }
        return handler;
    }
}
