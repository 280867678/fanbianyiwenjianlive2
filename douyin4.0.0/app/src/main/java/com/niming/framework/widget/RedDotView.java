package com.niming.framework.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.niming.framework.C5124R;

/* loaded from: classes2.dex */
public class RedDotView extends AppCompatTextView {

    /* renamed from: a */
    private Context f28839a;

    /* renamed from: b */
    private GradientDrawable f28840b;

    /* renamed from: c */
    private int f28841c;

    /* renamed from: e */
    private int f28842e;

    /* renamed from: f */
    private int f28843f;

    /* renamed from: g */
    private int f28844g;

    /* renamed from: h */
    private boolean f28845h;

    /* renamed from: i */
    private boolean f28846i;

    public RedDotView(Context context) {
        this(context, null);
    }

    public RedDotView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RedDotView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28840b = new GradientDrawable();
        this.f28839a = context;
        m11747a(context, attributeSet);
    }

    /* renamed from: a */
    private void m11747a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5124R.styleable.RedDotView);
        this.f28841c = obtainStyledAttributes.getColor(C5124R.styleable.RedDotView_mv_backgroundColor, 0);
        this.f28842e = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.RedDotView_mv_cornerRadius, 0);
        this.f28843f = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.RedDotView_mv_strokeWidth, 0);
        this.f28844g = obtainStyledAttributes.getColor(C5124R.styleable.RedDotView_mv_strokeColor, 0);
        this.f28845h = obtainStyledAttributes.getBoolean(C5124R.styleable.RedDotView_mv_isRadiusHalfHeight, false);
        this.f28846i = obtainStyledAttributes.getBoolean(C5124R.styleable.RedDotView_mv_isWidthHeightEqual, true);
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        if (!m11745b() || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (m11749a()) {
            setCornerRadius(getHeight() / 2);
        } else {
            m11743c();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f28841c = i;
        m11743c();
    }

    public void setCornerRadius(int i) {
        this.f28842e = m11748a(i);
        m11743c();
    }

    public void setStrokeWidth(int i) {
        this.f28843f = m11748a(i);
        m11743c();
    }

    public void setStrokeColor(int i) {
        this.f28844g = i;
        m11743c();
    }

    public void setIsRadiusHalfHeight(boolean z) {
        this.f28845h = z;
        m11743c();
    }

    public void setIsWidthHeightEqual(boolean z) {
        this.f28846i = z;
        m11743c();
    }

    public int getBackgroundColor() {
        return this.f28841c;
    }

    public int getCornerRadius() {
        return this.f28842e;
    }

    public int getStrokeWidth() {
        return this.f28843f;
    }

    public int getStrokeColor() {
        return this.f28844g;
    }

    /* renamed from: a */
    public boolean m11749a() {
        return this.f28845h;
    }

    /* renamed from: b */
    public boolean m11745b() {
        return this.f28846i;
    }

    /* renamed from: a */
    protected int m11748a(float f) {
        return (int) ((f * this.f28839a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m11744b(float f) {
        return (int) ((f * this.f28839a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: a */
    private void m11746a(GradientDrawable gradientDrawable, int i, int i2) {
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(this.f28842e);
        gradientDrawable.setStroke(this.f28843f, i2);
    }

    /* renamed from: c */
    public void m11743c() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        m11746a(this.f28840b, this.f28841c, this.f28844g);
        stateListDrawable.addState(new int[]{-16842919}, this.f28840b);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(stateListDrawable);
        } else {
            setBackgroundDrawable(stateListDrawable);
        }
    }
}
