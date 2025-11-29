package com.flyco.tablayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.flyco.tablayout.C2391R;

/* loaded from: classes.dex */
public class MsgView extends TextView {

    /* renamed from: a */
    private Context f14938a;

    /* renamed from: b */
    private GradientDrawable f14939b;

    /* renamed from: c */
    private int f14940c;

    /* renamed from: d */
    private int f14941d;

    /* renamed from: e */
    private int f14942e;

    /* renamed from: f */
    private int f14943f;

    /* renamed from: g */
    private boolean f14944g;

    /* renamed from: h */
    private boolean f14945h;

    public MsgView(Context context) {
        this(context, null);
    }

    public MsgView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MsgView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14939b = new GradientDrawable();
        this.f14938a = context;
        m26521a(context, attributeSet);
    }

    /* renamed from: a */
    private void m26521a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2391R.styleable.MsgView);
        this.f14940c = obtainStyledAttributes.getColor(C2391R.styleable.MsgView_mv_backgroundColor, 0);
        this.f14941d = obtainStyledAttributes.getDimensionPixelSize(C2391R.styleable.MsgView_mv_cornerRadius, 0);
        this.f14942e = obtainStyledAttributes.getDimensionPixelSize(C2391R.styleable.MsgView_mv_strokeWidth, 0);
        this.f14943f = obtainStyledAttributes.getColor(C2391R.styleable.MsgView_mv_strokeColor, 0);
        this.f14944g = obtainStyledAttributes.getBoolean(C2391R.styleable.MsgView_mv_isRadiusHalfHeight, false);
        this.f14945h = obtainStyledAttributes.getBoolean(C2391R.styleable.MsgView_mv_isWidthHeightEqual, false);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!m26519b() || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (m26523a()) {
            setCornerRadius(getHeight() / 2);
        } else {
            m26517c();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f14940c = i;
        m26517c();
    }

    public void setCornerRadius(int i) {
        this.f14941d = m26522a(i);
        m26517c();
    }

    public void setStrokeWidth(int i) {
        this.f14942e = m26522a(i);
        m26517c();
    }

    public void setStrokeColor(int i) {
        this.f14943f = i;
        m26517c();
    }

    public void setIsRadiusHalfHeight(boolean z) {
        this.f14944g = z;
        m26517c();
    }

    public void setIsWidthHeightEqual(boolean z) {
        this.f14945h = z;
        m26517c();
    }

    public int getBackgroundColor() {
        return this.f14940c;
    }

    public int getCornerRadius() {
        return this.f14941d;
    }

    public int getStrokeWidth() {
        return this.f14942e;
    }

    public int getStrokeColor() {
        return this.f14943f;
    }

    /* renamed from: a */
    public boolean m26523a() {
        return this.f14944g;
    }

    /* renamed from: b */
    public boolean m26519b() {
        return this.f14945h;
    }

    /* renamed from: a */
    protected int m26522a(float f) {
        return (int) ((f * this.f14938a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m26518b(float f) {
        return (int) ((f * this.f14938a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: a */
    private void m26520a(GradientDrawable gradientDrawable, int i, int i2) {
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(this.f14941d);
        gradientDrawable.setStroke(this.f14942e, i2);
    }

    /* renamed from: c */
    public void m26517c() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        m26520a(this.f14939b, this.f14940c, this.f14943f);
        stateListDrawable.addState(new int[]{-16842919}, this.f14939b);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(stateListDrawable);
        } else {
            setBackgroundDrawable(stateListDrawable);
        }
    }
}
