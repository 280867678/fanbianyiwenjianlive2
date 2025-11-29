package com.zackratos.ultimatebarx.ultimatebarx;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleObserver;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.OnLifecycleEvent;
import tencent.p299ir.UltimateBarXManager;
import tencent.p330jr.BarConfig;
import tencent.p361kr.Core;
import tencent.p392lr.Rom;
import tencent.p423mr.Creator;
import tencent.p423mr.FragmentTag;
import tencent.p670uq.C5659d;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;
import tencent.p768y0.Fragment;

/* compiled from: UltimateBarXObserver.kt */
/* loaded from: classes.dex */
public final class UltimateBarXObserver implements LifecycleObserver {

    /* renamed from: a */
    public final boolean f4870a;

    public UltimateBarXObserver(boolean z) {
        this.f4870a = z;
    }

    @OnLifecycleEvent(Lifecycle.EnumC0983a.ON_DESTROY)
    public final void onDestroy(LifecycleOwner gVar) {
        C5964j.m2152f(gVar, "owner");
        UltimateBarXManager.C2484a aVar = UltimateBarXManager.C2484a.f10982b;
        UltimateBarXManager bVar = UltimateBarXManager.C2484a.f10981a;
        Objects.requireNonNull(bVar);
        C5964j.m2152f(gVar, "owner");
        String valueOf = String.valueOf(gVar.hashCode());
        bVar.m8081k().remove(valueOf);
        bVar.m8086f().remove(valueOf);
        bVar.m8091a().remove(valueOf);
        bVar.m8088d().remove(valueOf);
        bVar.m8082j().remove(valueOf);
        bVar.m8087e().remove(valueOf);
    }

    @OnLifecycleEvent(Lifecycle.EnumC0983a.ON_RESUME)
    public final void onResume(LifecycleOwner gVar) {
        C5964j.m2152f(gVar, "owner");
        if (gVar instanceof Fragment) {
            if (this.f4870a) {
                Fragment mVar = (Fragment) gVar;
                UltimateBarXManager.C2484a aVar = UltimateBarXManager.C2484a.f10982b;
                UltimateBarXManager bVar = UltimateBarXManager.C2484a.f10981a;
                if (bVar.m8079m(mVar)) {
                    C5964j.m2152f(mVar, "$this$statusBarConfig");
                    BarConfig l = bVar.m8080l(mVar);
                    ActivityC6903p K0 = mVar.m950K0();
                    C5964j.m2156b(K0, "requireActivity()");
                    C5964j.m2152f(K0, "$this$statusBarConfig");
                    if (l.f12019c != bVar.m8080l(K0).f12019c) {
                        C5964j.m2152f(mVar, "$this$getStatusBarOnly");
                        C5964j.m2152f(mVar, "$this$statusBarConfig");
                        BarConfig l2 = bVar.m8080l(mVar);
                        C5964j.m2152f(mVar, "$this$statusBarOnly");
                        C5964j.m2152f(l2, "config");
                        C5964j.m2152f(mVar, "$this$applyStatusBarOnly");
                        C5964j.m2152f(l2, "config");
                        ActivityC6903p K02 = mVar.m950K0();
                        C5964j.m2156b(K02, "requireActivity()");
                        Core.m7316i(K02);
                        C5964j.m2152f(mVar, "$this$statusBarOnlyInitialization");
                        if (!Core.m7319f().m8089c(mVar)) {
                            Core.m7324a(mVar);
                            UltimateBarXManager f = Core.m7319f();
                            ActivityC6903p K03 = mVar.m950K0();
                            C5964j.m2156b(K03, "requireActivity()");
                            BarConfig l3 = f.m8080l(K03);
                            BarConfig l4 = Core.m7319f().m8080l(mVar);
                            l4.f12019c = l3.f12019c;
                            Core.m7319f().m8074r(mVar, l4);
                            Core.m7319f().m8078n(mVar);
                        }
                        ActivityC6903p K04 = mVar.m950K0();
                        C5964j.m2156b(K04, "requireActivity()");
                        C5659d.m2995i(K04, l2.f12019c);
                        Core.m7310o(mVar, l2);
                        Core.m7322c(mVar, true);
                        ActivityC6903p K05 = mVar.m950K0();
                        C5964j.m2156b(K05, "requireActivity()");
                        Core.m7322c(K05, true);
                        return;
                    }
                    return;
                }
                return;
            }
            Fragment mVar2 = (Fragment) gVar;
            UltimateBarXManager.C2484a aVar2 = UltimateBarXManager.C2484a.f10982b;
            UltimateBarXManager bVar2 = UltimateBarXManager.C2484a.f10981a;
            boolean m = bVar2.m8079m(mVar2);
            boolean h = bVar2.m8084h(mVar2);
            if (m) {
                C5964j.m2152f(mVar2, "$this$statusBarConfig");
                BarConfig l5 = bVar2.m8080l(mVar2);
                ActivityC6903p K06 = mVar2.m950K0();
                C5964j.m2156b(K06, "requireActivity()");
                C5964j.m2152f(K06, "$this$statusBarConfig");
                if (l5.f12019c != bVar2.m8080l(K06).f12019c) {
                    C5964j.m2152f(mVar2, "$this$getStatusBar");
                    C5964j.m2152f(mVar2, "$this$statusBarConfig");
                    BarConfig l6 = bVar2.m8080l(mVar2);
                    C5964j.m2152f(mVar2, "$this$statusBar");
                    C5964j.m2152f(l6, "config");
                    C5964j.m2152f(mVar2, "$this$applyStatusBar");
                    C5964j.m2152f(l6, "config");
                    ActivityC6903p K07 = mVar2.m950K0();
                    C5964j.m2156b(K07, "requireActivity()");
                    Core.m7314k(K07);
                    Core.m7315j(mVar2);
                    boolean z = bVar2.m8085g(mVar2).f12019c;
                    ActivityC6903p K08 = mVar2.m950K0();
                    C5964j.m2156b(K08, "requireActivity()");
                    C5659d.m2994j(K08, l6.f12019c, z);
                    Core.m7310o(mVar2, l6);
                    ActivityC6903p K09 = mVar2.m950K0();
                    C5964j.m2156b(K09, "requireActivity()");
                    C5964j.m2152f(K09, "$this$defaultNavigationBar");
                    if (!Core.m7319f().m8084h(K09)) {
                        Core.m7311n(K09, Core.m7319f().m8085g(K09));
                    }
                    Core.m7322c(mVar2, false);
                    ActivityC6903p K010 = mVar2.m950K0();
                    C5964j.m2156b(K010, "requireActivity()");
                    Core.m7322c(K010, false);
                }
            }
            if (h) {
                C5964j.m2152f(mVar2, "$this$navigationBarConfig");
                BarConfig g = bVar2.m8085g(mVar2);
                ActivityC6903p K011 = mVar2.m950K0();
                C5964j.m2156b(K011, "requireActivity()");
                C5964j.m2152f(K011, "$this$navigationBarConfig");
                if (g.f12019c != bVar2.m8085g(K011).f12019c) {
                    View view = null;
                    C5964j.m2152f(mVar2, "$this$getNavigationBar");
                    C5964j.m2152f(mVar2, "$this$navigationBarConfig");
                    BarConfig g2 = bVar2.m8085g(mVar2);
                    C5964j.m2152f(mVar2, "$this$navigationBar");
                    C5964j.m2152f(g2, "config");
                    C5964j.m2152f(mVar2, "$this$applyNavigationBar");
                    C5964j.m2152f(g2, "config");
                    ActivityC6903p K012 = mVar2.m950K0();
                    C5964j.m2156b(K012, "requireActivity()");
                    Core.m7314k(K012);
                    Core.m7315j(mVar2);
                    boolean z2 = bVar2.m8080l(mVar2).f12019c;
                    ActivityC6903p K013 = mVar2.m950K0();
                    C5964j.m2156b(K013, "requireActivity()");
                    C5659d.m2994j(K013, z2, g2.f12019c);
                    C5964j.m2152f(mVar2, "$this$updateNavigationBar");
                    C5964j.m2152f(g2, "config");
                    BarConfig bVar3 = new BarConfig();
                    bVar3.f12018b.m7692a();
                    bVar3.f12020d.m7692a();
                    bVar3.f12017a = true;
                    bVar3.f12019c = false;
                    bVar3.m7691a();
                    bVar3.f12019c = g2.f12019c;
                    ActivityC6903p K014 = mVar2.m950K0();
                    C5964j.m2156b(K014, "requireActivity()");
                    Core.m7311n(K014, bVar3);
                    Rom i = Core.m7319f().m8083i();
                    ActivityC6903p K015 = mVar2.m950K0();
                    C5964j.m2156b(K015, "requireActivity()");
                    if (i.mo7117a(K015)) {
                        ViewGroup a = Core.m7324a(mVar2);
                        boolean f2 = C5659d.m2998f(Core.m7319f().m8090b());
                        Core.m7318g(a, f2, g2.f12017a);
                        Creator e = Core.m7320e(a, FragmentTag.C3315a.f13993a, f2);
                        if (e != null) {
                            Context M0 = mVar2.m946M0();
                            C5964j.m2156b(M0, "requireContext()");
                            view = e.mo6984a(M0, g2.f12017a);
                        }
                        if (view != null) {
                            Core.m7313l(view, g2, 26);
                        }
                    }
                    Core.m7319f().m8076p(mVar2);
                    Core.m7319f().m8077o(mVar2, g2);
                    ActivityC6903p K016 = mVar2.m950K0();
                    C5964j.m2156b(K016, "requireActivity()");
                    C5964j.m2152f(K016, "$this$defaultStatusBar");
                    if (!Core.m7319f().m8079m(K016)) {
                        Core.m7309p(K016, Core.m7319f().m8080l(K016));
                    }
                    Core.m7322c(mVar2, false);
                    ActivityC6903p K017 = mVar2.m950K0();
                    C5964j.m2156b(K017, "requireActivity()");
                    Core.m7322c(K017, false);
                }
            }
        }
    }
}
