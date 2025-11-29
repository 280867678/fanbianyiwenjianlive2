package com.flyco.tablayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.flyco.tablayout.C4210c;

/* loaded from: classes.dex */
public class MsgView extends TextView {

    /* renamed from: a */
    private Context f15789a;

    /* renamed from: b */
    private GradientDrawable f15790b;

    /* renamed from: c */
    private int f15791c;

    /* renamed from: d */
    private int f15792d;

    /* renamed from: e */
    private int f15793e;

    /* renamed from: f */
    private int f15794f;

    /* renamed from: g */
    private boolean f15795g;

    /* renamed from: h */
    private boolean f15796h;

    public MsgView(Context context) {
        this(context, null);
    }

    public MsgView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MsgView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15790b = new GradientDrawable();
        this.f15789a = context;
        m12395d(context, attributeSet);
    }

    /* renamed from: d */
    private void m12395d(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4210c.f15712H);
        this.f15791c = obtainStyledAttributes.getColor(C4210c.f15714I, 0);
        this.f15792d = obtainStyledAttributes.getDimensionPixelSize(C4210c.f15716J, 0);
        this.f15793e = obtainStyledAttributes.getDimensionPixelSize(C4210c.f15724N, 0);
        this.f15794f = obtainStyledAttributes.getColor(C4210c.f15722M, 0);
        this.f15795g = obtainStyledAttributes.getBoolean(C4210c.f15718K, false);
        this.f15796h = obtainStyledAttributes.getBoolean(C4210c.f15720L, false);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: f */
    private void m12393f(GradientDrawable gradientDrawable, int i, int i2) {
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(this.f15792d);
        gradientDrawable.setStroke(this.f15793e, i2);
    }

    /* renamed from: a */
    protected int m12398a(float f) {
        return (int) ((f * this.f15789a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public boolean m12397b() {
        return this.f15795g;
    }

    /* renamed from: c */
    public boolean m12396c() {
        return this.f15796h;
    }

    /* renamed from: e */
    public void m12394e() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        m12393f(this.f15790b, this.f15791c, this.f15794f);
        stateListDrawable.addState(new int[]{-16842919}, this.f15790b);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(stateListDrawable);
        } else {
            setBackgroundDrawable(stateListDrawable);
        }
    }

    public int getBackgroundColor() {
        return this.f15791c;
    }

    public int getCornerRadius() {
        return this.f15792d;
    }

    public int getStrokeColor() {
        return this.f15794f;
    }

    public int getStrokeWidth() {
        return this.f15793e;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (m12397b()) {
            setCornerRadius(getHeight() / 2);
        } else {
            m12394e();
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!m12396c() || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f15791c = i;
        m12394e();
    }

    public void setCornerRadius(int i) {
        this.f15792d = m12398a(i);
        m12394e();
    }

    public void setIsRadiusHalfHeight(boolean z) {
        this.f15795g = z;
        m12394e();
    }

    public void setIsWidthHeightEqual(boolean z) {
        this.f15796h = z;
        m12394e();
    }

    public void setStrokeColor(int i) {
        this.f15794f = i;
        m12394e();
    }

    public void setStrokeWidth(int i) {
        this.f15793e = m12398a(i);
        m12394e();
    }
}
