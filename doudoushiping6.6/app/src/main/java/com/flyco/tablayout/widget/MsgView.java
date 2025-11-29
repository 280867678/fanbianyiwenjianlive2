package com.flyco.tablayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.flyco.tablayout.C5142R;

/* loaded from: classes4.dex */
public class MsgView extends TextView {

    /* renamed from: a */
    private Context f15340a;

    /* renamed from: b */
    private GradientDrawable f15341b;

    /* renamed from: c */
    private int f15342c;

    /* renamed from: d */
    private int f15343d;

    /* renamed from: e */
    private int f15344e;

    /* renamed from: f */
    private int f15345f;

    /* renamed from: g */
    private boolean f15346g;

    /* renamed from: h */
    private boolean f15347h;

    public MsgView(Context context) {
        this(context, null);
    }

    public MsgView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MsgView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15341b = new GradientDrawable();
        this.f15340a = context;
        m52418a(context, attributeSet);
    }

    /* renamed from: a */
    private void m52418a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5142R.styleable.MsgView);
        this.f15342c = obtainStyledAttributes.getColor(C5142R.styleable.MsgView_mv_backgroundColor, 0);
        this.f15343d = obtainStyledAttributes.getDimensionPixelSize(C5142R.styleable.MsgView_mv_cornerRadius, 0);
        this.f15344e = obtainStyledAttributes.getDimensionPixelSize(C5142R.styleable.MsgView_mv_strokeWidth, 0);
        this.f15345f = obtainStyledAttributes.getColor(C5142R.styleable.MsgView_mv_strokeColor, 0);
        this.f15346g = obtainStyledAttributes.getBoolean(C5142R.styleable.MsgView_mv_isRadiusHalfHeight, false);
        this.f15347h = obtainStyledAttributes.getBoolean(C5142R.styleable.MsgView_mv_isWidthHeightEqual, false);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!m52416b() || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (m52420a()) {
            setCornerRadius(getHeight() / 2);
        } else {
            setBgSelector();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f15342c = i;
        setBgSelector();
    }

    public void setCornerRadius(int i) {
        this.f15343d = m52419a(i);
        setBgSelector();
    }

    public void setStrokeWidth(int i) {
        this.f15344e = m52419a(i);
        setBgSelector();
    }

    public void setStrokeColor(int i) {
        this.f15345f = i;
        setBgSelector();
    }

    public void setIsRadiusHalfHeight(boolean z) {
        this.f15346g = z;
        setBgSelector();
    }

    public void setIsWidthHeightEqual(boolean z) {
        this.f15347h = z;
        setBgSelector();
    }

    public int getBackgroundColor() {
        return this.f15342c;
    }

    public int getCornerRadius() {
        return this.f15343d;
    }

    public int getStrokeWidth() {
        return this.f15344e;
    }

    public int getStrokeColor() {
        return this.f15345f;
    }

    /* renamed from: a */
    public boolean m52420a() {
        return this.f15346g;
    }

    /* renamed from: b */
    public boolean m52416b() {
        return this.f15347h;
    }

    /* renamed from: a */
    protected int m52419a(float f) {
        return (int) ((f * this.f15340a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m52415b(float f) {
        return (int) ((f * this.f15340a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: a */
    private void m52417a(GradientDrawable gradientDrawable, int i, int i2) {
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(this.f15343d);
        gradientDrawable.setStroke(this.f15344e, i2);
    }

    public void setBgSelector() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        m52417a(this.f15341b, this.f15342c, this.f15345f);
        stateListDrawable.addState(new int[]{-16842919}, this.f15341b);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(stateListDrawable);
        } else {
            setBackgroundDrawable(stateListDrawable);
        }
    }
}
