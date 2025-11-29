package com.one.cucumber.widget.round;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.support.p022v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class RoundImageView extends AppCompatImageView implements AbstractC11107a {

    /* renamed from: a */
    private C11108b f38014a;

    public RoundImageView(Context context) {
        this(context, null, 0);
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f38014a = new C11108b(this);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.RoundImageView);
            if (obtainStyledAttributes.getBoolean(C8607R.styleable.RoundConstraintLayout_asCircle, false)) {
                setAsCircle();
            } else {
                int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(C8607R.styleable.RoundImageView_cornerRadius, 0);
                if (dimensionPixelOffset > 0) {
                    setRadius(dimensionPixelOffset);
                } else {
                    int dimensionPixelOffset2 = obtainStyledAttributes.getDimensionPixelOffset(C8607R.styleable.RoundImageView_leftTopRadius, 0);
                    int dimensionPixelOffset3 = obtainStyledAttributes.getDimensionPixelOffset(C8607R.styleable.RoundImageView_leftBottomRadius, 0);
                    setRadius(dimensionPixelOffset2, obtainStyledAttributes.getDimensionPixelOffset(C8607R.styleable.RoundImageView_rightTopRadius, 0), dimensionPixelOffset3, obtainStyledAttributes.getDimensionPixelOffset(C8607R.styleable.RoundImageView_rightBottomRadius, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f38014a.m34618a(getWidth(), getHeight());
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        int a = this.f38014a.m34616a(canvas);
        super.onDraw(canvas);
        this.f38014a.m34617a(a, canvas);
    }

    @Override // com.one.cucumber.widget.round.AbstractC11107a
    public void setAsCircle() {
        this.f38014a.setAsCircle();
    }

    @Override // com.one.cucumber.widget.round.AbstractC11107a
    /* renamed from: b */
    public boolean mo34615b() {
        return this.f38014a.mo34615b();
    }

    @Override // com.one.cucumber.widget.round.AbstractC11107a
    public void setRadius(float f) {
        this.f38014a.setRadius(f);
    }

    @Override // com.one.cucumber.widget.round.AbstractC11107a
    public void setRadius(float f, float f2, float f3, float f4) {
        this.f38014a.setRadius(f, f2, f3, f4);
    }
}
