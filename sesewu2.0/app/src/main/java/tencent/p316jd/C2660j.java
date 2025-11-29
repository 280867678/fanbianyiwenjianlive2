package tencent.p316jd;

import com.qq.ssw.v2.api.model.AppApiResponse;
import com.qq.ssw.v2.api.model.PayConfig;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.jd.j */
/* loaded from: classes.dex */
public final /* synthetic */ class C2660j implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2660j f11791a = new C2660j();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AppApiResponse appApiResponse = (AppApiResponse) obj;
        int i = SelfDashboardFragment.f11810j0;
        C5964j.m2153e(appApiResponse, "it");
        return (PayConfig) appApiResponse.getData();
    }
}
