package com.flyco.tablayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.flyco.tablayout.C4188c;

/* loaded from: classes.dex */
public class MsgView extends TextView {

    /* renamed from: a */
    private Context f15776a;

    /* renamed from: b */
    private GradientDrawable f15777b;

    /* renamed from: c */
    private int f15778c;

    /* renamed from: d */
    private int f15779d;

    /* renamed from: e */
    private int f15780e;

    /* renamed from: f */
    private int f15781f;

    /* renamed from: g */
    private boolean f15782g;

    /* renamed from: h */
    private boolean f15783h;

    public MsgView(Context context) {
        this(context, null);
    }

    public MsgView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MsgView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15777b = new GradientDrawable();
        this.f15776a = context;
        m18052d(context, attributeSet);
    }

    /* renamed from: d */
    private void m18052d(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4188c.f15699H);
        this.f15778c = obtainStyledAttributes.getColor(C4188c.f15701I, 0);
        this.f15779d = obtainStyledAttributes.getDimensionPixelSize(C4188c.f15703J, 0);
        this.f15780e = obtainStyledAttributes.getDimensionPixelSize(C4188c.f15711N, 0);
        this.f15781f = obtainStyledAttributes.getColor(C4188c.f15709M, 0);
        this.f15782g = obtainStyledAttributes.getBoolean(C4188c.f15705K, false);
        this.f15783h = obtainStyledAttributes.getBoolean(C4188c.f15707L, false);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: f */
    private void m18053f(GradientDrawable gradientDrawable, int i, int i2) {
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(this.f15779d);
        gradientDrawable.setStroke(this.f15780e, i2);
    }

    /* renamed from: a */
    protected int mo14891a(float f) {
        return (int) ((f * this.f15776a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public boolean mo14892b() {
        return this.f15782g;
    }

    /* renamed from: c */
    public boolean mo14893c() {
        return this.f15783h;
    }

    /* renamed from: e */
    public void mo14894e() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        m18053f(this.f15777b, this.f15778c, this.f15781f);
        stateListDrawable.addState(new int[]{-16842919}, this.f15777b);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(stateListDrawable);
        } else {
            setBackgroundDrawable(stateListDrawable);
        }
    }

    public int getBackgroundColor() {
        return this.f15778c;
    }

    public int getCornerRadius() {
        return this.f15779d;
    }

    public int getStrokeColor() {
        return this.f15781f;
    }

    public int getStrokeWidth() {
        return this.f15780e;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (mo14892b()) {
            setCornerRadius(getHeight() / 2);
        } else {
            mo14894e();
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!mo14893c() || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f15778c = i;
        mo14894e();
    }

    public void setCornerRadius(int i) {
        this.f15779d = mo14891a(i);
        mo14894e();
    }

    public void setIsRadiusHalfHeight(boolean z) {
        this.f15782g = z;
        mo14894e();
    }

    public void setIsWidthHeightEqual(boolean z) {
        this.f15783h = z;
        mo14894e();
    }

    public void setStrokeColor(int i) {
        this.f15781f = i;
        mo14894e();
    }

    public void setStrokeWidth(int i) {
        this.f15780e = mo14891a(i);
        mo14894e();
    }
}
