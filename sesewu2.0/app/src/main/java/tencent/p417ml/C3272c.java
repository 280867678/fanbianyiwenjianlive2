package tencent.p417ml;

import java.util.ArrayList;
import java.util.List;
import tencent.p324jl.QKSort;
import tencent.p331js.RxJavaPlugins;
import tencent.p627te.Channel;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ml.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C3272c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3272c f13903a = new C3272c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<QKSort> list = (List) obj;
        SGHandler iVar = SGHandler.f13909a;
        C5964j.m2153e(list, "sgSorts");
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
        for (QKSort aVar : list) {
            arrayList.add(new Channel(aVar.f11945b, String.valueOf(aVar.f11944a)));
        }
        return arrayList;
    }
}
