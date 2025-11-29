package tencent.p417ml;

import java.util.ArrayList;
import java.util.List;
import tencent.p324jl.SGSort;
import tencent.p331js.RxJavaPlugins;
import tencent.p627te.Channel;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ml.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C3276g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3276g f13907a = new C3276g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<SGSort> list = (List) obj;
        SGHandler iVar = SGHandler.f13909a;
        C5964j.m2153e(list, "sgSorts");
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
        for (SGSort cVar : list) {
            arrayList.add(new Channel(cVar.f11952b, String.valueOf(cVar.f11951a)));
        }
        return arrayList;
    }
}
