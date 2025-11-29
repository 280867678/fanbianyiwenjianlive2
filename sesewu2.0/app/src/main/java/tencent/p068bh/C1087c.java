package tencent.p068bh;

import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoLoginResponse;
import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoResponse;
import tencent.p127dc.C1549q;
import tencent.p455ns.Unit;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.bh.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C1087c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1087c f6062a = new C1087c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LaiLiaoResponse laiLiaoResponse = (LaiLiaoResponse) obj;
        int i = LaiLiaoLaunchFragment.f6063h0;
        C5964j.m2153e(laiLiaoResponse, "it");
        C1549q.f7687d = ((LaiLiaoLoginResponse) laiLiaoResponse.getData().getInfo().get(0)).getToken();
        C1549q.f7686c = ((LaiLiaoLoginResponse) laiLiaoResponse.getData().getInfo().get(0)).getId();
        return Unit.f15028a;
    }
}
