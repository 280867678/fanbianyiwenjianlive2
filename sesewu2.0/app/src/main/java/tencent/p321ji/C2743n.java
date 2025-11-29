package tencent.p321ji;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuTokenResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ji.n */
/* loaded from: classes.dex */
public final /* synthetic */ class C2743n implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2743n f11932a = new C2743n();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ManManLuResponse manManLuResponse = (ManManLuResponse) obj;
        int i = ManManLuLaunchFragment.f11933j0;
        C5964j.m2153e(manManLuResponse, "it");
        return (ManManLuTokenResponse) manManLuResponse.getSuccess();
    }
}
