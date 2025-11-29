package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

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

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        this.width = i;
    }

    protected void onDraw(Canvas canvas) {
        int measureText = (int) this.mPaint.measureText(getText().toString());
        startDrawable((float) (measureText / getText().length()), (float) ((this.width - measureText) / (getText().length() - 1)), canvas);
    }

    private void startDrawable(float f, float f2, Canvas canvas) {
        float textSize = getTextSize();
        float f3 = 0.0f;
        for (int i = 0; i < getText().length(); i++) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getText().toString().toCharArray()[i]);
            stringBuilder.append("");
            canvas.drawText(stringBuilder.toString(), f3, textSize, this.mPaint);
            if (i != getText().length() - 1) {
                f3 += f + f2;
            }
        }
        canvas.save();
    }
}
