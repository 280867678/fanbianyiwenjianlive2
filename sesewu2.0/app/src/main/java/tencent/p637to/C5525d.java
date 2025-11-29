package tencent.p637to;

import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoFetchTokenResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import tencent.p127dc.C1560v0;
import tencent.p455ns.Unit;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.to.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C5525d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5525d f20855a = new C5525d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiongMaoResponse xiongMaoResponse = (XiongMaoResponse) obj;
        int i = XiongMaoLaunchFragment.f20858h0;
        C5964j.m2153e(xiongMaoResponse, "it");
        C1560v0.f7763o = ((XiongMaoFetchTokenResponse) xiongMaoResponse.getData()).getToken();
        return Unit.f15028a;
    }
}
