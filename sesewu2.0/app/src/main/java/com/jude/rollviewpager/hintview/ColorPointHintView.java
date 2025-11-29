package com.jude.rollviewpager.hintview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import tencent.p682v7.AnimatorSetCompat;

/* loaded from: classes.dex */
public class ColorPointHintView extends ShapeHintView {

    /* renamed from: f */
    public int f2641f;

    /* renamed from: g */
    public int f2642g;

    public ColorPointHintView(Context context, int i, int i2) {
        super(context);
        this.f2641f = i;
        this.f2642g = i2;
    }

    @Override // com.jude.rollviewpager.hintview.ShapeHintView
    /* renamed from: b */
    public Drawable mo11629b() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.f2641f);
        gradientDrawable.setCornerRadius(AnimatorSetCompat.m2310w(getContext(), 4.0f));
        gradientDrawable.setSize(AnimatorSetCompat.m2310w(getContext(), 8.0f), AnimatorSetCompat.m2310w(getContext(), 8.0f));
        return gradientDrawable;
    }

    @Override // com.jude.rollviewpager.hintview.ShapeHintView
    /* renamed from: c */
    public Drawable mo11628c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.f2642g);
        gradientDrawable.setCornerRadius(AnimatorSetCompat.m2310w(getContext(), 4.0f));
        gradientDrawable.setSize(AnimatorSetCompat.m2310w(getContext(), 8.0f), AnimatorSetCompat.m2310w(getContext(), 8.0f));
        return gradientDrawable;
    }
}
