package tencent.p135dk;

import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiResponse;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiTuiJianResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.dk.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C1619a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1619a f7970a = new C1619a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        QiuKuiResponse qiuKuiResponse = (QiuKuiResponse) obj;
        int i = QiuKuiHotFragment.f7977o0;
        C5964j.m2153e(qiuKuiResponse, "it");
        return ((QiuKuiTuiJianResponse) qiuKuiResponse.getRescont()).getData();
    }
}
