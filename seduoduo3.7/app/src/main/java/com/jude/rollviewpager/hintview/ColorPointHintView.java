package com.jude.rollviewpager.hintview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.jude.rollviewpager.Util;

/* loaded from: classes2.dex */
public class ColorPointHintView extends ShapeHintView {

    /* renamed from: f */
    public int f32502f;

    /* renamed from: g */
    public int f32503g;

    public ColorPointHintView(Context context, int i, int i2) {
        super(context);
        this.f32502f = i;
        this.f32503g = i2;
    }

    @Override // com.jude.rollviewpager.hintview.ShapeHintView
    /* renamed from: a */
    public Drawable mo8659a() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.f32502f);
        gradientDrawable.setCornerRadius(Util.m8679a(getContext(), 4.0f));
        gradientDrawable.setSize(Util.m8679a(getContext(), 8.0f), Util.m8679a(getContext(), 8.0f));
        return gradientDrawable;
    }

    @Override // com.jude.rollviewpager.hintview.ShapeHintView
    /* renamed from: b */
    public Drawable mo8658b() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.f32503g);
        gradientDrawable.setCornerRadius(Util.m8679a(getContext(), 4.0f));
        gradientDrawable.setSize(Util.m8679a(getContext(), 8.0f), Util.m8679a(getContext(), 8.0f));
        return gradientDrawable;
    }
}
