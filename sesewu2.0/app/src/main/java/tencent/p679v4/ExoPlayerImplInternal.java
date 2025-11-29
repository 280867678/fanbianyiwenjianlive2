package tencent.p679v4;

import tencent.p679v4.Renderer;
import tencent.p774y6.SystemHandlerWrapper;

/* renamed from: tencent.v4.u0 */
/* loaded from: classes.dex */
public class ExoPlayerImplInternal implements Renderer.AbstractC5763a {
    public final /* synthetic */ C5768v0 this$0;

    public ExoPlayerImplInternal(C5768v0 v0Var) {
        this.this$0 = v0Var;
    }

    @Override // tencent.p679v4.Renderer.AbstractC5763a
    /* renamed from: a */
    public void mo2714a() {
        ((SystemHandlerWrapper) this.this$0.f22076g).m669e(2);
    }

    @Override // tencent.p679v4.Renderer.AbstractC5763a
    /* renamed from: b */
    public void mo2713b(long j) {
        if (j >= 2000) {
            this.this$0.f22062Q = true;
        }
    }
}
