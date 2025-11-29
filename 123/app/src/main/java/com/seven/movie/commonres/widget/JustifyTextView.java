package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes10.dex */
public class JustifyTextView extends AppCompatTextView {
    private Paint mPaint;
    private int width;

    public JustifyTextView(Context context) {
        this(context, null);
    }

    public JustifyTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public JustifyTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        this.mPaint = getPaint();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        this.width = i;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int measureText = (int) this.mPaint.measureText(getText().toString());
        startDrawable(measureText / getText().length(), (this.width - measureText) / (getText().length() - 1), canvas);
    }

    private void startDrawable(float f, float f2, Canvas canvas) {
        float textSize = getTextSize();
        float f3 = 0.0f;
        for (int i = 0; i < getText().length(); i++) {
            canvas.drawText(getText().toString().toCharArray()[i] + "", f3, textSize, this.mPaint);
            if (i != getText().length() - 1) {
                f3 += f + f2;
            }
        }
        canvas.save();
    }
}
