package com.one.cucumber.widget;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.AbstractC0239m;
import com.blankj.utilcode.util.C3697q;
import com.one.cucumber.C8607R;

/* renamed from: com.one.cucumber.widget.t */
/* loaded from: classes4.dex */
public class C11116t {
    /* renamed from: a */
    public static GradientDrawable m34602a(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C3697q.m58303a(5.0f));
        gradientDrawable.setStroke(C3697q.m58303a(1.0f), context.getResources().getColor(C8607R.color.color_FFF8F1));
        gradientDrawable.setColor(context.getResources().getColor(C8607R.color.color_FFE8BB));
        return gradientDrawable;
    }

    /* renamed from: b */
    public static GradientDrawable m34599b(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C3697q.m58303a(5.0f));
        gradientDrawable.setStroke(C3697q.m58303a(1.0f), context.getResources().getColor(C8607R.color.transparent));
        gradientDrawable.setColor(context.getResources().getColor(C8607R.color.color_F6f8f9));
        return gradientDrawable;
    }

    /* renamed from: c */
    public static GradientDrawable m34598c(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C3697q.m58303a(5.0f));
        gradientDrawable.setStroke(C3697q.m58303a(1.0f), context.getResources().getColor(C8607R.color.color_ddb368));
        gradientDrawable.setColor(context.getResources().getColor(C8607R.color.color_FFF6EF));
        return gradientDrawable;
    }

    /* renamed from: d */
    public static GradientDrawable m34597d(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C3697q.m58303a(5.0f));
        gradientDrawable.setStroke(C3697q.m58303a(1.0f), context.getResources().getColor(C8607R.color.color_dbdbdb));
        gradientDrawable.setColor(context.getResources().getColor(C8607R.color.white));
        return gradientDrawable;
    }

    /* renamed from: e */
    public static GradientDrawable m34596e(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C3697q.m58303a(20.0f));
        gradientDrawable.setStroke(C3697q.m58303a(1.0f), context.getResources().getColor(C8607R.color.color_f5f5f7));
        return gradientDrawable;
    }

    /* renamed from: f */
    public static GradientDrawable m34595f(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C3697q.m58303a(20.0f));
        gradientDrawable.setColor(context.getResources().getColor(C8607R.color.color_f5f5f7));
        return gradientDrawable;
    }

    /* renamed from: g */
    public static GradientDrawable m34594g(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C3697q.m58303a(20.0f));
        gradientDrawable.setColor(context.getResources().getColor(C8607R.color.color_ffd7b7));
        return gradientDrawable;
    }

    /* renamed from: h */
    public static GradientDrawable m34593h(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{-2247832, -1128325});
        gradientDrawable.setCornerRadius(C3697q.m58303a(20.0f));
        return gradientDrawable;
    }

    /* renamed from: i */
    public static GradientDrawable m34592i(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C3697q.m58303a(15.0f));
        gradientDrawable.setColor(context.getResources().getColor(C8607R.color.color_fed900));
        return gradientDrawable;
    }

    /* renamed from: a */
    public static GradientDrawable m34601a(Context context, int i, @AbstractC0239m int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C3697q.m58303a(i));
        gradientDrawable.setColor(context.getResources().getColor(i2));
        return gradientDrawable;
    }

    /* renamed from: a */
    public static GradientDrawable m34600a(Context context, int i, @AbstractC0239m int i2, @AbstractC0239m int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C3697q.m58303a(i));
        gradientDrawable.setStroke(C3697q.m58303a(1.0f), context.getResources().getColor(i3));
        gradientDrawable.setColor(context.getResources().getColor(i2));
        return gradientDrawable;
    }

    /* renamed from: a */
    public static GradientDrawable m34603a(int i, int[] iArr) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C3697q.m58303a(i));
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setColors(iArr);
        return gradientDrawable;
    }
}
