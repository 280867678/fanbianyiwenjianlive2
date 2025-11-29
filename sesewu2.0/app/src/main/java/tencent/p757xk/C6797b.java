package tencent.p757xk;

import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouBaseResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.xk.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C6797b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6797b f25497a = new C6797b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ReGouBaseResponse reGouBaseResponse = (ReGouBaseResponse) obj;
        int i = ReGouVideoListFragment.f25505p0;
        C5964j.m2153e(reGouBaseResponse, "it");
        return (List) reGouBaseResponse.getData();
    }
}
