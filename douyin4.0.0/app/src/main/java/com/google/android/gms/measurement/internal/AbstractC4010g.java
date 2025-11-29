package com.google.android.gms.measurement.internal;

import android.os.Handler;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.internal.measurement.HandlerC3660hw;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.g */
/* loaded from: classes.dex */
public abstract class AbstractC4010g {

    /* renamed from: b */
    private static volatile Handler f23061b;

    /* renamed from: a */
    private final AbstractC4009fz f23062a;

    /* renamed from: c */
    private final Runnable f23063c;

    /* renamed from: d */
    private volatile long f23064d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC4010g(AbstractC4009fz fzVar) {
        C3156aa.m21635a(fzVar);
        this.f23062a = fzVar;
        this.f23063c = new RunnableC4091j(this, fzVar);
    }

    /* renamed from: a */
    public abstract void mo18614a();

    /* renamed from: a */
    public final void m18798a(long j) {
        m18795c();
        if (j >= 0) {
            this.f23064d = this.f23062a.mo18249l().mo21031a();
            if (!m18794d().postDelayed(this.f23063c, j)) {
                this.f23062a.mo18276C_().m19035I_().m19013a("Failed to schedule delayed post. time", Long.valueOf(j));
            }
        }
    }

    /* renamed from: b */
    public final boolean m18796b() {
        return this.f23064d != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m18795c() {
        this.f23064d = 0L;
        m18794d().removeCallbacks(this.f23063c);
    }

    /* renamed from: d */
    private final Handler m18794d() {
        Handler handler;
        if (f23061b != null) {
            return f23061b;
        }
        synchronized (AbstractC4010g.class) {
            if (f23061b == null) {
                f23061b = new HandlerC3660hw(this.f23062a.mo18272G_().getMainLooper());
            }
            handler = f23061b;
        }
        return handler;
    }
}
