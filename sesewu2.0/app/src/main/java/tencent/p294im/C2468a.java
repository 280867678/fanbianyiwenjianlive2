package tencent.p294im;

import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeZhuanTiResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.im.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C2468a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2468a f10932a = new C2468a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        TianMeiFakeResponse tianMeiFakeResponse = (TianMeiFakeResponse) obj;
        int i = TianMeiZhuanTiFragment.f10938n0;
        C5964j.m2153e(tianMeiFakeResponse, "it");
        return ((TianMeiFakeZhuanTiResponse) tianMeiFakeResponse.getData()).getCates();
    }
}
