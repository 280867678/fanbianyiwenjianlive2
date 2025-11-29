package tencent.p136dl;

import com.qq.ssw.v2.nidongde.riye.api.model.RiYeResponse;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideoResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.dl.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C1626b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1626b f7984a = new C1626b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        RiYeResponse riYeResponse = (RiYeResponse) obj;
        int i = C1638o.f7996n0;
        C5964j.m2153e(riYeResponse, "it");
        return ((RiYeVideoResponse) riYeResponse.getData()).getList();
    }
}
