package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.jess.arms.utils.DeviceUtils;

/* loaded from: classes10.dex */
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

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPaint = new Paint();
        this.mPaint.setStrokeWidth(DeviceUtils.dpToPixel(getContext(), 1.0f));
        this.mPaint.setColor(this.color);
        int width = getWidth();
        float height = (getHeight() + ((int) DeviceUtils.dpToPixel(getContext(), 4.0f))) / 2;
        canvas.drawLine(0.0f, height, width, height, this.mPaint);
    }
}
