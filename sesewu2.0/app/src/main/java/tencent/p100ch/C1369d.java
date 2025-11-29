package tencent.p100ch;

import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ch.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C1369d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1369d f6844a = new C1369d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LaiLiaoResponse laiLiaoResponse = (LaiLiaoResponse) obj;
        int i = C1378n.f6864t0;
        C5964j.m2153e(laiLiaoResponse, "it");
        return laiLiaoResponse.getData().getInfo();
    }
}
