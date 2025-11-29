package tencent.p665ul;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTUserInfo;
import java.util.Objects;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.C1532h0;
import tencent.p455ns.Unit;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;

/* compiled from: lambda */
/* renamed from: tencent.ul.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C5624a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5624a f21509a = new C5624a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = SMTLaunchFragment.f21517h0;
        C5964j.m2153e(kSResponse, "it");
        SPRepo e = SPRepo.m1193e();
        String str = C1532h0.f7587d;
        Objects.requireNonNull(e);
        SharedPreferencesUtil dVar = SPRepo.f25592c;
        dVar.f6190b.putString("sp_smt_device_id", str);
        dVar.f6190b.apply();
        C1532h0.f7588e = ((SMTUserInfo) kSResponse.getData()).getToken();
        return Unit.f15028a;
    }
}
