package com.zackratos.ultimatebarx.ultimatebarx;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.zackratos.ultimatebarx.ultimatebarx.bean.BarConfig;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UltimateBarXObserver.kt */
/* loaded from: classes2.dex */
public final class UltimateBarXObserver implements LifecycleObserver {

    /* renamed from: a */
    public final boolean f35061a;

    public UltimateBarXObserver(boolean z) {
        this.f35061a = z;
    }

    /* renamed from: a */
    public final void m6224a(@NotNull Fragment fragment) {
        boolean f = UltimateBarXManager.f35041a.m6226a().m6235f(fragment);
        boolean d = UltimateBarXManager.f35041a.m6226a().m6239d(fragment);
        if (f) {
            BarConfig b = UltimateBarX.m6261b(fragment);
            FragmentActivity Ca = fragment.m38814Ca();
            Intrinsics.m3932a((Object) Ca, "requireActivity()");
            if (b.m6211c() != UltimateBarX.m6257b(Ca).m6211c()) {
                UltimateBarX.m6258b(fragment, null, 1, null);
            }
        }
        if (d) {
            BarConfig a = UltimateBarX.m6269a(fragment);
            FragmentActivity Ca2 = fragment.m38814Ca();
            Intrinsics.m3932a((Object) Ca2, "requireActivity()");
            if (a.m6211c() != UltimateBarX.m6265a(Ca2).m6211c()) {
                UltimateBarX.m6266a(fragment, null, 1, null);
            }
        }
    }

    /* renamed from: b */
    public final void m6223b(@NotNull Fragment fragment) {
        if (UltimateBarXManager.f35041a.m6226a().m6235f(fragment)) {
            BarConfig b = UltimateBarX.m6261b(fragment);
            FragmentActivity Ca = fragment.m38814Ca();
            Intrinsics.m3932a((Object) Ca, "requireActivity()");
            if (b.m6211c() != UltimateBarX.m6257b(Ca).m6211c()) {
                UltimateBarX.m6254c(fragment, null, 1, null);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy(@NotNull LifecycleOwner owner) {
        Intrinsics.m3921d(owner, "owner");
        UltimateBarXManager.f35041a.m6226a().m6227k(owner);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume(@NotNull LifecycleOwner owner) {
        Intrinsics.m3921d(owner, "owner");
        if (owner instanceof Fragment) {
            if (this.f35061a) {
                m6223b((Fragment) owner);
            } else {
                m6224a((Fragment) owner);
            }
        }
    }
}
