package com.one.cucumber.widget.round;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class RoundConstraintLayout extends ConstraintLayout implements AbstractC11107a {

    /* renamed from: j */
    private C11108b f38013j;

    public RoundConstraintLayout(Context context) {
        this(context, null, 0);
    }

    public RoundConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f38013j = new C11108b(this);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.RoundConstraintLayout);
            if (obtainStyledAttributes.getBoolean(C8607R.styleable.RoundConstraintLayout_asCircle, false)) {
                setAsCircle();
            } else {
                int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(C8607R.styleable.RoundConstraintLayout_cornerRadius, 0);
                if (dimensionPixelOffset > 0) {
                    setRadius(dimensionPixelOffset);
                } else {
                    int dimensionPixelOffset2 = obtainStyledAttributes.getDimensionPixelOffset(C8607R.styleable.RoundConstraintLayout_leftTopRadius, 0);
                    int dimensionPixelOffset3 = obtainStyledAttributes.getDimensionPixelOffset(C8607R.styleable.RoundConstraintLayout_leftBottomRadius, 0);
                    setRadius(dimensionPixelOffset2, obtainStyledAttributes.getDimensionPixelOffset(C8607R.styleable.RoundConstraintLayout_rightTopRadius, 0), dimensionPixelOffset3, obtainStyledAttributes.getDimensionPixelOffset(C8607R.styleable.RoundConstraintLayout_rightBottomRadius, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.constraint.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f38013j.m34618a(getWidth(), getHeight());
    }

    @Override // android.support.constraint.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int a = this.f38013j.m34616a(canvas);
        super.dispatchDraw(canvas);
        this.f38013j.m34617a(a, canvas);
    }

    @Override // com.one.cucumber.widget.round.AbstractC11107a
    public void setAsCircle() {
        this.f38013j.setAsCircle();
    }

    @Override // com.one.cucumber.widget.round.AbstractC11107a
    /* renamed from: b */
    public boolean mo34615b() {
        return this.f38013j.mo34615b();
    }

    @Override // com.one.cucumber.widget.round.AbstractC11107a
    public void setRadius(float f) {
        this.f38013j.setRadius(f);
    }

    @Override // com.one.cucumber.widget.round.AbstractC11107a
    public void setRadius(float f, float f2, float f3, float f4) {
        this.f38013j.setRadius(f, f2, f3, f4);
    }
}
