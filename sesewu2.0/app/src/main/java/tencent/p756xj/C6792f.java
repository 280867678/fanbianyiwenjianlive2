package tencent.p756xj;

import com.qq.ssw.v2.nidongde.papa51.api.model.PaPa51Response;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaDSPResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.xj.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C6792f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6792f f25472a = new C6792f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        PaPa51Response paPa51Response = (PaPa51Response) obj;
        PaPa51DSPVideoFragment.C6794a aVar = PaPa51DSPVideoFragment.f25484s0;
        C5964j.m2153e(paPa51Response, "it");
        return ((PaPaDSPResponse) paPa51Response.getData()).getRows();
    }
}
