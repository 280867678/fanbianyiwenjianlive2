package tencent.p232gm;

import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeFenLeiResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.gm.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C2186c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2186c f9936a = new C2186c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        TianMeiFakeResponse tianMeiFakeResponse = (TianMeiFakeResponse) obj;
        int i = TianMeiShiPinFragment.f9939n0;
        C5964j.m2153e(tianMeiFakeResponse, "it");
        return ((TianMeiFakeFenLeiResponse) tianMeiFakeResponse.getData()).getCates();
    }
}
