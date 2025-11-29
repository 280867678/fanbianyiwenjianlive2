package tencent.p139do;

import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1556t0;
import tencent.p455ns.Unit;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p791yn.XiaoHuangShuApi;

/* compiled from: lambda */
/* renamed from: tencent.do.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C1655f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1655f f8035a = new C1655f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        String str = (String) obj;
        int i = XiaoHuangShuLaunchFragment.f8038h0;
        C5964j.m2153e(str, "it");
        C1556t0.f7725g = str;
        XiaoHuangShuApi.C7068a aVar = XiaoHuangShuApi.f26622a;
        String str2 = C1556t0.f7725g;
        C5964j.m2154d(str2, "fetchAvailableAPI()");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str2, "baseUrl");
        Retrofit.C1167b value = XiaoHuangShuApi.C7068a.f26625c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str2);
        XiaoHuangShuApi.C7068a.f26624b = (XiaoHuangShuApi) bVar.m9604b().m9610b(XiaoHuangShuApi.class);
        return Unit.f15028a;
    }
}
