package tencent.p441ne;

import com.qq.entity.Videosource;
import com.qq.ssw.v2.api.model.AppApiResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ne.n */
/* loaded from: classes.dex */
public final /* synthetic */ class C3452n implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3452n f14816a = new C3452n();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AppApiResponse appApiResponse = (AppApiResponse) obj;
        int i = NiDongDeDashboardFragment.f14823n0;
        C5964j.m2153e(appApiResponse, "it");
        return (Videosource) appApiResponse.getData();
    }
}
