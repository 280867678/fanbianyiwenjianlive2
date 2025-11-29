package tencent.p787yj;

import com.qq.ssw.v2.nidongde.papa51.api.model.PaPa51Response;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaToken;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.yj.k */
/* loaded from: classes.dex */
public final /* synthetic */ class C7034k implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C7034k f26563a = new C7034k();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        PaPa51Response paPa51Response = (PaPa51Response) obj;
        int i = PaPaLaunchFragment.f26568i0;
        C5964j.m2153e(paPa51Response, "it");
        return (PaPaToken) paPa51Response.getData();
    }
}
