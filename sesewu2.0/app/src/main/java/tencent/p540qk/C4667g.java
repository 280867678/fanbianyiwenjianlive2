package tencent.p540qk;

import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouBaseResponse;
import java.util.List;

import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.qk.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C4667g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4667g f18228a = new C4667g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ReGouBaseResponse reGouBaseResponse = (ReGouBaseResponse) obj;
        ReGouDSPVideoFragment.C4676a aVar = ReGouDSPVideoFragment.f18249w0;
        C5964j.m2153e(reGouBaseResponse, "it");
        return (List) reGouBaseResponse.getData();
    }
}
