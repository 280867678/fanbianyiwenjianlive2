package tencent.p558r7;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.Objects;
import tencent.p279i7.C2384c;
import tencent.p465o7.C3978ub;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.o9 */
/* loaded from: classes.dex */
public final class C4942o9 {

    /* renamed from: a */
    public long f19271a;

    /* renamed from: b */
    public long f19272b;

    /* renamed from: c */
    public final AbstractC4932o f19273c;

    /* renamed from: d */
    public final /* synthetic */ C4966q9 f19274d;

    public C4942o9(C4966q9 q9Var) {
        this.f19274d = q9Var;
        this.f19273c = new C4930n9(this, q9Var.f18755a);
        Objects.requireNonNull((C2384c) q9Var.f18755a.f18962n);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f19271a = elapsedRealtime;
        this.f19272b = elapsedRealtime;
    }

    /* renamed from: a */
    public final boolean m4039a(boolean z, boolean z2, long j) {
        this.f19274d.mo4266h();
        this.f19274d.m4334i();
        C3978ub.m5657b();
        if (!this.f19274d.f18755a.f18955g.m4241v(null, C4924n3.f19169f0)) {
            C4889k4 k4Var = this.f19274d.f18755a.m4158t().f19223o;
            Objects.requireNonNull((C2384c) this.f19274d.f18755a.f18962n);
            k4Var.m4118b(System.currentTimeMillis());
        } else if (this.f19274d.f18755a.m4171g()) {
            C4889k4 k4Var2 = this.f19274d.f18755a.m4158t().f19223o;
            Objects.requireNonNull((C2384c) this.f19274d.f18755a.f18962n);
            k4Var2.m4118b(System.currentTimeMillis());
        }
        long j2 = j - this.f19271a;
        if (z || j2 >= 1000) {
            if (!z2) {
                j2 = j - this.f19272b;
                this.f19272b = j;
            }
            this.f19274d.f18755a.mo4174d().f19586n.m3908b("Recording user engagement, ms", Long.valueOf(j2));
            Bundle bundle = new Bundle();
            bundle.putLong("_et", j2);
            C4943oa.m3982x(this.f19274d.f18755a.m4154x().m4358o(!this.f19274d.f18755a.f18955g.m4239x()), bundle, true);
            if (!z2) {
                this.f19274d.f18755a.m4156v().m4101p("auto", "_e", bundle);
            }
            this.f19271a = j;
            this.f19273c.m4043a();
            this.f19273c.m4042c(3600000L);
            return true;
        }
        this.f19274d.f18755a.mo4174d().f19586n.m3908b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j2));
        return false;
    }
}
