package tencent.p107co;

import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuDSPCommonResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.co.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C1414c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1414c f7002a = new C1414c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiaoHuangShuResponse xiaoHuangShuResponse = (XiaoHuangShuResponse) obj;
        int i = XiaoHuangShuDSPVideoListFragment.f7010r0;
        C5964j.m2153e(xiaoHuangShuResponse, "it");
        return ((XiaoHuangShuDSPCommonResponse) xiaoHuangShuResponse.getData()).getList();
    }
}
