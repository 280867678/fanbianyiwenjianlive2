package tencent.p628tf;

import com.qq.ssw.v2.nidongde.hongxing.api.model.HXHotResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.tf.j */
/* loaded from: classes.dex */
public final /* synthetic */ class C5469j implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5469j f20643a = new C5469j();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        HXResponse hXResponse = (HXResponse) obj;
        int i = HXReDianListFragment.f20652o0;
        C5964j.m2153e(hXResponse, "it");
        return ((HXHotResponse) hXResponse.getData()).getLists();
    }
}
