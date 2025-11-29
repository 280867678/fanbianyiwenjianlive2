package tencent.p539qj;

import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NMResponse;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengVideo;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.qj.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C4655g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4655g f18207a = new C4655g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        NMResponse nMResponse = (NMResponse) obj;
        int i = C4660m.f18212n0;
        C5964j.m2153e(nMResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) nMResponse.getData()) {
            if (((NingMengVideo) obj2).getId() != null) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
