package tencent.p073bm;

import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiUserInfoResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.bm.i */
/* loaded from: classes.dex */
public final /* synthetic */ class C1123i implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1123i f6115a = new C1123i();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        TianMeiFakeResponse tianMeiFakeResponse = (TianMeiFakeResponse) obj;
        int i = TianMeiFakeLaunchFragment.f6117i0;
        C5964j.m2153e(tianMeiFakeResponse, "it");
        return Integer.valueOf(((TianMeiUserInfoResponse) tianMeiFakeResponse.getData()).getId());
    }
}
