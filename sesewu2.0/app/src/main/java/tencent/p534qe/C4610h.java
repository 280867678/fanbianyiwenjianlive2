package tencent.p534qe;

import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJSearchResponse;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJSearchResult;
import java.util.ArrayList;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.qe.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C4610h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4610h f18137a = new C4610h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        DXJSearchResponse dXJSearchResponse = (DXJSearchResponse) obj;
        int i = C4613l.f18140n0;
        C5964j.m2153e(dXJSearchResponse, "it");
        List<DXJSearchResult> data = dXJSearchResponse.getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : data) {
            if (((DXJSearchResult) obj2).isVideo()) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
