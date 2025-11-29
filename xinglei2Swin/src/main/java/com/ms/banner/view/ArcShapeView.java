package com.ms.banner.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Shader.TileMode;
import android.util.AttributeSet;
import android.view.View;

public class ArcShapeView extends View {
    private int arcHeight;
    private int direction;
    private int endColor;
    private Paint mPaint;
    private Path mPath;
    private int startColor;

    public ArcShapeView(Context context) {
        this(context, null);
    }

    public ArcShapeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ArcShapeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.arcHeight = 0;
        this.startColor = -1;
        this.endColor = -1;
        this.direction = 0;
        this.mPaint = new Paint();
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStyle(Style.FILL);
        this.mPath = new Path();
    }

    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(i, i2);
        super.onMeasure(i, i2);
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPaint.setShader(new LinearGradient(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), this.startColor, this.endColor, TileMode.CLAMP));
        if (this.direction == 0) {
            this.mPath.moveTo(0.0f, (float) getHeight());
            this.mPath.quadTo((float) (getWidth() / 2), (float) (getHeight() - (this.arcHeight * 2)), (float) getWidth(), (float) getHeight());
            canvas.drawPath(this.mPath, this.mPaint);
            return;
        }
        this.mPath.moveTo(0.0f, (float) (getHeight() - this.arcHeight));
        this.mPath.lineTo(0.0f, (float) getHeight());
        this.mPath.lineTo((float) getWidth(), (float) getHeight());
        this.mPath.lineTo((float) getWidth(), (float) (getHeight() - this.arcHeight));
        this.mPath.quadTo((float) (getWidth() / 2), (float) (getHeight() + this.arcHeight), 0.0f, (float) (getHeight() - this.arcHeight));
        canvas.drawPath(this.mPath, this.mPaint);
    }

    public void setArcHeight(int i) {
        this.arcHeight = i;
    }

    public void setBackground(int i, int i2) {
        this.startColor = i;
        this.endColor = i2;
    }

    public void setDirection(int i) {
        this.direction = i;
    }
}
