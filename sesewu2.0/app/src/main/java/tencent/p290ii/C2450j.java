package tencent.p290ii;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuDetailResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ii.j */
/* loaded from: classes.dex */
public final /* synthetic */ class C2450j implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2450j f10900a = new C2450j();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ManManLuResponse manManLuResponse = (ManManLuResponse) obj;
        int i = C2453p.f10906o0;
        C5964j.m2153e(manManLuResponse, "it");
        return (ManManLuDetailResponse) manManLuResponse.getSuccess();
    }
}
