package tencent.p533qd;

import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.qd.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C4593a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4593a f18114a = new C4593a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AiQuResponse aiQuResponse = (AiQuResponse) obj;
        int i = C4602l.f18123n0;
        C5964j.m2153e(aiQuResponse, "it");
        return (List) aiQuResponse.getData();
    }
}
