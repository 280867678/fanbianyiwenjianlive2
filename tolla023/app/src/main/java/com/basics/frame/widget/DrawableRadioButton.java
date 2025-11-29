package com.basics.frame.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import p063c.p089d.p090a.C1451i;

/* loaded from: classes.dex */
public class DrawableRadioButton extends AppCompatRadioButton {

    /* renamed from: d */
    private int f13732d;

    /* renamed from: e */
    private int f13733e;

    /* renamed from: f */
    private int f13734f;

    /* renamed from: g */
    private int f13735g;

    /* renamed from: h */
    private int f13736h;

    /* renamed from: i */
    private int f13737i;

    /* renamed from: j */
    private int f13738j;

    /* renamed from: k */
    private int f13739k;

    /* renamed from: l */
    private Drawable f13740l;

    /* renamed from: m */
    private Drawable f13741m;

    /* renamed from: n */
    private Drawable f13742n;

    /* renamed from: o */
    private Drawable f13743o;

    public DrawableRadioButton(Context context) {
        this(context, null);
    }

    public DrawableRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DrawableRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1451i.f6721W);
        this.f13732d = (int) obtainStyledAttributes.getDimension(C1451i.f6766i0, 0.0f);
        this.f13733e = (int) obtainStyledAttributes.getDimension(C1451i.f6762h0, 0.0f);
        this.f13734f = (int) obtainStyledAttributes.getDimension(C1451i.f6742c0, 0.0f);
        this.f13735g = (int) obtainStyledAttributes.getDimension(C1451i.f6738b0, 0.0f);
        this.f13736h = (int) obtainStyledAttributes.getDimension(C1451i.f6754f0, 0.0f);
        this.f13737i = (int) obtainStyledAttributes.getDimension(C1451i.f6750e0, 0.0f);
        this.f13738j = (int) obtainStyledAttributes.getDimension(C1451i.f6730Z, 0.0f);
        this.f13739k = (int) obtainStyledAttributes.getDimension(C1451i.f6727Y, 0.0f);
        this.f13740l = obtainStyledAttributes.getDrawable(C1451i.f6758g0);
        this.f13741m = obtainStyledAttributes.getDrawable(C1451i.f6734a0);
        this.f13742n = obtainStyledAttributes.getDrawable(C1451i.f6746d0);
        this.f13743o = obtainStyledAttributes.getDrawable(C1451i.f6724X);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        setCompoundDrawablesWithIntrinsicBounds(this.f13741m, this.f13740l, this.f13742n, this.f13743o);
    }

    public void setBottomDrawable(Drawable drawable) {
        this.f13743o = drawable;
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            drawable.setBounds(0, 0, this.f13734f, this.f13735g);
        }
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, this.f13732d, this.f13733e);
        }
        if (drawable3 != null) {
            drawable3.setBounds(0, 0, this.f13736h, this.f13737i);
        }
        if (drawable4 != null) {
            drawable4.setBounds(0, 0, this.f13738j, this.f13739k);
        }
        setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    public void setLeftDrawable(Drawable drawable) {
        this.f13741m = drawable;
    }

    public void setRightDrawable(Drawable drawable) {
        this.f13742n = drawable;
    }

    public void setTopDrawable(Drawable drawable) {
        this.f13740l = drawable;
    }
}
