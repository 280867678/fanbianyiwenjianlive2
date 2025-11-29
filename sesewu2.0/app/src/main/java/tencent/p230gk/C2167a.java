package tencent.p230gk;

import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiHotWordResponse;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiResponse;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.gk.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C2167a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2167a f9907a = new C2167a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        QiuKuiResponse qiuKuiResponse = (QiuKuiResponse) obj;
        int i = C2178m.f9918o0;
        C5964j.m2153e(qiuKuiResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (QiuKuiHotWordResponse qiuKuiHotWordResponse : (Iterable) qiuKuiResponse.getRescont()) {
            arrayList.addAll(qiuKuiHotWordResponse.getLists());
        }
        return arrayList;
    }
}
