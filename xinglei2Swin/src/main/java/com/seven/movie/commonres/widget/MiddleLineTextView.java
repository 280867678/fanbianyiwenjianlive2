package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.jess.arms.utils.DeviceUtils;

public class MiddleLineTextView extends AppCompatTextView {
    int color = -16777216;
    private Paint mPaint;

    public MiddleLineTextView(Context context) {
        super(context);
    }

    public MiddleLineTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MiddleLineTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setColor(int i) {
        this.color = i;
        postInvalidate();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPaint = new Paint();
        this.mPaint.setStrokeWidth(DeviceUtils.dpToPixel(getContext(), 1.0f));
        this.mPaint.setColor(this.color);
        float height = (float) ((getHeight() + ((int) DeviceUtils.dpToPixel(getContext(), 4.0f))) / 2);
        Canvas canvas2 = canvas;
        float f = height;
        canvas2.drawLine(0.0f, f, (float) getWidth(), height, this.mPaint);
    }
}
