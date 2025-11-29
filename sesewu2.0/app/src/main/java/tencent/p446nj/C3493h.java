package tencent.p446nj;

import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NMResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.nj.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C3493h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3493h f14895a = new C3493h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        NMResponse nMResponse = (NMResponse) obj;
        int i = NingMengVideosListFragment.f14908p0;
        C5964j.m2153e(nMResponse, "it");
        return (List) nMResponse.getData();
    }
}
