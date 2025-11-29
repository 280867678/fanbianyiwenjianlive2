package com.flyco.tablayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.flyco.tablayout.R;

/* loaded from: classes.dex */
public class MsgView extends TextView {
    private Context o0;
    private GradientDrawable p0;
    private int q0;
    private int r0;
    private int s0;
    private int t0;
    private boolean u0;
    private boolean v0;

    public MsgView(Context context) {
        this(context, null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MsgView);
        this.q0 = obtainStyledAttributes.getColor(R.styleable.MsgView_mv_backgroundColor, 0);
        this.r0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.MsgView_mv_cornerRadius, 0);
        this.s0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.MsgView_mv_strokeWidth, 0);
        this.t0 = obtainStyledAttributes.getColor(R.styleable.MsgView_mv_strokeColor, 0);
        this.u0 = obtainStyledAttributes.getBoolean(R.styleable.MsgView_mv_isRadiusHalfHeight, false);
        this.v0 = obtainStyledAttributes.getBoolean(R.styleable.MsgView_mv_isWidthHeightEqual, false);
        obtainStyledAttributes.recycle();
    }

    public boolean b() {
        return this.v0;
    }

    public void c() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        a(this.p0, this.q0, this.t0);
        stateListDrawable.addState(new int[]{-16842919}, this.p0);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(stateListDrawable);
        } else {
            setBackgroundDrawable(stateListDrawable);
        }
    }

    public int getBackgroundColor() {
        return this.q0;
    }

    public int getCornerRadius() {
        return this.r0;
    }

    public int getStrokeColor() {
        return this.t0;
    }

    public int getStrokeWidth() {
        return this.s0;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (a()) {
            setCornerRadius(getHeight() / 2);
        } else {
            c();
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!b() || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.q0 = i;
        c();
    }

    public void setCornerRadius(int i) {
        this.r0 = a(i);
        c();
    }

    public void setIsRadiusHalfHeight(boolean z) {
        this.u0 = z;
        c();
    }

    public void setIsWidthHeightEqual(boolean z) {
        this.v0 = z;
        c();
    }

    public void setStrokeColor(int i) {
        this.t0 = i;
        c();
    }

    public void setStrokeWidth(int i) {
        this.s0 = a(i);
        c();
    }

    public MsgView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected int b(float f) {
        return (int) ((f * this.o0.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public MsgView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p0 = new GradientDrawable();
        this.o0 = context;
        a(context, attributeSet);
    }

    public boolean a() {
        return this.u0;
    }

    protected int a(float f) {
        return (int) ((f * this.o0.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void a(GradientDrawable gradientDrawable, int i, int i2) {
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(this.r0);
        gradientDrawable.setStroke(this.s0, i2);
    }
}
