package com.basics.frame.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import p063c.p089d.p090a.C1442i;

/* loaded from: classes.dex */
public class DrawableRadioButton extends AppCompatRadioButton {

    /* renamed from: d */
    private int f13570d;

    /* renamed from: e */
    private int f13571e;

    /* renamed from: f */
    private int f13572f;

    /* renamed from: g */
    private int f13573g;

    /* renamed from: h */
    private int f13574h;

    /* renamed from: i */
    private int f13575i;

    /* renamed from: j */
    private int f13576j;

    /* renamed from: k */
    private int f13577k;

    /* renamed from: l */
    private Drawable f13578l;

    /* renamed from: m */
    private Drawable f13579m;

    /* renamed from: n */
    private Drawable f13580n;

    /* renamed from: o */
    private Drawable f13581o;

    public DrawableRadioButton(Context context) {
        this(context, null);
    }

    public DrawableRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DrawableRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1442i.f6726V);
        this.f13570d = (int) obtainStyledAttributes.getDimension(C1442i.f6770h0, 0.0f);
        this.f13571e = (int) obtainStyledAttributes.getDimension(C1442i.f6766g0, 0.0f);
        this.f13572f = (int) obtainStyledAttributes.getDimension(C1442i.f6746b0, 0.0f);
        this.f13573g = (int) obtainStyledAttributes.getDimension(C1442i.f6742a0, 0.0f);
        this.f13574h = (int) obtainStyledAttributes.getDimension(C1442i.f6758e0, 0.0f);
        this.f13575i = (int) obtainStyledAttributes.getDimension(C1442i.f6754d0, 0.0f);
        this.f13576j = (int) obtainStyledAttributes.getDimension(C1442i.f6735Y, 0.0f);
        this.f13577k = (int) obtainStyledAttributes.getDimension(C1442i.f6732X, 0.0f);
        this.f13578l = obtainStyledAttributes.getDrawable(C1442i.f6762f0);
        this.f13579m = obtainStyledAttributes.getDrawable(C1442i.f6738Z);
        this.f13580n = obtainStyledAttributes.getDrawable(C1442i.f6750c0);
        this.f13581o = obtainStyledAttributes.getDrawable(C1442i.f6729W);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        setCompoundDrawablesWithIntrinsicBounds(this.f13579m, this.f13578l, this.f13580n, this.f13581o);
    }

    public void setBottomDrawable(Drawable drawable) {
        this.f13581o = drawable;
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            drawable.setBounds(0, 0, this.f13572f, this.f13573g);
        }
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, this.f13570d, this.f13571e);
        }
        if (drawable3 != null) {
            drawable3.setBounds(0, 0, this.f13574h, this.f13575i);
        }
        if (drawable4 != null) {
            drawable4.setBounds(0, 0, this.f13576j, this.f13577k);
        }
        setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    public void setLeftDrawable(Drawable drawable) {
        this.f13579m = drawable;
    }

    public void setRightDrawable(Drawable drawable) {
        this.f13580n = drawable;
    }

    public void setTopDrawable(Drawable drawable) {
        this.f13578l = drawable;
    }
}
