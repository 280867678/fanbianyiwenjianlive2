package tencent.p230gk;

import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiResponse;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiTuiJianResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.gk.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C2173g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2173g f9913a = new C2173g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        QiuKuiResponse qiuKuiResponse = (QiuKuiResponse) obj;
        int i = C2178m.f9918o0;
        C5964j.m2153e(qiuKuiResponse, "it");
        return ((QiuKuiTuiJianResponse) qiuKuiResponse.getRescont()).getData();
    }
}
