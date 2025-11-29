package tencent.p630th;

import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1535j;
import tencent.p127dc.C1551r;
import tencent.p127dc.C1565y;
import tencent.p444nh.LSJUtil;
import tencent.p455ns.C3562i;
import tencent.p455ns.Unit;
import tencent.p537qh.LTApi;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;

/* compiled from: lambda */
/* renamed from: tencent.th.l */
/* loaded from: classes.dex */
public final /* synthetic */ class C5491l implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5491l f20774a = new C5491l();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        C3562i iVar = (C3562i) obj;
        int i = LTLaunchFragment.f20782i0;
        C5964j.m2153e(iVar, "it");
        LutubeHandler bVar = LutubeHandler.f23749a;
        C5964j.m2153e(iVar, "apis");
        LutubeHandler.f23751c = (String) iVar.m6698a();
        if (LSJUtil.m6765A(LutubeHandler.f23750b)) {
            C1551r.f7693b = (String) iVar.m6698a();
            C1551r.f7694c = (String) iVar.m6697b();
            C1551r.f7695d = (String) iVar.m6696c();
        } else if (LSJUtil.m6736x(LutubeHandler.f23750b)) {
            C1535j.f7611b = (String) iVar.m6698a();
            C1535j.f7612c = (String) iVar.m6697b();
            C1535j.f7613d = (String) iVar.m6696c();
        } else {
            C1565y.f7786d = (String) iVar.m6698a();
            C1565y.f7787e = (String) iVar.m6697b();
            C1565y.f7788f = (String) iVar.m6696c();
        }
        LTApi.C4641a aVar = LTApi.f18183a;
        String str = LutubeHandler.f23751c;
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = LTApi.C4641a.f18186c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar2 = value;
        bVar2.m9605a(str);
        LTApi.C4641a.f18185b = (LTApi) bVar2.m9604b().m9610b(LTApi.class);
        return Unit.f15028a;
    }
}
