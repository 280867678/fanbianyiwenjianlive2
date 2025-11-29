package tencent.p446nj;

import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NMResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.nj.m */
/* loaded from: classes.dex */
public final /* synthetic */ class C3498m implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3498m f14901a = new C3498m();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        NMResponse nMResponse = (NMResponse) obj;
        int i = NingMengVideosListFragment.f14908p0;
        C5964j.m2153e(nMResponse, "it");
        return (List) nMResponse.getData();
    }
}
