package com.zackratos.ultimatebarx.ultimatebarx.extension;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.tencent.smtt.sdk.WebView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.zackratos.ultimatebarx.ultimatebarx.extension.ActivityKt */
/* loaded from: classes2.dex */
public final class Activity {
    /* renamed from: a */
    public static final void m6174a(@NotNull FragmentActivity setSystemUiFlagWithLight, boolean z, boolean z2) {
        Window window;
        View decorView;
        Intrinsics.m3921d(setSystemUiFlagWithLight, "$this$setSystemUiFlagWithLight");
        if (Build.VERSION.SDK_INT >= 21 && (window = setSystemUiFlagWithLight.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.setSystemUiVisibility(m6172a(z, z2));
        }
    }

    @Nullable
    /* renamed from: b */
    public static final ViewGroup m6171b(@NotNull FragmentActivity contentView) {
        Intrinsics.m3921d(contentView, "$this$contentView");
        ViewGroup c = m6170c(contentView);
        if (c != null) {
            return (ViewGroup) c.findViewById(16908290);
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public static final ViewGroup m6170c(@NotNull FragmentActivity decorView) {
        Intrinsics.m3921d(decorView, "$this$decorView");
        Window window = decorView.getWindow();
        return (ViewGroup) (window != null ? window.getDecorView() : null);
    }

    /* renamed from: d */
    public static final int m6169d(@NotNull FragmentActivity originNavigationBarColor) {
        Intrinsics.m3921d(originNavigationBarColor, "$this$originNavigationBarColor");
        if (Build.VERSION.SDK_INT < 21) {
            return WebView.NIGHT_MODE_COLOR;
        }
        Window window = originNavigationBarColor.getWindow();
        if (window != null) {
            return window.getNavigationBarColor();
        }
        return 0;
    }

    /* renamed from: e */
    public static final int m6168e(@NotNull FragmentActivity originStatusBarColor) {
        Intrinsics.m3921d(originStatusBarColor, "$this$originStatusBarColor");
        if (Build.VERSION.SDK_INT < 21) {
            return WebView.NIGHT_MODE_COLOR;
        }
        Window window = originStatusBarColor.getWindow();
        if (window != null) {
            return window.getStatusBarColor();
        }
        return 0;
    }

    @Nullable
    /* renamed from: f */
    public static final View m6167f(@NotNull FragmentActivity rootView) {
        Intrinsics.m3921d(rootView, "$this$rootView");
        ViewGroup b = m6171b(rootView);
        if (b != null) {
            return b.getChildAt(0);
        }
        return null;
    }

    /* renamed from: g */
    public static final void m6166g(@NotNull FragmentActivity navigationBarTransparent) {
        Intrinsics.m3921d(navigationBarTransparent, "$this$navigationBarTransparent");
        if (Build.VERSION.SDK_INT >= 29) {
            Window window = navigationBarTransparent.getWindow();
            Intrinsics.m3932a((Object) window, "window");
            window.setNavigationBarContrastEnforced(false);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            Window window2 = navigationBarTransparent.getWindow();
            Intrinsics.m3932a((Object) window2, "window");
            window2.setNavigationBarColor(0);
        } else if (i >= 19) {
            Window window3 = navigationBarTransparent.getWindow();
            Intrinsics.m3932a((Object) window3, "window");
            if ((window3.getAttributes().flags & 134217728) == 0) {
                navigationBarTransparent.getWindow().addFlags(134217728);
            }
        }
    }

    /* renamed from: h */
    public static final void m6165h(@NotNull FragmentActivity statusBarTransparent) {
        Intrinsics.m3921d(statusBarTransparent, "$this$statusBarTransparent");
        if (Build.VERSION.SDK_INT >= 29) {
            Window window = statusBarTransparent.getWindow();
            Intrinsics.m3932a((Object) window, "window");
            window.setStatusBarContrastEnforced(false);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            Window window2 = statusBarTransparent.getWindow();
            Intrinsics.m3932a((Object) window2, "window");
            window2.setStatusBarColor(0);
        } else if (i >= 19) {
            Window window3 = statusBarTransparent.getWindow();
            Intrinsics.m3932a((Object) window3, "window");
            if ((window3.getAttributes().flags & 67108864) == 0) {
                statusBarTransparent.getWindow().addFlags(67108864);
            }
        }
    }

    /* renamed from: a */
    public static final void m6175a(@NotNull FragmentActivity setStatusBarSystemUiFlagWithLight, boolean z) {
        Window window;
        View decorView;
        Intrinsics.m3921d(setStatusBarSystemUiFlagWithLight, "$this$setStatusBarSystemUiFlagWithLight");
        if (Build.VERSION.SDK_INT >= 21 && (window = setStatusBarSystemUiFlagWithLight.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.setSystemUiVisibility(m6173a(z));
        }
    }

    /* renamed from: a */
    public static final void m6176a(@NotNull FragmentActivity barTransparent) {
        Intrinsics.m3921d(barTransparent, "$this$barTransparent");
        m6165h(barTransparent);
        m6166g(barTransparent);
    }

    /* renamed from: a */
    public static final int m6172a(boolean z, boolean z2) {
        int i = Build.VERSION.SDK_INT;
        int i2 = 9984;
        if (i < 26) {
            return (i < 23 || !z) ? 1792 : 9984;
        }
        if (!z) {
            i2 = 1792;
        }
        return z2 ? i2 | 16 : i2;
    }

    /* renamed from: a */
    public static final int m6173a(boolean z) {
        return (Build.VERSION.SDK_INT < 23 || !z) ? 1280 : 9472;
    }
}
