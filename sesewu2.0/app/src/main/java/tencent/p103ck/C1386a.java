package tencent.p103ck;

import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiResponse;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiTuiJianResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ck.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C1386a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1386a f6955a = new C1386a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        QiuKuiResponse qiuKuiResponse = (QiuKuiResponse) obj;
        int i = C1398n.f6966r0;
        C5964j.m2153e(qiuKuiResponse, "it");
        return (QiuKuiTuiJianResponse) qiuKuiResponse.getRescont();
    }
}
