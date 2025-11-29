package tencent.p038ai;

import com.qq.ssw.v2.nidongde.madou.api.model.response.MDLoginResponse;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDResponse;
import java.util.Objects;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.C1553s;
import tencent.p455ns.Unit;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;

/* compiled from: lambda */
/* renamed from: tencent.ai.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C0899b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C0899b f5517a = new C0899b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        MDResponse mDResponse = (MDResponse) obj;
        int i = MDLaunchFragment.f5526i0;
        C5964j.m2153e(mDResponse, "it");
        SPRepo e = SPRepo.m1193e();
        String deviceid = ((MDLoginResponse) mDResponse.getData()).getDeviceid();
        Objects.requireNonNull(e);
        SharedPreferencesUtil dVar = SPRepo.f25592c;
        dVar.f6190b.putString("sp_md_device_id_v2", deviceid);
        dVar.f6190b.apply();
        C1553s.f7713h = Integer.valueOf(((MDLoginResponse) mDResponse.getData()).getUser_id());
        C1553s.f7710e = Integer.valueOf(((MDLoginResponse) mDResponse.getData()).getUser_id());
        ((MDLoginResponse) mDResponse.getData()).getDeviceid();
        C1553s.f7712g = Integer.valueOf(((MDLoginResponse) mDResponse.getData()).getToken());
        return Unit.f15028a;
    }
}
