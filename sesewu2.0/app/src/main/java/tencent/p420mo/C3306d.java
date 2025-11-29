package tencent.p420mo;

import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoAVRecommendResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.mo.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C3306d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3306d f13944a = new C3306d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiongMaoResponse xiongMaoResponse = (XiongMaoResponse) obj;
        int i = XiongMaoAVRecommendFragment.f13949n0;
        C5964j.m2153e(xiongMaoResponse, "it");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(((XiongMaoAVRecommendResponse) xiongMaoResponse.getData()).getVideo_default());
        arrayList.addAll(((XiongMaoAVRecommendResponse) xiongMaoResponse.getData()).getSpecial());
        arrayList.addAll(((XiongMaoAVRecommendResponse) xiongMaoResponse.getData()).getVideo_class());
        return arrayList;
    }
}
