package tencent.p787yj;

import com.qq.ssw.v2.nidongde.papa51.api.model.PaPa51Response;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaRandUserResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.yj.n */
/* loaded from: classes.dex */
public final /* synthetic */ class C7037n implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C7037n f26566a = new C7037n();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        PaPa51Response paPa51Response = (PaPa51Response) obj;
        int i = PaPaLaunchFragment.f26568i0;
        C5964j.m2153e(paPa51Response, "it");
        return (PaPaRandUserResponse) paPa51Response.getData();
    }
}
