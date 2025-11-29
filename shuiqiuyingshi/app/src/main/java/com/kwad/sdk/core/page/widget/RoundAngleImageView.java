package com.kwad.sdk.core.page.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes6.dex */
public class RoundAngleImageView extends ImageView {

    /* renamed from: a  reason: collision with root package name */
    private Path f3353a;

    /* renamed from: b  reason: collision with root package name */
    private float[] f3354b;
    private RectF c;

    public RoundAngleImageView(Context context) {
        this(context, null);
    }

    public RoundAngleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundAngleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3353a = new Path();
        this.c = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        float[] fArr = this.f3354b;
        if (fArr == null || fArr.length != 8) {
            super.onDraw(canvas);
            return;
        }
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float[] fArr2 = this.f3354b;
        float f = fArr2[1] + fArr2[7];
        this.f3353a.rewind();
        float f2 = measuredWidth;
        if (f2 >= fArr2[0] + fArr2[3]) {
            float f3 = measuredHeight;
            if (f3 > f) {
                this.c.set(0.0f, 0.0f, f2, f3);
                this.f3353a.addRoundRect(this.c, this.f3354b, Path.Direction.CW);
                canvas.clipPath(this.f3353a);
            }
        }
        super.onDraw(canvas);
    }

    public void setRadius(float f) {
        this.f3354b = new float[8];
        int i = 0;
        while (true) {
            float[] fArr = this.f3354b;
            if (i < fArr.length) {
                fArr[i] = f;
                i++;
            } else {
                return;
            }
        }
    }

    public void setRadius(float[] fArr) {
        this.f3354b = new float[8];
        int i = 0;
        while (true) {
            float[] fArr2 = this.f3354b;
            if (i < fArr2.length) {
                fArr2[i] = fArr[i];
                i++;
            } else {
                return;
            }
        }
    }
}
