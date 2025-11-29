package com.zackratos.ultimatebarx.ultimatebarx;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.zackratos.ultimatebarx.ultimatebarx.bean.BarConfig;
import com.zackratos.ultimatebarx.ultimatebarx.core.Core;
import com.zackratos.ultimatebarx.ultimatebarx.extension.Activity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.zackratos.ultimatebarx.ultimatebarx.OperatorKt */
/* loaded from: classes2.dex */
public final class Operator {
    /* renamed from: a */
    public static final void m6276a(@NotNull Fragment applyNavigationBar, @NotNull BarConfig config) {
        Intrinsics.m3921d(applyNavigationBar, "$this$applyNavigationBar");
        Intrinsics.m3921d(config, "config");
        FragmentActivity Ca = applyNavigationBar.m38814Ca();
        Intrinsics.m3932a((Object) Ca, "requireActivity()");
        Core.m6179h(Ca);
        Core.m6186d(applyNavigationBar);
        boolean c = Global.m6278a().m6237e(applyNavigationBar).m6211c();
        FragmentActivity Ca2 = applyNavigationBar.m38814Ca();
        Intrinsics.m3932a((Object) Ca2, "requireActivity()");
        Activity.m6174a(Ca2, c, config.m6211c());
        Core.m6199a(applyNavigationBar, config);
        FragmentActivity Ca3 = applyNavigationBar.m38814Ca();
        Intrinsics.m3932a((Object) Ca3, "requireActivity()");
        Core.m6184d(Ca3);
        Core.m6195a(applyNavigationBar, false, 1, null);
        FragmentActivity Ca4 = applyNavigationBar.m38814Ca();
        Intrinsics.m3932a((Object) Ca4, "requireActivity()");
        Core.m6195a(Ca4, false, 1, null);
    }

    /* renamed from: b */
    public static final void m6274b(@NotNull Fragment applyStatusBar, @NotNull BarConfig config) {
        Intrinsics.m3921d(applyStatusBar, "$this$applyStatusBar");
        Intrinsics.m3921d(config, "config");
        FragmentActivity Ca = applyStatusBar.m38814Ca();
        Intrinsics.m3932a((Object) Ca, "requireActivity()");
        Core.m6179h(Ca);
        Core.m6186d(applyStatusBar);
        boolean c = Global.m6278a().m6241c(applyStatusBar).m6211c();
        FragmentActivity Ca2 = applyStatusBar.m38814Ca();
        Intrinsics.m3932a((Object) Ca2, "requireActivity()");
        Activity.m6174a(Ca2, config.m6211c(), c);
        Core.m6189c(applyStatusBar, config);
        FragmentActivity Ca3 = applyStatusBar.m38814Ca();
        Intrinsics.m3932a((Object) Ca3, "requireActivity()");
        Core.m6188c(Ca3);
        Core.m6195a(applyStatusBar, false, 1, null);
        FragmentActivity Ca4 = applyStatusBar.m38814Ca();
        Intrinsics.m3932a((Object) Ca4, "requireActivity()");
        Core.m6195a(Ca4, false, 1, null);
    }

    /* renamed from: c */
    public static final void m6273c(@NotNull Fragment applyStatusBarOnly, @NotNull BarConfig config) {
        Intrinsics.m3921d(applyStatusBarOnly, "$this$applyStatusBarOnly");
        Intrinsics.m3921d(config, "config");
        FragmentActivity Ca = applyStatusBarOnly.m38814Ca();
        Intrinsics.m3932a((Object) Ca, "requireActivity()");
        Core.m6180g(Ca);
        Core.m6190c(applyStatusBarOnly);
        FragmentActivity Ca2 = applyStatusBarOnly.m38814Ca();
        Intrinsics.m3932a((Object) Ca2, "requireActivity()");
        Activity.m6175a(Ca2, config.m6211c());
        Core.m6189c(applyStatusBarOnly, config);
        Core.m6196a((LifecycleOwner) applyStatusBarOnly, true);
        FragmentActivity Ca3 = applyStatusBarOnly.m38814Ca();
        Intrinsics.m3932a((Object) Ca3, "requireActivity()");
        Core.m6196a((LifecycleOwner) Ca3, true);
    }

    /* renamed from: a */
    public static final void m6275a(@NotNull FragmentActivity applyStatusBarOnly, @NotNull BarConfig config) {
        Intrinsics.m3921d(applyStatusBarOnly, "$this$applyStatusBarOnly");
        Intrinsics.m3921d(config, "config");
        Core.m6180g(applyStatusBarOnly);
        Activity.m6175a(applyStatusBarOnly, config.m6211c());
        Core.m6187c(applyStatusBarOnly, config);
        Core.m6196a((LifecycleOwner) applyStatusBarOnly, true);
    }
}
