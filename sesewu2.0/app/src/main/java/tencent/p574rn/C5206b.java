package tencent.p574rn;

import com.qq.ssw.v2.nidongde.xiangjiao.api.XJResponse;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJTuiJianListModel;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.rn.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C5206b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5206b f20006a = new C5206b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XJResponse response = (XJResponse) obj;
        int i = C5217o.f20018n0;
        C5964j.m2153e(response, "it");
        return (XJTuiJianListModel) response.getData();
    }
}
