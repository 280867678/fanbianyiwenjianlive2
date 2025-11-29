package com.zackratos.ultimatebarx.ultimatebarx.extension;

import android.content.res.Resources;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.zackratos.ultimatebarx.ultimatebarx.extension.ContextKt */
/* loaded from: classes2.dex */
public final class Context {
    /* renamed from: a */
    public static final int m6162a(@NotNull android.content.Context context, String str) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier(str, "dimen", "android"));
    }

    /* renamed from: b */
    public static final boolean m6161b(@NotNull android.content.Context landscape) {
        Intrinsics.m3921d(landscape, "$this$landscape");
        Resources resources = landscape.getResources();
        Intrinsics.m3932a((Object) resources, "resources");
        return resources.getConfiguration().orientation == 2;
    }

    /* renamed from: c */
    public static final int m6160c(@NotNull android.content.Context navigationBarHeight) {
        Intrinsics.m3921d(navigationBarHeight, "$this$navigationBarHeight");
        return m6162a(navigationBarHeight, "navigation_bar_height");
    }

    /* renamed from: d */
    public static final int m6159d(@NotNull android.content.Context screenHeight) {
        Intrinsics.m3921d(screenHeight, "$this$screenHeight");
        Object systemService = screenHeight.getSystemService("window");
        if (systemService != null) {
            Point point = new Point();
            ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
            return point.y;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
    }

    /* renamed from: e */
    public static final int m6158e(@NotNull android.content.Context statusBarHeight) {
        Intrinsics.m3921d(statusBarHeight, "$this$statusBarHeight");
        return m6162a(statusBarHeight, "status_bar_height");
    }

    @ColorInt
    /* renamed from: a */
    public static final int m6163a(@NotNull android.content.Context getColorInt, @ColorRes int i) {
        Intrinsics.m3921d(getColorInt, "$this$getColorInt");
        return ContextCompat.m40149a(getColorInt, i);
    }

    /* renamed from: a */
    public static final boolean m6164a(@NotNull android.content.Context commonNavigationBarExist) {
        Intrinsics.m3921d(commonNavigationBarExist, "$this$commonNavigationBarExist");
        Object systemService = commonNavigationBarExist.getSystemService("window");
        if (systemService != null) {
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            int i = displayMetrics.heightPixels;
            int i2 = displayMetrics.widthPixels;
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics2);
            return i2 - displayMetrics2.widthPixels > 0 || i - displayMetrics2.heightPixels > 0;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
    }
}
