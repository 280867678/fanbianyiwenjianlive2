package tencent.p576rp;

import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDIP;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.rp.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C5230a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5230a f20043a = new C5230a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ZYDResponse zYDResponse = (ZYDResponse) obj;
        int i = ZYDLaunchFragment.f20049g0;
        C5964j.m2153e(zYDResponse, "it");
        return ((ZYDIP) zYDResponse.getData()).getIp();
    }
}
