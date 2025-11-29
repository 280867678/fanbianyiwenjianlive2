package tencent.p354kk;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.kk.n */
/* loaded from: classes.dex */
public final /* synthetic */ class C2953n implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2953n f12889a = new C2953n();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = QiYouVideoWithCategoryFragment.f12896p0;
        C5964j.m2153e(kSResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) kSResponse.getData()) {
            if (((QiYouVideo) obj2).getCanPlay()) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
