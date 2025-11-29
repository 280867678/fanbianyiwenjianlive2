package tencent.p570rj;

import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NMResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.rj.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C5180c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5180c f19954a = new C5180c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        NMResponse nMResponse = (NMResponse) obj;
        int i = C5187m.f19964m0;
        C5964j.m2153e(nMResponse, "it");
        return (List) nMResponse.getData();
    }
}
