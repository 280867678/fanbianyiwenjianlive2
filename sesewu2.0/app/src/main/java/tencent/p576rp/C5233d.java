package tencent.p576rp;

import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDLoginResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.rp.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C5233d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5233d f20046a = new C5233d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ZYDResponse zYDResponse = (ZYDResponse) obj;
        int i = ZYDLaunchFragment.f20049g0;
        C5964j.m2153e(zYDResponse, "it");
        return ((ZYDLoginResponse) zYDResponse.getData()).getToken();
    }
}
