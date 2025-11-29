package tencent.p667un;

import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1554s0;
import tencent.p455ns.Unit;
import tencent.p636tn.XiangYaoApi;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.un.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C5642a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5642a f21533a = new C5642a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        String str = (String) obj;
        int i = XiangYaoLaunchFragment.f21542g0;
        C5964j.m2153e(str, "it");
        C1554s0.f7717c = str;
        XiangYaoApi.C5520a aVar = XiangYaoApi.f20847a;
        String str2 = C1554s0.f7717c;
        C5964j.m2154d(str2, "fetchAvailableAPI()");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str2, "baseUrl");
        Retrofit.C1167b value = XiangYaoApi.C5520a.f20850c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str2);
        XiangYaoApi.C5520a.f20849b = (XiangYaoApi) bVar.m9604b().m9610b(XiangYaoApi.class);
        return Unit.f15028a;
    }
}
