package tencent.p192fd;

import com.qq.ssw.v2.api.model.AppApiResponse;
import com.qq.ssw.v2.api.model.InviteConfig;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.fd.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C1962g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1962g f9232a = new C1962g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AppApiResponse appApiResponse = (AppApiResponse) obj;
        int i = C1956c0.f9211n0;
        C5964j.m2153e(appApiResponse, "it");
        return (InviteConfig) appApiResponse.getData();
    }
}
