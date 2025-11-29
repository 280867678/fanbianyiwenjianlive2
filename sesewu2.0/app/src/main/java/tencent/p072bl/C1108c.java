package tencent.p072bl;

import com.qq.ssw.v2.nidongde.riye.api.model.RiYeResponse;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeUserInfo;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.bl.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C1108c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1108c f6096a = new C1108c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        RiYeResponse riYeResponse = (RiYeResponse) obj;
        int i = RiYeLaunchFragment.f6105g0;
        C5964j.m2153e(riYeResponse, "it");
        return (RiYeUserInfo) riYeResponse.getData();
    }
}
