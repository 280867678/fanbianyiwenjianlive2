package com.niming.framework.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.niming.framework.C4728R;

/* loaded from: classes2.dex */
public class RedDotView extends AppCompatTextView {

    /* renamed from: a */
    private Context f26629a;

    /* renamed from: b */
    private GradientDrawable f26630b;

    /* renamed from: c */
    private int f26631c;

    /* renamed from: e */
    private int f26632e;

    /* renamed from: f */
    private int f26633f;

    /* renamed from: g */
    private int f26634g;

    /* renamed from: h */
    private boolean f26635h;

    /* renamed from: i */
    private boolean f26636i;

    public RedDotView(Context context) {
        this(context, null);
    }

    public RedDotView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RedDotView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26630b = new GradientDrawable();
        this.f26629a = context;
        m9367a(context, attributeSet);
    }

    /* renamed from: a */
    private void m9367a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4728R.styleable.RedDotView);
        this.f26631c = obtainStyledAttributes.getColor(C4728R.styleable.RedDotView_mv_backgroundColor, 0);
        this.f26632e = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.RedDotView_mv_cornerRadius, 0);
        this.f26633f = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.RedDotView_mv_strokeWidth, 0);
        this.f26634g = obtainStyledAttributes.getColor(C4728R.styleable.RedDotView_mv_strokeColor, 0);
        this.f26635h = obtainStyledAttributes.getBoolean(C4728R.styleable.RedDotView_mv_isRadiusHalfHeight, false);
        this.f26636i = obtainStyledAttributes.getBoolean(C4728R.styleable.RedDotView_mv_isWidthHeightEqual, true);
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        if (!m9365b() || getWidth() <= 0 || getHeight() <= 0) {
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
        if (m9369a()) {
            setCornerRadius(getHeight() / 2);
        } else {
            m9363c();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f26631c = i;
        m9363c();
    }

    public void setCornerRadius(int i) {
        this.f26632e = m9368a(i);
        m9363c();
    }

    public void setStrokeWidth(int i) {
        this.f26633f = m9368a(i);
        m9363c();
    }

    public void setStrokeColor(int i) {
        this.f26634g = i;
        m9363c();
    }

    public void setIsRadiusHalfHeight(boolean z) {
        this.f26635h = z;
        m9363c();
    }

    public void setIsWidthHeightEqual(boolean z) {
        this.f26636i = z;
        m9363c();
    }

    public int getBackgroundColor() {
        return this.f26631c;
    }

    public int getCornerRadius() {
        return this.f26632e;
    }

    public int getStrokeWidth() {
        return this.f26633f;
    }

    public int getStrokeColor() {
        return this.f26634g;
    }

    /* renamed from: a */
    public boolean m9369a() {
        return this.f26635h;
    }

    /* renamed from: b */
    public boolean m9365b() {
        return this.f26636i;
    }

    /* renamed from: a */
    protected int m9368a(float f) {
        return (int) ((f * this.f26629a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m9364b(float f) {
        return (int) ((f * this.f26629a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: a */
    private void m9366a(GradientDrawable gradientDrawable, int i, int i2) {
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(this.f26632e);
        gradientDrawable.setStroke(this.f26633f, i2);
    }

    /* renamed from: c */
    public void m9363c() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        m9366a(this.f26630b, this.f26631c, this.f26634g);
        stateListDrawable.addState(new int[]{-16842919}, this.f26630b);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(stateListDrawable);
        } else {
            setBackgroundDrawable(stateListDrawable);
        }
    }
}
