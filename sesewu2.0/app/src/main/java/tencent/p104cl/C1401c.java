package tencent.p104cl;

import com.qq.ssw.v2.nidongde.riye.api.model.RiYeResponse;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeUserInfo;
import com.qq.ssw.v2.nidongde.riye.main.RiYeMainActivity;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.cl.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C1401c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1401c f6979a = new C1401c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        RiYeResponse riYeResponse = (RiYeResponse) obj;
        int i = RiYeMainActivity.f2944p;
        C5964j.m2153e(riYeResponse, "it");
        return (RiYeUserInfo) riYeResponse.getData();
    }
}
