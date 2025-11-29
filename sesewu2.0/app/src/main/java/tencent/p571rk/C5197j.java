package tencent.p571rk;

import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouBaseResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.rk.j */
/* loaded from: classes.dex */
public final /* synthetic */ class C5197j implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5197j f19980a = new C5197j();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ReGouBaseResponse reGouBaseResponse = (ReGouBaseResponse) obj;
        int i = ReGouDSPVideoListFragment.f19981r0;
        C5964j.m2153e(reGouBaseResponse, "it");
        return (List) reGouBaseResponse.getData();
    }
}
