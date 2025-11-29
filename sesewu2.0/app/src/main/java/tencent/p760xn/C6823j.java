package tencent.p760xn;

import com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoRecommendVideosResponse;
import com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.xn.j */
/* loaded from: classes.dex */
public final /* synthetic */ class C6823j implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6823j f25542a = new C6823j();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiangYaoResponse xiangYaoResponse = (XiangYaoResponse) obj;
        int i = XiangYaoDSPVideoListFragment.f25543r0;
        C5964j.m2153e(xiangYaoResponse, "it");
        return ((XiangYaoRecommendVideosResponse) xiangYaoResponse.getData()).getData();
    }
}
