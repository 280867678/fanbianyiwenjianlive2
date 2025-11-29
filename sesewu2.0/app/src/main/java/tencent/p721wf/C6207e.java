package tencent.p721wf;

import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCollectionContentResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.wf.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C6207e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6207e f23737a = new C6207e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KHResponse kHResponse = (KHResponse) obj;
        int i = KHCollectionContentFragment.f23741r0;
        C5964j.m2153e(kHResponse, "it");
        return ((KHCollectionContentResponse) kHResponse.getData()).getRecords();
    }
}
