package tencent.p729wn;

import com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoRecommendVideosResponse;
import com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.wn.l */
/* loaded from: classes.dex */
public final /* synthetic */ class C6263l implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6263l f23846a = new C6263l();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiangYaoResponse xiangYaoResponse = (XiangYaoResponse) obj;
        XiangYaoDSPVideoFragment.C6267a aVar = XiangYaoDSPVideoFragment.f23861t0;
        C5964j.m2153e(xiangYaoResponse, "it");
        return ((XiangYaoRecommendVideosResponse) xiangYaoResponse.getData()).getData();
    }
}
