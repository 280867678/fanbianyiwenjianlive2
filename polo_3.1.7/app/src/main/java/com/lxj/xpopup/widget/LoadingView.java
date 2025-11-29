package com.lxj.xpopup.widget;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import e.q.c.f.c;

/* loaded from: classes.dex */
public class LoadingView extends View {

    /* renamed from: b  reason: collision with root package name */
    public Paint f2906b;

    /* renamed from: c  reason: collision with root package name */
    public float f2907c;

    /* renamed from: d  reason: collision with root package name */
    public float f2908d;

    /* renamed from: e  reason: collision with root package name */
    public float f2909e;

    /* renamed from: f  reason: collision with root package name */
    public ArgbEvaluator f2910f;

    /* renamed from: g  reason: collision with root package name */
    public int f2911g;

    /* renamed from: h  reason: collision with root package name */
    public int f2912h;

    /* renamed from: i  reason: collision with root package name */
    public int f2913i;
    public float j;
    public int k;
    public float l;
    public float m;
    public Runnable n;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LoadingView loadingView = LoadingView.this;
            loadingView.k++;
            loadingView.invalidate();
        }
    }

    public LoadingView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.n);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i2;
        for (int i3 = this.f2913i - 1; i3 >= 0; i3--) {
            int abs = Math.abs(this.k + i3);
            this.f2906b.setColor(((Integer) this.f2910f.evaluate((((abs % i2) + 1) * 1.0f) / this.f2913i, Integer.valueOf(this.f2911g), Integer.valueOf(this.f2912h))).intValue());
            float f2 = this.l + this.f2908d;
            float f3 = (this.f2907c / 3.0f) + f2;
            float f4 = this.m;
            canvas.drawLine(f2, f4, f3, f4, this.f2906b);
            canvas.drawCircle(f2, this.m, this.f2909e / 2.0f, this.f2906b);
            canvas.drawCircle(f3, this.m, this.f2909e / 2.0f, this.f2906b);
            canvas.rotate(this.j, this.l, this.m);
        }
        postDelayed(this.n, 80L);
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f2907c = getMeasuredWidth() / 2;
        this.f2908d = this.f2907c / 2.5f;
        this.l = getMeasuredWidth() / 2;
        this.m = getMeasuredHeight() / 2;
        this.f2909e *= (getMeasuredWidth() * 1.0f) / c.a(getContext(), 30.0f);
        this.f2906b.setStrokeWidth(this.f2909e);
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LoadingView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2909e = 2.0f;
        this.f2910f = new ArgbEvaluator();
        this.f2911g = Color.parseColor("#CCCCCC");
        this.f2912h = Color.parseColor("#333333");
        this.f2913i = 12;
        this.j = 360.0f / this.f2913i;
        this.k = 0;
        this.n = new a();
        this.f2906b = new Paint(1);
        this.f2909e = c.a(context, this.f2909e);
        this.f2906b.setStrokeWidth(this.f2909e);
    }
}
