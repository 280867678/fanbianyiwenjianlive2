package tencent.p196fh;

import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.fh.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C1998g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1998g f9290a = new C1998g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LaiLiaoResponse laiLiaoResponse = (LaiLiaoResponse) obj;
        int i = LaiLiaoDSPVideoListFragment.f9293r0;
        C5964j.m2153e(laiLiaoResponse, "it");
        return laiLiaoResponse.getData().getInfo();
    }
}
