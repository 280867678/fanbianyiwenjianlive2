package com.lxj.xpopup.widget;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.lxj.xpopup.e.c;

/* loaded from: classes2.dex */
public class LoadingView extends View {
    private Runnable A0;
    private Paint o0;
    private float p0;
    private float q0;
    private float r0;
    private ArgbEvaluator s0;
    private int t0;
    private int u0;
    int v0;
    float w0;
    int x0;
    float y0;
    float z0;

    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LoadingView loadingView = LoadingView.this;
            loadingView.x0++;
            loadingView.invalidate();
        }
    }

    public LoadingView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.A0);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        for (int i2 = this.v0 - 1; i2 >= 0; i2--) {
            int abs = Math.abs(this.x0 + i2);
            this.o0.setColor(((Integer) this.s0.evaluate((((abs % i) + 1) * 1.0f) / this.v0, Integer.valueOf(this.t0), Integer.valueOf(this.u0))).intValue());
            float f = this.y0 + this.q0;
            float f2 = (this.p0 / 3.0f) + f;
            float f3 = this.z0;
            canvas.drawLine(f, f3, f2, f3, this.o0);
            canvas.drawCircle(f, this.z0, this.r0 / 2.0f, this.o0);
            canvas.drawCircle(f2, this.z0, this.r0 / 2.0f, this.o0);
            canvas.rotate(this.w0, this.y0, this.z0);
        }
        postDelayed(this.A0, 80L);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.p0 = getMeasuredWidth() / 2;
        this.q0 = this.p0 / 2.5f;
        this.y0 = getMeasuredWidth() / 2;
        this.z0 = getMeasuredHeight() / 2;
        this.r0 *= (getMeasuredWidth() * 1.0f) / c.a(getContext(), 30.0f);
        this.o0.setStrokeWidth(this.r0);
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r0 = 2.0f;
        this.s0 = new ArgbEvaluator();
        this.t0 = Color.parseColor("#CCCCCC");
        this.u0 = Color.parseColor("#333333");
        this.v0 = 12;
        this.w0 = 360.0f / this.v0;
        this.x0 = 0;
        this.A0 = new a();
        this.o0 = new Paint(1);
        this.r0 = c.a(context, this.r0);
        this.o0.setStrokeWidth(this.r0);
    }
}
