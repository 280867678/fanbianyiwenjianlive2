package com.cxw.comment.video;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.cxw.comment.R$styleable;
import com.google.android.exoplayer2.util.o000O00O;

/* loaded from: classes3.dex */
public class JzvdStdRound extends o000O00O {
    public int leftBottomRadius;
    public int leftTopRadius;
    public int radius;
    public int rightBottomRadius;
    public int rightTopRadius;

    public JzvdStdRound(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Path path = new Path();
        if (this.radius > 0) {
            RectF rectF = new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            int i = this.radius;
            path.addRoundRect(rectF, i, i, Path.Direction.CW);
        } else {
            RectF rectF2 = new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            int i2 = this.leftTopRadius;
            int i3 = this.rightTopRadius;
            int i4 = this.rightBottomRadius;
            int i5 = this.leftBottomRadius;
            path.addRoundRect(rectF2, new float[]{i2, i2, i3, i3, i4, i4, i5, i5}, Path.Direction.CW);
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        }
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
    }

    public void initAttrs(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.JzvdStdRound);
        this.radius = obtainStyledAttributes.getDimensionPixelSize(R$styleable.JzvdStdRound_jz_radius, 0);
        this.leftTopRadius = obtainStyledAttributes.getDimensionPixelSize(R$styleable.JzvdStdRound_jz_left_top_radius, 0);
        this.rightTopRadius = obtainStyledAttributes.getDimensionPixelSize(R$styleable.JzvdStdRound_jz_right_top_radius, 0);
        this.rightBottomRadius = obtainStyledAttributes.getDimensionPixelSize(R$styleable.JzvdStdRound_jz_right_bottom_radius, 0);
        this.leftBottomRadius = obtainStyledAttributes.getDimensionPixelSize(R$styleable.JzvdStdRound_jz_left_bottom_radius, 0);
    }

    public void setLeftBottomRadius(int i) {
        this.leftBottomRadius = i;
        invalidate();
    }

    public void setLeftTopRadius(int i) {
        this.leftTopRadius = i;
        invalidate();
    }

    public void setRadius(int i) {
        this.radius = i;
        invalidate();
    }

    public void setRightBottomRadius(int i) {
        this.rightBottomRadius = i;
        invalidate();
    }

    public void setRightTopRadius(int i) {
        this.rightTopRadius = i;
        invalidate();
    }

    public JzvdStdRound(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initAttrs(context, attributeSet);
    }
}
