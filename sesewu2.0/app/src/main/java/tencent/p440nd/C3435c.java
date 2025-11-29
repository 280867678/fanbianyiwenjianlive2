package tencent.p440nd;

import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuRandomResponse;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.nd.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C3435c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3435c f14791a = new C3435c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AiQuResponse aiQuResponse = (AiQuResponse) obj;
        int i = AiQuHotFragment.f14795n0;
        C5964j.m2153e(aiQuResponse, "it");
        return (AiQuRandomResponse) aiQuResponse.getData();
    }
}
