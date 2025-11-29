package tencent.p316jd;

import com.qq.entity.HeiKeJiV3Data;
import com.qq.ssw.v2.api.model.AppApiResponse;
import java.util.Objects;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p686vb.GsonUtil;
import tencent.p702vr.AbstractC5960c;
import tencent.p762xp.SPRepo;

/* compiled from: HeiKeJiDashboardFragment.java */
/* renamed from: tencent.jd.o0 */
/* loaded from: classes.dex */
public class C2671o0 implements AbstractC5960c<AppApiResponse<HeiKeJiV3Data>> {
    public final /* synthetic */ C2683x this$0;

    public C2671o0(C2683x xVar) {
        this.this$0 = xVar;
    }

    @Override // tencent.p702vr.AbstractC5960c
    public void accept(AppApiResponse<HeiKeJiV3Data> appApiResponse) {
        AppApiResponse<HeiKeJiV3Data> appApiResponse2 = appApiResponse;
        this.this$0.f11829k0.setRefreshing(false);
        try {
            if (appApiResponse2.getCode() == 200) {
                SPRepo e = SPRepo.m1193e();
                String c = GsonUtil.m2229c(appApiResponse2.getData());
                Objects.requireNonNull(e);
                SharedPreferencesUtil dVar = SPRepo.f25592c;
                dVar.f6190b.putString("sp_key_hei_ke_ji_content", c);
                dVar.f6190b.apply();
                this.this$0.m7715e1(appApiResponse2.getData());
                this.this$0.f11830l0.setVisibility(8);
            } else {
                this.this$0.f11829k0.setRefreshing(false);
                if (SPRepo.m1193e().m1195c().isEmpty()) {
                    C2683x.m7717c1(this.this$0);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            if (SPRepo.m1193e().m1195c().isEmpty()) {
                C2683x.m7717c1(this.this$0);
            }
            this.this$0.f11829k0.setRefreshing(false);
        }
    }
}
