package tencent.p417ml;

import java.util.ArrayList;
import java.util.List;
import tencent.p324jl.YTBSort;
import tencent.p331js.RxJavaPlugins;
import tencent.p627te.Channel;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ml.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C3273d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3273d f13904a = new C3273d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<YTBSort> list = (List) obj;
        SGHandler iVar = SGHandler.f13909a;
        C5964j.m2153e(list, "sgSorts");
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
        for (YTBSort gVar : list) {
            arrayList.add(new Channel(gVar.f11964b, String.valueOf(gVar.f11963a)));
        }
        return arrayList;
    }
}
