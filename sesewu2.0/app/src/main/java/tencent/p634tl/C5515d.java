package tencent.p634tl;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTFeatureVideosResponse;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.tl.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C5515d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5515d f20835a = new C5515d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = SMTVideoWithCategoryFragment.f20840p0;
        C5964j.m2153e(kSResponse, "it");
        ArrayList arrayList = new ArrayList();
        arrayList.add(((SMTFeatureVideosResponse) kSResponse.getData()).getTui());
        arrayList.addAll(((SMTFeatureVideosResponse) kSResponse.getData()).getItems());
        return arrayList;
    }
}
