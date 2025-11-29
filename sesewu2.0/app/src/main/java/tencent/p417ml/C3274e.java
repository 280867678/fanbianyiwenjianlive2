package tencent.p417ml;

import java.util.ArrayList;
import java.util.List;
import tencent.p324jl.XRKSort;
import tencent.p331js.RxJavaPlugins;
import tencent.p627te.Channel;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ml.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C3274e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3274e f13905a = new C3274e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<XRKSort> list = (List) obj;
        SGHandler iVar = SGHandler.f13909a;
        C5964j.m2153e(list, "sgSorts");
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
        for (XRKSort eVar : list) {
            arrayList.add(new Channel(eVar.f11958b, String.valueOf(eVar.f11957a)));
        }
        return arrayList;
    }
}
