package tencent.p478ok;

import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouBaseResponse;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouLoginResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ok.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C4169d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4169d f16480a = new C4169d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ReGouBaseResponse reGouBaseResponse = (ReGouBaseResponse) obj;
        C5964j.m2153e(reGouBaseResponse, "it");
        return ((ReGouLoginResponse) reGouBaseResponse.getData()).getJwt();
    }
}
