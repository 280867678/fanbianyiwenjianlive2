package tencent.p073bm;

import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiLoginResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.bm.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C1118d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1118d f6110a = new C1118d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        TianMeiFakeResponse tianMeiFakeResponse = (TianMeiFakeResponse) obj;
        int i = TianMeiFakeLaunchFragment.f6117i0;
        C5964j.m2153e(tianMeiFakeResponse, "it");
        return ((TianMeiLoginResponse) tianMeiFakeResponse.getData()).getToken();
    }
}
