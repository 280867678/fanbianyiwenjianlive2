package tencent.p450nn;

import com.qq.ssw.v2.nidongde.xiangjiao.api.XJResponse;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJPinDaoContentModel;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.nn.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C3524b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3524b f14959a = new C3524b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XJResponse response = (XJResponse) obj;
        int i = XJPinDaoContentFragment.f14971o0;
        C5964j.m2153e(response, "it");
        return (XJPinDaoContentModel) response.getData();
    }
}
