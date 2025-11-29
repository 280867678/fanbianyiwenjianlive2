package tencent.p731wp;

import com.qq.ssw.v2.api.model.AppApiResponse;
import com.qq.ssw.v2.api.model.PayConfig;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.wp.l */
/* loaded from: classes.dex */
public final /* synthetic */ class C6290l implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6290l f23904a = new C6290l();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AppApiResponse appApiResponse = (AppApiResponse) obj;
        int i = C6300x.f23918m0;
        C5964j.m2153e(appApiResponse, "it");
        return (PayConfig) appApiResponse.getData();
    }
}
