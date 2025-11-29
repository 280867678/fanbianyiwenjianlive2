package tencent.p597sf;

import com.qq.ssw.v2.nidongde.hongxing.api.model.HXResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXSearchTuiJianResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.sf.j */
/* loaded from: classes.dex */
public final /* synthetic */ class C5304j implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5304j f20258a = new C5304j();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        HXResponse hXResponse = (HXResponse) obj;
        int i = C5307o.f20262n0;
        C5964j.m2153e(hXResponse, "it");
        return (HXSearchTuiJianResponse) hXResponse.getData();
    }
}
