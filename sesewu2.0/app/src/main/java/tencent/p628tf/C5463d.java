package tencent.p628tf;

import com.qq.ssw.v2.nidongde.hongxing.api.model.HXLiveResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.tf.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C5463d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5463d f20636a = new C5463d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        HXResponse hXResponse = (HXResponse) obj;
        int i = HXLiveListFragment.f20647n0;
        C5964j.m2153e(hXResponse, "it");
        return ((HXLiveResponse) hXResponse.getData()).getLists();
    }
}
