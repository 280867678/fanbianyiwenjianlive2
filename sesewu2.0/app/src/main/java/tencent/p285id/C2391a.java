package tencent.p285id;

import com.qq.ssw.v2.api.model.AppApiResponse;
import com.qq.ssw.v2.api.model.ReportResponse;
import com.qq.ssw.v2.main.MainActivityV2;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.id.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C2391a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2391a f10817a = new C2391a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AppApiResponse appApiResponse = (AppApiResponse) obj;
        int i = MainActivityV2.f2680x;
        C5964j.m2153e(appApiResponse, "it");
        return (ReportResponse) appApiResponse.getData();
    }
}
