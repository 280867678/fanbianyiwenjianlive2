package tencent.p137dm;

import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeFenLeiResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.dm.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C1639a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1639a f8004a = new C1639a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        TianMeiFakeResponse tianMeiFakeResponse = (TianMeiFakeResponse) obj;
        int i = TianMeiFenLeiFragment.f8010n0;
        C5964j.m2153e(tianMeiFakeResponse, "it");
        return ((TianMeiFakeFenLeiResponse) tianMeiFakeResponse.getData()).getCates();
    }
}
