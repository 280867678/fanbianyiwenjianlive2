package tencent.p768y0;

import android.view.View;
import tencent.p334k0.CancellationSignal;

/* renamed from: tencent.y0.q */
/* loaded from: classes.dex */
public class FragmentAnim implements CancellationSignal.AbstractC2811a {

    /* renamed from: a */
    public final /* synthetic */ Fragment f26087a;

    public FragmentAnim(Fragment mVar) {
        this.f26087a = mVar;
    }

    @Override // tencent.p334k0.CancellationSignal.AbstractC2811a
    /* renamed from: a */
    public void mo818a() {
        if (this.f26087a.m896z() != null) {
            View z = this.f26087a.m896z();
            this.f26087a.m942O0(null);
            z.clearAnimation();
        }
        this.f26087a.m938Q0(null);
    }
}
