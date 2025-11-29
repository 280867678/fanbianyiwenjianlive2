package tencent.p725wj;

import com.qq.ssw.v2.nidongde.papa51.api.model.PaPa51Response;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideosResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.wj.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C6220d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6220d f23770a = new C6220d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        PaPa51Response paPa51Response = (PaPa51Response) obj;
        int i = PaPaCategoryVideosFragment.f23781q0;
        C5964j.m2153e(paPa51Response, "it");
        return ((PaPaVideosResponse) paPa51Response.getData()).getRows();
    }
}
