package tencent.p630th;

import com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTTokenModel;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.th.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C5485f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5485f f20768a = new C5485f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LTResponse lTResponse = (LTResponse) obj;
        int i = LTLaunchFragment.f20782i0;
        C5964j.m2153e(lTResponse, "it");
        return ((LTTokenModel) lTResponse.getResponse()).getToken();
    }
}
