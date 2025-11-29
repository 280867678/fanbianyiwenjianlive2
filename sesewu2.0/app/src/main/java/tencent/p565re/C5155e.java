package tencent.p565re;

import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.re.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C5155e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5155e f19879a = new C5155e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        DXJResponse dXJResponse = (DXJResponse) obj;
        int i = DXJVideoFragment.f19881q0;
        C5964j.m2153e(dXJResponse, "it");
        return (List) dXJResponse.getData();
    }
}
