package tencent.p452np;

import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouResponse;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouTuiJian;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.np.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C3550b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3550b f15004a = new C3550b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YouShouResponse youShouResponse = (YouShouResponse) obj;
        int i = YouShouVideosFragment.f15012o0;
        C5964j.m2153e(youShouResponse, "it");
        return ((YouShouTuiJian) youShouResponse.getData()).getVideo().getContent();
    }
}
