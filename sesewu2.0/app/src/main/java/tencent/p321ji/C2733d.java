package tencent.p321ji;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuTokenResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ji.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C2733d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2733d f11921a = new C2733d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ManManLuTokenResponse manManLuTokenResponse = (ManManLuTokenResponse) obj;
        int i = ManManLuLaunchFragment.f11933j0;
        C5964j.m2153e(manManLuTokenResponse, "it");
        return manManLuTokenResponse.getToken();
    }
}
