package com.gyf.barlibrary;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.gyf.barlibrary.a */
/* loaded from: classes4.dex */
public class C7502a {

    /* renamed from: a */
    private static final String f25000a = "status_bar_height";

    /* renamed from: b */
    private static final String f25001b = "navigation_bar_height";

    /* renamed from: c */
    private static final String f25002c = "navigation_bar_height_landscape";

    /* renamed from: d */
    private static final String f25003d = "navigation_bar_width";

    /* renamed from: e */
    private final int f25004e;

    /* renamed from: f */
    private final int f25005f;

    /* renamed from: g */
    private final boolean f25006g;

    /* renamed from: h */
    private final int f25007h;

    /* renamed from: i */
    private final int f25008i;

    /* renamed from: j */
    private final boolean f25009j;

    /* renamed from: k */
    private final float f25010k;

    public C7502a(Activity activity) {
        Resources resources = activity.getResources();
        boolean z = false;
        this.f25009j = resources.getConfiguration().orientation == 1;
        this.f25010k = m45055b(activity);
        this.f25004e = m45057a(resources, f25000a);
        this.f25005f = m45058a((Context) activity);
        this.f25007h = m45054b((Context) activity);
        this.f25008i = m45052c(activity);
        this.f25006g = this.f25007h > 0 ? true : z;
    }

    @TargetApi(14)
    /* renamed from: a */
    private int m45058a(Context context) {
        if (Build.VERSION.SDK_INT < 14) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16843499, typedValue, true);
        return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
    }

    @TargetApi(14)
    /* renamed from: b */
    private int m45054b(Context context) {
        Resources resources = context.getResources();
        if (Build.VERSION.SDK_INT < 14 || !m45059a((Activity) context)) {
            return 0;
        }
        return m45057a(resources, this.f25009j ? f25001b : f25002c);
    }

    @TargetApi(14)
    /* renamed from: c */
    private int m45052c(Context context) {
        Resources resources = context.getResources();
        if (Build.VERSION.SDK_INT < 14 || !m45059a((Activity) context)) {
            return 0;
        }
        return m45057a(resources, f25003d);
    }

    @TargetApi(14)
    /* renamed from: a */
    private static boolean m45059a(Activity activity) {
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
    private int m45057a(Resources resources, String str) {
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            int parseInt = Integer.parseInt(cls.getField(str).get(cls.newInstance()).toString());
            if (parseInt > 0) {
                return resources.getDimensionPixelSize(parseInt);
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    private float m45055b(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 16) {
            activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        return Math.min(displayMetrics.widthPixels / displayMetrics.density, displayMetrics.heightPixels / displayMetrics.density);
    }

    /* renamed from: a */
    public boolean m45060a() {
        return this.f25010k >= 600.0f || this.f25009j;
    }

    /* renamed from: b */
    public int m45056b() {
        return this.f25004e;
    }

    /* renamed from: c */
    public int m45053c() {
        return this.f25005f;
    }

    /* renamed from: d */
    public boolean m45051d() {
        return this.f25006g;
    }

    /* renamed from: e */
    public int m45050e() {
        return this.f25007h;
    }

    /* renamed from: f */
    public int m45049f() {
        return this.f25008i;
    }
}
