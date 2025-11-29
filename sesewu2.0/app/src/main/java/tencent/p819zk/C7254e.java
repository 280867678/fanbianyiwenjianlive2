package tencent.p819zk;

import com.qq.ssw.v2.nidongde.riye.api.model.RiYeResponse;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeZhuanTiResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.zk.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C7254e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C7254e f27544a = new C7254e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        RiYeResponse riYeResponse = (RiYeResponse) obj;
        int i = RiYeCategoryFragment.f27546n0;
        C5964j.m2153e(riYeResponse, "it");
        return ((RiYeZhuanTiResponse) riYeResponse.getData()).getList();
    }
}
