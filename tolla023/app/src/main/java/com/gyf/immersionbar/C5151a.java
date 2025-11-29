package com.gyf.immersionbar;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.gyf.immersionbar.a */
/* loaded from: classes.dex */
public class C5151a {

    /* renamed from: a */
    private final int f19831a;

    /* renamed from: b */
    private final int f19832b;

    /* renamed from: c */
    private final boolean f19833c;

    /* renamed from: d */
    private final int f19834d;

    /* renamed from: e */
    private final int f19835e;

    /* renamed from: f */
    private final boolean f19836f;

    /* renamed from: g */
    private final float f19837g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5151a(Activity activity) {
        boolean z = false;
        this.f19836f = activity.getResources().getConfiguration().orientation == 1;
        this.f19837g = m9385h(activity);
        this.f19831a = m9390c(activity, "status_bar_height");
        this.f19832b = m9391b(activity);
        int m9388e = m9388e(activity);
        this.f19834d = m9388e;
        this.f19835e = m9386g(activity);
        this.f19833c = m9388e > 0 ? true : z;
    }

    @TargetApi(14)
    /* renamed from: b */
    private int m9391b(Activity activity) {
        int i = 0;
        if (Build.VERSION.SDK_INT >= 14) {
            View findViewById = activity.getWindow().findViewById(C5173q.f19945a);
            if (findViewById != null) {
                i = findViewById.getMeasuredHeight();
            }
            if (i != 0) {
                return i;
            }
            TypedValue typedValue = new TypedValue();
            activity.getTheme().resolveAttribute(16843499, typedValue, true);
            return TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics());
        }
        return 0;
    }

    /* renamed from: c */
    private int m9390c(Context context, String str) {
        try {
            int identifier = Resources.getSystem().getIdentifier(str, "dimen", "android");
            if (identifier > 0) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
                int dimensionPixelSize2 = Resources.getSystem().getDimensionPixelSize(identifier);
                if (dimensionPixelSize2 >= dimensionPixelSize) {
                    return dimensionPixelSize2;
                }
                float f = (dimensionPixelSize * Resources.getSystem().getDisplayMetrics().density) / context.getResources().getDisplayMetrics().density;
                return (int) (f >= 0.0f ? f + 0.5f : f - 0.5f);
            }
        } catch (Resources.NotFoundException unused) {
        }
        return 0;
    }

    @TargetApi(14)
    /* renamed from: e */
    private int m9388e(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !m9383j((Activity) context)) {
            return 0;
        }
        return m9390c(context, this.f19836f ? "navigation_bar_height" : "navigation_bar_height_landscape");
    }

    @TargetApi(14)
    /* renamed from: g */
    private int m9386g(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !m9383j((Activity) context)) {
            return 0;
        }
        return m9390c(context, "navigation_bar_width");
    }

    @SuppressLint({"NewApi"})
    /* renamed from: h */
    private float m9385h(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        int i = Build.VERSION.SDK_INT;
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        if (i >= 16) {
            defaultDisplay.getRealMetrics(displayMetrics);
        } else {
            defaultDisplay.getMetrics(displayMetrics);
        }
        float f = displayMetrics.density;
        return Math.min(displayMetrics.widthPixels / f, displayMetrics.heightPixels / f);
    }

    @TargetApi(14)
    /* renamed from: j */
    private boolean m9383j(Activity activity) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 17) {
            if (Settings.Global.getInt(activity.getContentResolver(), "force_fsg_nav_bar", 0) != 0) {
                return false;
            }
            if (C5169m.m9263f()) {
                if (C5169m.m9260i() || i < 21) {
                    if (Settings.System.getInt(activity.getContentResolver(), "navigationbar_is_min", 0) != 0) {
                        return false;
                    }
                } else if (Settings.Global.getInt(activity.getContentResolver(), "navigationbar_is_min", 0) != 0) {
                    return false;
                }
            }
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (i >= 17) {
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        int i2 = displayMetrics.heightPixels;
        int i3 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        return i3 - displayMetrics2.widthPixels > 0 || i2 - displayMetrics2.heightPixels > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m9392a() {
        return this.f19832b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m9389d() {
        return this.f19834d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m9387f() {
        return this.f19835e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int m9384i() {
        return this.f19831a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public boolean m9382k() {
        return this.f19833c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public boolean m9381l() {
        return this.f19837g >= 600.0f || this.f19836f;
    }
}
