package tencent.p354kk;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouShouYeContentResponse;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.kk.m */
/* loaded from: classes.dex */
public final /* synthetic */ class C2952m implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2952m f12888a = new C2952m();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = QiYouVideoWithCategoryFragment.f12896p0;
        C5964j.m2153e(kSResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) kSResponse.getData()) {
            QiYouShouYeContentResponse qiYouShouYeContentResponse = (QiYouShouYeContentResponse) obj2;
            if (C5964j.m2157a(qiYouShouYeContentResponse.getType(), "av") || C5964j.m2157a(qiYouShouYeContentResponse.getType(), "mv")) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
