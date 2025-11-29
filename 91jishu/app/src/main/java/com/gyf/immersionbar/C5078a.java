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
public class C5078a {

    /* renamed from: a */
    private final int f19658a;

    /* renamed from: b */
    private final int f19659b;

    /* renamed from: c */
    private final boolean f19660c;

    /* renamed from: d */
    private final int f19661d;

    /* renamed from: e */
    private final int f19662e;

    /* renamed from: f */
    private final boolean f19663f;

    /* renamed from: g */
    private final float f19664g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5078a(Activity activity) {
        boolean z = false;
        this.f19663f = activity.getResources().getConfiguration().orientation == 1;
        this.f19664g = m8475h(activity);
        this.f19658a = m8480c(activity, "status_bar_height");
        this.f19659b = m8481b(activity);
        int m8478e = m8478e(activity);
        this.f19661d = m8478e;
        this.f19662e = m8476g(activity);
        this.f19660c = m8478e > 0 ? true : z;
    }

    @TargetApi(14)
    /* renamed from: b */
    private int m8481b(Activity activity) {
        int i = 0;
        if (Build.VERSION.SDK_INT >= 14) {
            View findViewById = activity.getWindow().findViewById(C5100q.f19772a);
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
    private int m8480c(Context context, String str) {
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
    private int m8478e(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !m8473j((Activity) context)) {
            return 0;
        }
        return m8480c(context, this.f19663f ? "navigation_bar_height" : "navigation_bar_height_landscape");
    }

    @TargetApi(14)
    /* renamed from: g */
    private int m8476g(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !m8473j((Activity) context)) {
            return 0;
        }
        return m8480c(context, "navigation_bar_width");
    }

    @SuppressLint({"NewApi"})
    /* renamed from: h */
    private float m8475h(Activity activity) {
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
    private boolean m8473j(Activity activity) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 17) {
            if (Settings.Global.getInt(activity.getContentResolver(), "force_fsg_nav_bar", 0) != 0) {
                return false;
            }
            if (C5096m.m8353f()) {
                if (C5096m.m8350i() || i < 21) {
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
    public int m8482a() {
        return this.f19659b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m8479d() {
        return this.f19661d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m8477f() {
        return this.f19662e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int m8474i() {
        return this.f19658a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public boolean m8472k() {
        return this.f19660c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public boolean m8471l() {
        return this.f19664g >= 600.0f || this.f19663f;
    }
}
