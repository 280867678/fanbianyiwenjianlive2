package tencent.p316jd;

import tencent.p702vr.AbstractC5960c;
import tencent.p762xp.SPRepo;

/* compiled from: HeiKeJiDashboardFragment.java */
/* renamed from: tencent.jd.p0 */
/* loaded from: classes.dex */
public class C2673p0 implements AbstractC5960c<Throwable> {
    public final /* synthetic */ C2683x this$0;

    public C2673p0(C2683x xVar) {
        this.this$0 = xVar;
    }

    @Override // tencent.p702vr.AbstractC5960c
    public void accept(Throwable th) {
        this.this$0.f11829k0.setRefreshing(false);
        if (SPRepo.m1193e().m1195c().isEmpty()) {
            C2683x.m7717c1(this.this$0);
        }
    }
}
