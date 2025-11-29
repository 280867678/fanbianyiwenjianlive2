package tencent.p316jd;

import java.util.Objects;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p645u1.Closure;
import tencent.p762xp.SPRepo;

/* renamed from: tencent.jd.a0 */
/* loaded from: classes.dex */
public class HeiKeJiDashboardFragment implements Closure {
    public final /* synthetic */ C2683x this$0;

    public HeiKeJiDashboardFragment(C2683x xVar) {
        this.this$0 = xVar;
    }

    @Override // tencent.p645u1.Closure
    /* renamed from: a */
    public void mo1747a() {
        Objects.requireNonNull(SPRepo.m1193e());
        SharedPreferencesUtil dVar = SPRepo.f25592c;
        dVar.f6190b.putBoolean("sp_is_showed_hei_ke_ji_share_tip_dialog", true);
        dVar.f6190b.apply();
        this.this$0.f11839u0.m3423c();
    }
}
