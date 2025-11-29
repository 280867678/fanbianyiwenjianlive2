package com.basics.frame.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import p063c.p089d.p090a.C1424i;

/* loaded from: classes.dex */
public class DrawableRadioButton extends AppCompatRadioButton {

    /* renamed from: d */
    private int f13564d;

    /* renamed from: e */
    private int f13565e;

    /* renamed from: f */
    private int f13566f;

    /* renamed from: g */
    private int f13567g;

    /* renamed from: h */
    private int f13568h;

    /* renamed from: i */
    private int f13569i;

    /* renamed from: j */
    private int f13570j;

    /* renamed from: k */
    private int f13571k;

    /* renamed from: l */
    private Drawable f13572l;

    /* renamed from: m */
    private Drawable f13573m;

    /* renamed from: n */
    private Drawable f13574n;

    /* renamed from: o */
    private Drawable f13575o;

    public DrawableRadioButton(Context context) {
        this(context, null);
    }

    public DrawableRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DrawableRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1424i.f6720V);
        this.f13564d = (int) obtainStyledAttributes.getDimension(C1424i.f6764h0, 0.0f);
        this.f13565e = (int) obtainStyledAttributes.getDimension(C1424i.f6760g0, 0.0f);
        this.f13566f = (int) obtainStyledAttributes.getDimension(C1424i.f6740b0, 0.0f);
        this.f13567g = (int) obtainStyledAttributes.getDimension(C1424i.f6736a0, 0.0f);
        this.f13568h = (int) obtainStyledAttributes.getDimension(C1424i.f6752e0, 0.0f);
        this.f13569i = (int) obtainStyledAttributes.getDimension(C1424i.f6748d0, 0.0f);
        this.f13570j = (int) obtainStyledAttributes.getDimension(C1424i.f6729Y, 0.0f);
        this.f13571k = (int) obtainStyledAttributes.getDimension(C1424i.f6726X, 0.0f);
        this.f13572l = obtainStyledAttributes.getDrawable(C1424i.f6756f0);
        this.f13573m = obtainStyledAttributes.getDrawable(C1424i.f6732Z);
        this.f13574n = obtainStyledAttributes.getDrawable(C1424i.f6744c0);
        this.f13575o = obtainStyledAttributes.getDrawable(C1424i.f6723W);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        setCompoundDrawablesWithIntrinsicBounds(this.f13573m, this.f13572l, this.f13574n, this.f13575o);
    }

    public void setBottomDrawable(Drawable drawable) {
        this.f13575o = drawable;
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            drawable.setBounds(0, 0, this.f13566f, this.f13567g);
        }
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, this.f13564d, this.f13565e);
        }
        if (drawable3 != null) {
            drawable3.setBounds(0, 0, this.f13568h, this.f13569i);
        }
        if (drawable4 != null) {
            drawable4.setBounds(0, 0, this.f13570j, this.f13571k);
        }
        setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    public void setLeftDrawable(Drawable drawable) {
        this.f13573m = drawable;
    }

    public void setRightDrawable(Drawable drawable) {
        this.f13574n = drawable;
    }

    public void setTopDrawable(Drawable drawable) {
        this.f13572l = drawable;
    }
}
