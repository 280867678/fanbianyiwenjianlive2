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

/* renamed from: com.gyf.immersionbar.a */
/* loaded from: classes4.dex */
class C7517a {

    /* renamed from: a */
    private final int f25102a;

    /* renamed from: b */
    private final int f25103b;

    /* renamed from: c */
    private final boolean f25104c;

    /* renamed from: d */
    private final int f25105d;

    /* renamed from: e */
    private final int f25106e;

    /* renamed from: f */
    private final boolean f25107f;

    /* renamed from: g */
    private final float f25108g;

    /* renamed from: h */
    private final boolean f25109h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7517a(Activity activity) {
        boolean z = false;
        this.f25107f = activity.getResources().getConfiguration().orientation == 1;
        this.f25108g = m44860b(activity);
        this.f25102a = m44862a(activity, "status_bar_height");
        this.f25103b = m44863a((Context) activity);
        this.f25105d = m44859b((Context) activity);
        this.f25106e = m44857c(activity);
        this.f25104c = this.f25105d > 0 ? true : z;
        this.f25109h = C7540l.m44643a(activity);
    }

    @TargetApi(14)
    /* renamed from: a */
    private int m44863a(Context context) {
        if (Build.VERSION.SDK_INT < 14) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16843499, typedValue, true);
        return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
    }

    @TargetApi(14)
    /* renamed from: b */
    private int m44859b(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !m44864a((Activity) context)) {
            return 0;
        }
        return m44862a(context, this.f25107f ? "navigation_bar_height" : "navigation_bar_height_landscape");
    }

    @TargetApi(14)
    /* renamed from: c */
    private int m44857c(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !m44864a((Activity) context)) {
            return 0;
        }
        return m44862a(context, "navigation_bar_width");
    }

    @TargetApi(14)
    /* renamed from: a */
    private boolean m44864a(Activity activity) {
        if (Build.VERSION.SDK_INT >= 17) {
            if (Settings.Global.getInt(activity.getContentResolver(), "force_fsg_nav_bar", 0) != 0) {
                return false;
            }
            if (C7541m.m44629d()) {
                if (C7541m.m44625h() || Build.VERSION.SDK_INT < 21) {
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
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        int i = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        return i2 - displayMetrics2.widthPixels > 0 || i - displayMetrics2.heightPixels > 0;
    }

    /* renamed from: a */
    private int m44862a(Context context, String str) {
        try {
            int identifier = Resources.getSystem().getIdentifier(str, "dimen", "android");
            if (identifier > 0) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
                int dimensionPixelSize2 = Resources.getSystem().getDimensionPixelSize(identifier);
                if (dimensionPixelSize2 >= dimensionPixelSize) {
                    return dimensionPixelSize2;
                }
                return Math.round((dimensionPixelSize * Resources.getSystem().getDisplayMetrics().density) / context.getResources().getDisplayMetrics().density);
            }
        } catch (Resources.NotFoundException unused) {
        }
        return 0;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    private float m44860b(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 16) {
            activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        return Math.min(displayMetrics.widthPixels / displayMetrics.density, displayMetrics.heightPixels / displayMetrics.density);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m44865a() {
        return this.f25108g >= 600.0f || this.f25107f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m44861b() {
        return this.f25102a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m44858c() {
        return this.f25103b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m44856d() {
        return this.f25104c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m44855e() {
        return this.f25105d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m44854f() {
        return this.f25106e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m44853g() {
        return this.f25109h;
    }
}
