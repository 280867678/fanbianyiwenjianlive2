package tencent.p814zf;

import com.qq.ssw.v2.nidongde.p010kh.api.model.KHResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHZQLabelContentsResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.zf.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C7212b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C7212b f27466a = new C7212b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KHResponse kHResponse = (KHResponse) obj;
        int i = KHLabelContentFragment.f27477n0;
        C5964j.m2153e(kHResponse, "it");
        return ((KHZQLabelContentsResponse) kHResponse.getData()).getRecords();
    }
}
