package tencent.p075bo;

import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuFetchVideosByTagResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuResponse;

import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.bo.i */
/* loaded from: classes.dex */
public final /* synthetic */ class C1136i implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1136i f6137a = new C1136i();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiaoHuangShuResponse xiaoHuangShuResponse = (XiaoHuangShuResponse) obj;
        XiaoHuangShuDSPVideoFragment.C1145a aVar = XiaoHuangShuDSPVideoFragment.f6157v0;
        C5964j.m2153e(xiaoHuangShuResponse, "it");
        return ((XiaoHuangShuFetchVideosByTagResponse) xiaoHuangShuResponse.getData()).getNote_list();
    }
}
