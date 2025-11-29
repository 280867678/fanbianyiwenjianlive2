package tencent.p317je;

import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCategoryWrapper;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCollection;
import java.util.ArrayList;
import java.util.List;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.Tuples;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.je.p */
/* loaded from: classes.dex */
public final /* synthetic */ class C2706p implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2706p f11861a = new C2706p();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<LSJCollection> list = (List) obj;
        int i = CLVideoWithCategoryFragment.f11870r0;
        C5964j.m2153e(list, "it");
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
        for (LSJCollection lSJCollection : list) {
            arrayList.add(new Tuples(new LSJCategoryWrapper(lSJCollection.getStationName(), String.valueOf(lSJCollection.getStationId())), lSJCollection.getVideoList()));
        }
        return arrayList;
    }
}
