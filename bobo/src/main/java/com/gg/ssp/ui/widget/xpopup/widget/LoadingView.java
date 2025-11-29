package com.gg.ssp.ui.widget.xpopup.widget;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.gg.ssp.ui.widget.xpopup.d.d;

public class LoadingView extends View {
    int a;
    float b;
    int c;
    float d;
    float e;
    private Paint f;
    private float g;
    private float h;
    private float i;
    private ArgbEvaluator j;
    private int k;
    private int l;
    private Runnable m;

    public LoadingView(Context context) {
        this(context, null);
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LoadingView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.i = 2.0f;
        this.j = new ArgbEvaluator();
        this.k = Color.parseColor("#CCCCCC");
        this.l = Color.parseColor("#333333");
        this.a = 12;
        this.b = 360.0f / ((float) this.a);
        this.c = 0;
        this.m = new a(this);
        this.f = new Paint(1);
        this.i = (float) d.a(context, this.i);
        this.f.setStrokeWidth(this.i);
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.g = (float) (getMeasuredWidth() / 2);
        this.h = this.g / 2.5f;
        this.d = (float) (getMeasuredWidth() / 2);
        this.e = (float) (getMeasuredHeight() / 2);
        this.i *= (((float) getMeasuredWidth()) * 1.0f) / ((float) d.a(getContext(), 30.0f));
        this.f.setStrokeWidth(this.i);
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        for (int i2 = this.a - 1; i2 >= 0; i2--) {
            int abs = Math.abs(this.c + i2);
            int i3 = this.a;
            this.f.setColor(((Integer) this.j.evaluate((((float) ((abs % i3) + 1)) * 1.0f) / ((float) i3), Integer.valueOf(this.k), Integer.valueOf(this.l))).intValue());
            float f2 = this.d + this.h;
            float f3 = (this.g / 3.0f) + f2;
            float f4 = this.e;
            canvas.drawLine(f2, f4, f3, f4, this.f);
            canvas.drawCircle(f2, this.e, this.i / 2.0f, this.f);
            canvas.drawCircle(f3, this.e, this.i / 2.0f, this.f);
            canvas.rotate(this.b, this.d, this.e);
        }
        postDelayed(this.m, 80);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.m);
    }
}
