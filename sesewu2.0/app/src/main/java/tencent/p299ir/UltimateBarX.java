package tencent.p299ir;

import android.content.Context;
import tencent.p299ir.UltimateBarXManager;
import tencent.p330jr.BarConfig;
import tencent.p361kr.Core;
import tencent.p455ns.Unit;
import tencent.p670uq.C5659d;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.ir.a */
/* loaded from: classes.dex */
public final class UltimateBarX {
    /* renamed from: a */
    public static final int m8094a() {
        UltimateBarXManager.C2484a aVar = UltimateBarXManager.C2484a.f10982b;
        UltimateBarXManager bVar = UltimateBarXManager.C2484a.f10981a;
        if (!bVar.m8083i().mo7117a(bVar.m8090b())) {
            return 0;
        }
        Context b = bVar.m8090b();
        C5964j.m2152f(b, "$this$navigationBarHeight");
        return C5659d.m3002b(b, "navigation_bar_height");
    }

    /* renamed from: b */
    public static final int m8093b() {
        UltimateBarXManager.C2484a aVar = UltimateBarXManager.C2484a.f10982b;
        Context b = UltimateBarXManager.C2484a.f10981a.m8090b();
        C5964j.m2152f(b, "$this$statusBarHeight");
        return C5659d.m3002b(b, "status_bar_height");
    }

    /* renamed from: c */
    public static final void m8092c(ActivityC6903p pVar, AbstractC5675l<? super BarConfig, Unit> lVar) {
        C5964j.m2152f(pVar, "$this$statusBarOnly");
        BarConfig bVar = new BarConfig();
        bVar.f12018b.m7692a();
        bVar.f12020d.m7692a();
        bVar.f12017a = true;
        bVar.f12019c = false;
        C5964j.m2152f(pVar, "$this$statusBarOnly");
        C5964j.m2152f(bVar, "config");
        lVar.mo49a(bVar);
        C5964j.m2152f(pVar, "$this$applyStatusBarOnly");
        C5964j.m2152f(bVar, "config");
        Core.m7316i(pVar);
        C5659d.m2995i(pVar, bVar.f12019c);
        Core.m7309p(pVar, bVar);
        Core.m7322c(pVar, true);
    }
}
