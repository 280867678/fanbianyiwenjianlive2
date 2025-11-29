package tencent.p297ip;

import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouReMenData;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ip.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C2481d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2481d f10956a = new C2481d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YouShouResponse youShouResponse = (YouShouResponse) obj;
        int i = YouShouCategoryFragment.f10961o0;
        C5964j.m2153e(youShouResponse, "it");
        return ((YouShouReMenData) youShouResponse.getData()).getContent();
    }
}
