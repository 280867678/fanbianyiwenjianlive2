package tencent.p558r7;

import android.os.Handler;
import java.util.Objects;
import tencent.p279i7.C2384c;
import tencent.p465o7.HandlerC3967u0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.o */
/* loaded from: classes.dex */
public abstract class AbstractC4932o {

    /* renamed from: d */
    public static volatile Handler f19247d;

    /* renamed from: a */
    public final AbstractC4819e6 f19248a;

    /* renamed from: b */
    public final Runnable f19249b;

    /* renamed from: c */
    public volatile long f19250c;

    public AbstractC4932o(AbstractC4819e6 e6Var) {
        Objects.requireNonNull(e6Var, "null reference");
        this.f19248a = e6Var;
        this.f19249b = new RunnableC4920n(this, e6Var);
    }

    /* renamed from: a */
    public final void m4043a() {
        this.f19250c = 0L;
        m4041d().removeCallbacks(this.f19249b);
    }

    /* renamed from: b */
    public abstract void mo3942b();

    /* renamed from: c */
    public final void m4042c(long j) {
        m4043a();
        if (j >= 0) {
            Objects.requireNonNull((C2384c) this.f19248a.mo4172f());
            this.f19250c = System.currentTimeMillis();
            if (!m4041d().postDelayed(this.f19249b, j)) {
                this.f19248a.mo4174d().f19578f.m3908b("Failed to schedule delayed post. time", Long.valueOf(j));
            }
        }
    }

    /* renamed from: d */
    public final Handler m4041d() {
        Handler handler;
        if (f19247d != null) {
            return f19247d;
        }
        synchronized (AbstractC4932o.class) {
            if (f19247d == null) {
                f19247d = new HandlerC3967u0(this.f19248a.mo4173e().getMainLooper());
            }
            handler = f19247d;
        }
        return handler;
    }
}
