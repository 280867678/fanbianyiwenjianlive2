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
/* loaded from: classes.dex */
public class BarConfig {

    /* renamed from: a */
    private final int f15071a;

    /* renamed from: b */
    private final int f15072b;

    /* renamed from: c */
    private final boolean f15073c;

    /* renamed from: d */
    private final int f15074d;

    /* renamed from: e */
    private final int f15075e;

    /* renamed from: f */
    private final boolean f15076f;

    /* renamed from: g */
    private final float f15077g;

    public BarConfig(Activity activity) {
        Resources resources = activity.getResources();
        boolean z = false;
        this.f15076f = resources.getConfiguration().orientation == 1;
        this.f15077g = m9705b(activity);
        this.f15071a = m9707a(resources, "status_bar_height");
        this.f15072b = m9708a((Context) activity);
        this.f15074d = m9704b((Context) activity);
        this.f15075e = m9702c(activity);
        this.f15073c = this.f15074d > 0 ? true : z;
    }

    @TargetApi(14)
    /* renamed from: a */
    private int m9708a(Context context) {
        if (Build.VERSION.SDK_INT < 14) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16843499, typedValue, true);
        return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
    }

    @TargetApi(14)
    /* renamed from: b */
    private int m9704b(Context context) {
        Resources resources = context.getResources();
        if (Build.VERSION.SDK_INT < 14 || !m9709a((Activity) context)) {
            return 0;
        }
        return m9707a(resources, this.f15076f ? "navigation_bar_height" : "navigation_bar_height_landscape");
    }

    @TargetApi(14)
    /* renamed from: c */
    private int m9702c(Context context) {
        Resources resources = context.getResources();
        if (Build.VERSION.SDK_INT < 14 || !m9709a((Activity) context)) {
            return 0;
        }
        return m9707a(resources, "navigation_bar_width");
    }

    @TargetApi(14)
    /* renamed from: a */
    private static boolean m9709a(Activity activity) {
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
    private int m9707a(Resources resources, String str) {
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
    private float m9705b(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 16) {
            activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        return Math.min(displayMetrics.widthPixels / displayMetrics.density, displayMetrics.heightPixels / displayMetrics.density);
    }

    /* renamed from: a */
    public boolean m9710a() {
        return this.f15077g >= 600.0f || this.f15076f;
    }

    /* renamed from: b */
    public int m9706b() {
        return this.f15071a;
    }

    /* renamed from: c */
    public int m9703c() {
        return this.f15072b;
    }

    /* renamed from: d */
    public boolean m9701d() {
        return this.f15073c;
    }

    /* renamed from: e */
    public int m9700e() {
        return this.f15074d;
    }

    /* renamed from: f */
    public int m9699f() {
        return this.f15075e;
    }
}
