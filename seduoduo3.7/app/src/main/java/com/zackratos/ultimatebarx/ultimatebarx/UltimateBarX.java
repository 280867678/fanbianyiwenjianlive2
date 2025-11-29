package com.zackratos.ultimatebarx.ultimatebarx;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.zackratos.ultimatebarx.ultimatebarx.bean.BarConfig;
import com.zackratos.ultimatebarx.ultimatebarx.extension.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.zackratos.ultimatebarx.ultimatebarx.UltimateBarXKt */
/* loaded from: classes2.dex */
public final class UltimateBarX {
    /* renamed from: a */
    public static final void m6263a(@NotNull FragmentActivity statusBarOnly, @Nullable Function1<? super BarConfig, Unit> function1) {
        Intrinsics.m3921d(statusBarOnly, "$this$statusBarOnly");
        m6264a(statusBarOnly, BarConfig.f35065a.m6208a(), function1);
    }

    /* renamed from: b */
    public static final void m6259b(@NotNull Fragment getStatusBar, @Nullable Function1<? super BarConfig, Unit> function1) {
        Intrinsics.m3921d(getStatusBar, "$this$getStatusBar");
        m6260b(getStatusBar, m6261b(getStatusBar), function1);
    }

    /* renamed from: c */
    public static final void m6255c(@NotNull Fragment getStatusBarOnly, @Nullable Function1<? super BarConfig, Unit> function1) {
        Intrinsics.m3921d(getStatusBarOnly, "$this$getStatusBarOnly");
        m6256c(getStatusBarOnly, m6261b(getStatusBarOnly), function1);
    }

    /* renamed from: a */
    public static final void m6267a(@NotNull Fragment getNavigationBar, @Nullable Function1<? super BarConfig, Unit> function1) {
        Intrinsics.m3921d(getNavigationBar, "$this$getNavigationBar");
        m6268a(getNavigationBar, m6269a(getNavigationBar), function1);
    }

    /* renamed from: b */
    public static /* synthetic */ void m6258b(Fragment fragment, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        m6259b(fragment, function1);
    }

    /* renamed from: c */
    public static /* synthetic */ void m6254c(Fragment fragment, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        m6255c(fragment, function1);
    }

    /* renamed from: a */
    public static /* synthetic */ void m6266a(Fragment fragment, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        m6267a(fragment, function1);
    }

    @NotNull
    /* renamed from: b */
    public static final BarConfig m6257b(@NotNull FragmentActivity statusBarConfig) {
        Intrinsics.m3921d(statusBarConfig, "$this$statusBarConfig");
        return Global.m6278a().m6237e(statusBarConfig);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public static final void m6256c(@NotNull Fragment statusBarOnly, @NotNull BarConfig config, @Nullable Function1<? super BarConfig, Unit> function1) {
        Intrinsics.m3921d(statusBarOnly, "$this$statusBarOnly");
        Intrinsics.m3921d(config, "config");
        if (Global.m6277b()) {
            if (function1 != null) {
                function1.mo238a(config);
            }
            Operator.m6273c(statusBarOnly, config);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final BarConfig m6265a(@NotNull FragmentActivity navigationBarConfig) {
        Intrinsics.m3921d(navigationBarConfig, "$this$navigationBarConfig");
        return Global.m6278a().m6241c((LifecycleOwner) navigationBarConfig);
    }

    @NotNull
    /* renamed from: b */
    public static final BarConfig m6261b(@NotNull Fragment statusBarConfig) {
        Intrinsics.m3921d(statusBarConfig, "$this$statusBarConfig");
        return Global.m6278a().m6237e(statusBarConfig);
    }

    @NotNull
    /* renamed from: a */
    public static final BarConfig m6269a(@NotNull Fragment navigationBarConfig) {
        Intrinsics.m3921d(navigationBarConfig, "$this$navigationBarConfig");
        return Global.m6278a().m6241c(navigationBarConfig);
    }

    /* renamed from: b */
    public static final int m6262b() {
        return Context.m6158e(Global.m6278a().m6247b());
    }

    /* renamed from: a */
    public static final int m6270a() {
        if (Build.VERSION.SDK_INT >= 17 && Global.m6278a().m6234g().mo6149a(Global.m6278a().m6247b())) {
            return Context.m6160c(Global.m6278a().m6247b());
        }
        return 0;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public static final void m6260b(@NotNull Fragment statusBar, @NotNull BarConfig config, @Nullable Function1<? super BarConfig, Unit> function1) {
        Intrinsics.m3921d(statusBar, "$this$statusBar");
        Intrinsics.m3921d(config, "config");
        if (Global.m6277b()) {
            if (function1 != null) {
                function1.mo238a(config);
            }
            Operator.m6274b(statusBar, config);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static final void m6264a(@NotNull FragmentActivity statusBarOnly, @NotNull BarConfig config, @Nullable Function1<? super BarConfig, Unit> function1) {
        Intrinsics.m3921d(statusBarOnly, "$this$statusBarOnly");
        Intrinsics.m3921d(config, "config");
        if (Global.m6277b()) {
            if (function1 != null) {
                function1.mo238a(config);
            }
            Operator.m6275a(statusBarOnly, config);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static final void m6268a(@NotNull Fragment navigationBar, @NotNull BarConfig config, @Nullable Function1<? super BarConfig, Unit> function1) {
        Intrinsics.m3921d(navigationBar, "$this$navigationBar");
        Intrinsics.m3921d(config, "config");
        if (Global.m6277b()) {
            if (function1 != null) {
                function1.mo238a(config);
            }
            Operator.m6276a(navigationBar, config);
        }
    }
}
