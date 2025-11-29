package com.p051ms.banner.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;

/* renamed from: com.ms.banner.view.ArcShapeView */
/* loaded from: classes7.dex */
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
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPath = new Path();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(i, i2);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPaint.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), getHeight(), this.startColor, this.endColor, Shader.TileMode.CLAMP));
        if (this.direction == 0) {
            this.mPath.moveTo(0.0f, getHeight());
            this.mPath.quadTo(getWidth() / 2, getHeight() - (this.arcHeight * 2), getWidth(), getHeight());
            canvas.drawPath(this.mPath, this.mPaint);
            return;
        }
        this.mPath.moveTo(0.0f, getHeight() - this.arcHeight);
        this.mPath.lineTo(0.0f, getHeight());
        this.mPath.lineTo(getWidth(), getHeight());
        this.mPath.lineTo(getWidth(), getHeight() - this.arcHeight);
        this.mPath.quadTo(getWidth() / 2, getHeight() + this.arcHeight, 0.0f, getHeight() - this.arcHeight);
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
