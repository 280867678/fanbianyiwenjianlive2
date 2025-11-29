package tencent.p558r7;

import android.os.SystemClock;
import java.util.Objects;
import tencent.p279i7.C2384c;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.n9 */
/* loaded from: classes.dex */
public final class C4930n9 extends AbstractC4932o {

    /* renamed from: e */
    public final /* synthetic */ C4942o9 f19246e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4930n9(C4942o9 o9Var, AbstractC4819e6 e6Var) {
        super(e6Var);
        this.f19246e = o9Var;
    }

    @Override // tencent.p558r7.AbstractC4932o
    /* renamed from: b */
    public final void mo3942b() {
        C4942o9 o9Var = this.f19246e;
        o9Var.f19274d.mo4266h();
        Objects.requireNonNull((C2384c) o9Var.f19274d.f18755a.f18962n);
        o9Var.m4039a(false, false, SystemClock.elapsedRealtime());
        C4791c2 n = o9Var.f19274d.f18755a.m4164n();
        Objects.requireNonNull((C2384c) o9Var.f19274d.f18755a.f18962n);
        n.m4283k(SystemClock.elapsedRealtime());
    }
}
