package com.seven.movie.commonres.widget.card;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

public class LabelView extends View {
    private ILabelViewHelper mLabelViewHelper;

    public LabelView(Context context) {
        this(context, null);
    }

    public LabelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LabelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mLabelViewHelper = new ILabelViewHelper(context, attributeSet);
    }

    public void setTextContent(String str) {
        this.mLabelViewHelper.setTextContent(str);
        invalidate();
    }

    public void setTextTitle(String str) {
        this.mLabelViewHelper.setTextTitle(str);
        invalidate();
    }

    public void setLabelBackGroundColor(int i) {
        this.mLabelViewHelper.setLabelBackGroundColor(i);
        invalidate();
    }

    public void setContentColor(int i) {
        this.mLabelViewHelper.setContentColor(i);
        invalidate();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mLabelViewHelper.drawLabel(this, canvas);
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        i = (double) this.mLabelViewHelper.getBgTriangleHeight();
        double sqrt = Math.sqrt(2.0d);
        Double.isNaN(i);
        i = (int) (i * sqrt);
        setMeasuredDimension(i, i);
    }
}
