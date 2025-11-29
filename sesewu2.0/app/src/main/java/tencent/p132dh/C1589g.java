package tencent.p132dh;

import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.dh.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C1589g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1589g f7921a = new C1589g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LaiLiaoResponse laiLiaoResponse = (LaiLiaoResponse) obj;
        int i = C1597p.f7929n0;
        C5964j.m2153e(laiLiaoResponse, "it");
        return laiLiaoResponse.getData().getInfo();
    }
}
