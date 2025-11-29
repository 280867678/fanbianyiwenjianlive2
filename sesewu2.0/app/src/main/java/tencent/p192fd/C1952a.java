package tencent.p192fd;

import com.qq.ssw.v2.api.model.AppApiResponse;
import com.qq.ssw.v2.api.model.BindInviteCodeResponse;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p762xp.AccountRepo;

/* compiled from: lambda */
/* renamed from: tencent.fd.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C1952a implements AbstractC5960c {

    /* renamed from: a */
    public static final /* synthetic */ C1952a f9207a = new C1952a();

    @Override // tencent.p702vr.AbstractC5960c
    public final void accept(Object obj) {
        AppApiResponse appApiResponse = (AppApiResponse) obj;
        int i = BindInviteCodeFragment.f9257g0;
        if (appApiResponse.getCode() == 200) {
            AccountRepo.m1210d().m1198p(((BindInviteCodeResponse) appApiResponse.getData()).getExpired());
        }
        AnimatorSetCompat.m2317s0(((BindInviteCodeResponse) appApiResponse.getData()).getInviteDesc());
    }
}
