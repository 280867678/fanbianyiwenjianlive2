package tencent.p138dn;

import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQRecommendResponse;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.dn.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C1643a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1643a f8014a = new C1643a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        WQSQResponse wQSQResponse = (WQSQResponse) obj;
        int i = WQSQRecommendVideoFragment.f8023o0;
        C5964j.m2153e(wQSQResponse, "it");
        return ((WQSQRecommendResponse) wQSQResponse.getData()).getRecommend_list();
    }
}
