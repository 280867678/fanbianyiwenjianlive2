package tencent.p679v4;

import tencent.p679v4.Timeline;

/* renamed from: tencent.v4.m0 */
/* loaded from: classes.dex */
public class DefaultControlDispatcher implements ControlDispatcher {

    /* renamed from: a */
    public final Timeline.C5791c f21939a;

    /* renamed from: b */
    public long f21940b;

    /* renamed from: c */
    public long f21941c;

    public DefaultControlDispatcher() {
        this(15000L, 5000L);
    }

    /* renamed from: g */
    public static void m2771g(Player o1Var, long j) {
        long currentPosition = o1Var.getCurrentPosition() + j;
        long duration = o1Var.getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        o1Var.mo2601l(o1Var.mo2632O(), Math.max(currentPosition, 0L));
    }

    /* renamed from: a */
    public boolean m2777a(Player o1Var) {
        if (!m2773e() || !o1Var.mo2764v()) {
            return true;
        }
        m2771g(o1Var, this.f21941c);
        return true;
    }

    /* renamed from: b */
    public boolean m2776b(Player o1Var) {
        Timeline J = o1Var.mo2637J();
        if (J.m2566q() || o1Var.mo2607h()) {
            return true;
        }
        int O = o1Var.mo2632O();
        J.m2567n(O, this.f21939a);
        int B = o1Var.mo2766B();
        if (B != -1) {
            o1Var.mo2601l(B, -9223372036854775807L);
            return true;
        } else if (!this.f21939a.m2558c() || !this.f21939a.f22281i) {
            return true;
        } else {
            o1Var.mo2601l(O, -9223372036854775807L);
            return true;
        }
    }

    /* renamed from: c */
    public boolean m2775c(Player o1Var) {
        Timeline J = o1Var.mo2637J();
        if (!J.m2566q() && !o1Var.mo2607h()) {
            int O = o1Var.mo2632O();
            J.m2567n(O, this.f21939a);
            int m = o1Var.mo2765m();
            boolean z = this.f21939a.m2558c() && !this.f21939a.f22280h;
            if (m != -1 && (o1Var.getCurrentPosition() <= 3000 || z)) {
                o1Var.mo2601l(m, -9223372036854775807L);
            } else if (!z) {
                o1Var.mo2601l(O, 0L);
            }
        }
        return true;
    }

    /* renamed from: d */
    public boolean m2774d(Player o1Var) {
        if (!m2772f() || !o1Var.mo2764v()) {
            return true;
        }
        m2771g(o1Var, -this.f21940b);
        return true;
    }

    /* renamed from: e */
    public boolean m2773e() {
        return this.f21941c > 0;
    }

    /* renamed from: f */
    public boolean m2772f() {
        return this.f21940b > 0;
    }

    public DefaultControlDispatcher(long j, long j2) {
        this.f21941c = j;
        this.f21940b = j2;
        this.f21939a = new Timeline.C5791c();
    }
}
