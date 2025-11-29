package com.flyco.tablayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.flyco.tablayout.C4283c;

/* loaded from: classes.dex */
public class MsgView extends TextView {

    /* renamed from: a */
    private Context f15962a;

    /* renamed from: b */
    private GradientDrawable f15963b;

    /* renamed from: c */
    private int f15964c;

    /* renamed from: d */
    private int f15965d;

    /* renamed from: e */
    private int f15966e;

    /* renamed from: f */
    private int f15967f;

    /* renamed from: g */
    private boolean f15968g;

    /* renamed from: h */
    private boolean f15969h;

    public MsgView(Context context) {
        this(context, null);
    }

    public MsgView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MsgView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15963b = new GradientDrawable();
        this.f15962a = context;
        m13305d(context, attributeSet);
    }

    /* renamed from: d */
    private void m13305d(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4283c.f15885H);
        this.f15964c = obtainStyledAttributes.getColor(C4283c.f15887I, 0);
        this.f15965d = obtainStyledAttributes.getDimensionPixelSize(C4283c.f15889J, 0);
        this.f15966e = obtainStyledAttributes.getDimensionPixelSize(C4283c.f15897N, 0);
        this.f15967f = obtainStyledAttributes.getColor(C4283c.f15895M, 0);
        this.f15968g = obtainStyledAttributes.getBoolean(C4283c.f15891K, false);
        this.f15969h = obtainStyledAttributes.getBoolean(C4283c.f15893L, false);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: f */
    private void m13303f(GradientDrawable gradientDrawable, int i, int i2) {
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(this.f15965d);
        gradientDrawable.setStroke(this.f15966e, i2);
    }

    /* renamed from: a */
    protected int m13308a(float f) {
        return (int) ((f * this.f15962a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public boolean m13307b() {
        return this.f15968g;
    }

    /* renamed from: c */
    public boolean m13306c() {
        return this.f15969h;
    }

    /* renamed from: e */
    public void m13304e() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        m13303f(this.f15963b, this.f15964c, this.f15967f);
        stateListDrawable.addState(new int[]{-16842919}, this.f15963b);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(stateListDrawable);
        } else {
            setBackgroundDrawable(stateListDrawable);
        }
    }

    public int getBackgroundColor() {
        return this.f15964c;
    }

    public int getCornerRadius() {
        return this.f15965d;
    }

    public int getStrokeColor() {
        return this.f15967f;
    }

    public int getStrokeWidth() {
        return this.f15966e;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (m13307b()) {
            setCornerRadius(getHeight() / 2);
        } else {
            m13304e();
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!m13306c() || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f15964c = i;
        m13304e();
    }

    public void setCornerRadius(int i) {
        this.f15965d = m13308a(i);
        m13304e();
    }

    public void setIsRadiusHalfHeight(boolean z) {
        this.f15968g = z;
        m13304e();
    }

    public void setIsWidthHeightEqual(boolean z) {
        this.f15969h = z;
        m13304e();
    }

    public void setStrokeColor(int i) {
        this.f15967f = i;
        m13304e();
    }

    public void setStrokeWidth(int i) {
        this.f15966e = m13308a(i);
        m13304e();
    }
}
