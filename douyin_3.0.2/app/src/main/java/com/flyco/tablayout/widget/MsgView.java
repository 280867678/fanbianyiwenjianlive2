package com.flyco.tablayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.flyco.tablayout.C2043R;

/* loaded from: classes.dex */
public class MsgView extends TextView {

    /* renamed from: a */
    private Context f13000a;

    /* renamed from: b */
    private GradientDrawable f13001b;

    /* renamed from: c */
    private int f13002c;

    /* renamed from: d */
    private int f13003d;

    /* renamed from: e */
    private int f13004e;

    /* renamed from: f */
    private int f13005f;

    /* renamed from: g */
    private boolean f13006g;

    /* renamed from: h */
    private boolean f13007h;

    public MsgView(Context context) {
        this(context, null);
    }

    public MsgView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MsgView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13001b = new GradientDrawable();
        this.f13000a = context;
        m23838a(context, attributeSet);
    }

    /* renamed from: a */
    private void m23838a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2043R.styleable.MsgView);
        this.f13002c = obtainStyledAttributes.getColor(C2043R.styleable.MsgView_mv_backgroundColor, 0);
        this.f13003d = obtainStyledAttributes.getDimensionPixelSize(C2043R.styleable.MsgView_mv_cornerRadius, 0);
        this.f13004e = obtainStyledAttributes.getDimensionPixelSize(C2043R.styleable.MsgView_mv_strokeWidth, 0);
        this.f13005f = obtainStyledAttributes.getColor(C2043R.styleable.MsgView_mv_strokeColor, 0);
        this.f13006g = obtainStyledAttributes.getBoolean(C2043R.styleable.MsgView_mv_isRadiusHalfHeight, false);
        this.f13007h = obtainStyledAttributes.getBoolean(C2043R.styleable.MsgView_mv_isWidthHeightEqual, false);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!m23836b() || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (m23840a()) {
            setCornerRadius(getHeight() / 2);
        } else {
            m23834c();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f13002c = i;
        m23834c();
    }

    public void setCornerRadius(int i) {
        this.f13003d = m23839a(i);
        m23834c();
    }

    public void setStrokeWidth(int i) {
        this.f13004e = m23839a(i);
        m23834c();
    }

    public void setStrokeColor(int i) {
        this.f13005f = i;
        m23834c();
    }

    public void setIsRadiusHalfHeight(boolean z) {
        this.f13006g = z;
        m23834c();
    }

    public void setIsWidthHeightEqual(boolean z) {
        this.f13007h = z;
        m23834c();
    }

    public int getBackgroundColor() {
        return this.f13002c;
    }

    public int getCornerRadius() {
        return this.f13003d;
    }

    public int getStrokeWidth() {
        return this.f13004e;
    }

    public int getStrokeColor() {
        return this.f13005f;
    }

    /* renamed from: a */
    public boolean m23840a() {
        return this.f13006g;
    }

    /* renamed from: b */
    public boolean m23836b() {
        return this.f13007h;
    }

    /* renamed from: a */
    protected int m23839a(float f) {
        return (int) ((f * this.f13000a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m23835b(float f) {
        return (int) ((f * this.f13000a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: a */
    private void m23837a(GradientDrawable gradientDrawable, int i, int i2) {
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(this.f13003d);
        gradientDrawable.setStroke(this.f13004e, i2);
    }

    /* renamed from: c */
    public void m23834c() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        m23837a(this.f13001b, this.f13002c, this.f13005f);
        stateListDrawable.addState(new int[]{-16842919}, this.f13001b);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(stateListDrawable);
        } else {
            setBackgroundDrawable(stateListDrawable);
        }
    }
}
