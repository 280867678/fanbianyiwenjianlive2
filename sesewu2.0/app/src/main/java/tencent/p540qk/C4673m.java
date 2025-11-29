package tencent.p540qk;

import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouBaseResponse;
import java.util.List;

import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.qk.m */
/* loaded from: classes.dex */
public final /* synthetic */ class C4673m implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4673m f18235a = new C4673m();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ReGouBaseResponse reGouBaseResponse = (ReGouBaseResponse) obj;
        ReGouDSPVideoFragment.C4676a aVar = ReGouDSPVideoFragment.f18249w0;
        C5964j.m2153e(reGouBaseResponse, "it");
        return (List) reGouBaseResponse.getData();
    }
}
