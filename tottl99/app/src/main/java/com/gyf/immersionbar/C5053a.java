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
public class C5053a {

    /* renamed from: a */
    private final int f19645a;

    /* renamed from: b */
    private final int f19646b;

    /* renamed from: c */
    private final boolean f19647c;

    /* renamed from: d */
    private final int f19648d;

    /* renamed from: e */
    private final int f19649e;

    /* renamed from: f */
    private final boolean f19650f;

    /* renamed from: g */
    private final float f19651g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5053a(Activity activity) {
        boolean z = false;
        this.f19650f = activity.getResources().getConfiguration().orientation == 1;
        this.f19651g = m22626h(activity);
        this.f19645a = m22623c(activity, "status_bar_height");
        this.f19646b = m22622b(activity);
        int m22624e = m22624e(activity);
        this.f19648d = m22624e;
        this.f19649e = m22625g(activity);
        this.f19647c = m22624e > 0 ? true : z;
    }

    @TargetApi(14)
    /* renamed from: b */
    private int m22622b(Activity activity) {
        int i = 0;
        if (Build.VERSION.SDK_INT >= 14) {
            View findViewById = activity.getWindow().findViewById(C5075q.f19759a);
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
    private int m22623c(Context context, String str) {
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
    private int m22624e(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !m22627j((Activity) context)) {
            return 0;
        }
        return m22623c(context, this.f19650f ? "navigation_bar_height" : "navigation_bar_height_landscape");
    }

    @TargetApi(14)
    /* renamed from: g */
    private int m22625g(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !m22627j((Activity) context)) {
            return 0;
        }
        return m22623c(context, "navigation_bar_width");
    }

    @SuppressLint({"NewApi"})
    /* renamed from: h */
    private float m22626h(Activity activity) {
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
    private boolean m22627j(Activity activity) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 17) {
            if (Settings.Global.getInt(activity.getContentResolver(), "force_fsg_nav_bar", 0) != 0) {
                return false;
            }
            if (C5071m.m22752f()) {
                if (C5071m.m22755i() || i < 21) {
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
    public int mo18401a() {
        return this.f19646b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int mo18402d() {
        return this.f19648d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int mo18403f() {
        return this.f19649e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int mo18404i() {
        return this.f19645a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public boolean mo18405k() {
        return this.f19647c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public boolean mo18406l() {
        return this.f19651g >= 600.0f || this.f19650f;
    }
}
