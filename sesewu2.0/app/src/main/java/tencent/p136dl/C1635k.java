package tencent.p136dl;

import com.qq.ssw.v2.nidongde.riye.api.model.RiYeResponse;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideoResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.dl.k */
/* loaded from: classes.dex */
public final /* synthetic */ class C1635k implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1635k f7993a = new C1635k();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        RiYeResponse riYeResponse = (RiYeResponse) obj;
        int i = C1638o.f7996n0;
        C5964j.m2153e(riYeResponse, "it");
        return ((RiYeVideoResponse) riYeResponse.getData()).getList();
    }
}
