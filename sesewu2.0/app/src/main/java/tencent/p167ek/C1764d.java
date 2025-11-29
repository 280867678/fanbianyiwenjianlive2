package tencent.p167ek;

import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiHomeCategoryModel;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiResponse;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ek.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C1764d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1764d f8513a = new C1764d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        QiuKuiResponse qiuKuiResponse = (QiuKuiResponse) obj;
        int i = QiuKuiIndexFragment.f8517m0;
        C5964j.m2153e(qiuKuiResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) qiuKuiResponse.getRescont()) {
            if (((QiuKuiHomeCategoryModel) obj2).is_ad() == 0) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
