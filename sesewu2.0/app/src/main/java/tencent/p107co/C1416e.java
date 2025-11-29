package tencent.p107co;

import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuFetchVideosByUserResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.co.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C1416e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1416e f7004a = new C1416e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiaoHuangShuResponse xiaoHuangShuResponse = (XiaoHuangShuResponse) obj;
        int i = XiaoHuangShuDSPVideoListFragment.f7010r0;
        C5964j.m2153e(xiaoHuangShuResponse, "it");
        return ((XiaoHuangShuFetchVideosByUserResponse) xiaoHuangShuResponse.getData()).getList();
    }
}
