package tencent.p168el;

import com.qq.ssw.v2.nidongde.riye.api.model.RiYeResponse;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideoResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.el.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C1770d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1770d f8527a = new C1770d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        RiYeResponse riYeResponse = (RiYeResponse) obj;
        int i = RiYeVideosFragment.f8530q0;
        C5964j.m2153e(riYeResponse, "it");
        return ((RiYeVideoResponse) riYeResponse.getData()).getList();
    }
}
