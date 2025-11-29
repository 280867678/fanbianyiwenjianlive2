package tencent.p446nj;

import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NMResponse;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengChannel;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.nj.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C3487b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3487b f14888a = new C3487b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        NMResponse nMResponse = (NMResponse) obj;
        int i = C3501q.f14903k0;
        C5964j.m2153e(nMResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) nMResponse.getData()) {
            if (!C5964j.m2157a(((NingMengChannel) obj2).getName(), "专题")) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
