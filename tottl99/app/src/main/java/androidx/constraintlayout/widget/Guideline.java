package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Guideline extends View {
    public Guideline(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setVisibility(8);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setGuidelineBegin(int i) {
        ConstraintLayout.C0387b c0387b = (ConstraintLayout.C0387b) getLayoutParams();
        c0387b.f1930a = i;
        setLayoutParams(c0387b);
    }

    public void setGuidelineEnd(int i) {
        ConstraintLayout.C0387b c0387b = (ConstraintLayout.C0387b) getLayoutParams();
        c0387b.f1932b = i;
        setLayoutParams(c0387b);
    }

    public void setGuidelinePercent(float f) {
        ConstraintLayout.C0387b c0387b = (ConstraintLayout.C0387b) getLayoutParams();
        c0387b.f1934c = f;
        setLayoutParams(c0387b);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
