package tencent.p726wk;

import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouBaseResponse;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouGuoNeiTuiJianResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.wk.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C6228d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6228d f23791a = new C6228d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ReGouBaseResponse reGouBaseResponse = (ReGouBaseResponse) obj;
        int i = ReGouTuiJianFragment.f23796n0;
        C5964j.m2153e(reGouBaseResponse, "it");
        return ((ReGouGuoNeiTuiJianResponse) reGouBaseResponse.getData()).getSecondDataVoList();
    }
}
