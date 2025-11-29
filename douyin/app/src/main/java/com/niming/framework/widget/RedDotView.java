package com.niming.framework.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.niming.framework.R;

/* loaded from: classes2.dex */
public class RedDotView extends AppCompatTextView {
    private Context s0;
    private GradientDrawable t0;
    private int u0;
    private int v0;
    private int w0;
    private int x0;
    private boolean y0;
    private boolean z0;

    public RedDotView(Context context) {
        this(context, null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RedDotView);
        this.u0 = obtainStyledAttributes.getColor(R.styleable.RedDotView_mv_backgroundColor, 0);
        this.v0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.RedDotView_mv_cornerRadius, 0);
        this.w0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.RedDotView_mv_strokeWidth, 0);
        this.x0 = obtainStyledAttributes.getColor(R.styleable.RedDotView_mv_strokeColor, 0);
        this.y0 = obtainStyledAttributes.getBoolean(R.styleable.RedDotView_mv_isRadiusHalfHeight, false);
        this.z0 = obtainStyledAttributes.getBoolean(R.styleable.RedDotView_mv_isWidthHeightEqual, true);
        obtainStyledAttributes.recycle();
    }

    protected int b(float f) {
        return (int) ((f * this.s0.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public boolean e() {
        return this.y0;
    }

    public boolean f() {
        return this.z0;
    }

    public void g() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        a(this.t0, this.u0, this.x0);
        stateListDrawable.addState(new int[]{-16842919}, this.t0);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(stateListDrawable);
        } else {
            setBackgroundDrawable(stateListDrawable);
        }
    }

    public int getBackgroundColor() {
        return this.u0;
    }

    public int getCornerRadius() {
        return this.v0;
    }

    public int getStrokeColor() {
        return this.x0;
    }

    public int getStrokeWidth() {
        return this.w0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (e()) {
            setCornerRadius(getHeight() / 2);
        } else {
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        if (!f() || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.u0 = i;
        g();
    }

    public void setCornerRadius(int i) {
        this.v0 = a(i);
        g();
    }

    public void setIsRadiusHalfHeight(boolean z) {
        this.y0 = z;
        g();
    }

    public void setIsWidthHeightEqual(boolean z) {
        this.z0 = z;
        g();
    }

    public void setStrokeColor(int i) {
        this.x0 = i;
        g();
    }

    public void setStrokeWidth(int i) {
        this.w0 = a(i);
        g();
    }

    public RedDotView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RedDotView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.t0 = new GradientDrawable();
        this.s0 = context;
        a(context, attributeSet);
    }

    protected int a(float f) {
        return (int) ((f * this.s0.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void a(GradientDrawable gradientDrawable, int i, int i2) {
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(this.v0);
        gradientDrawable.setStroke(this.w0, i2);
    }
}
