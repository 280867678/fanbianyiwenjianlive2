package com.lxj.xpopup.widget;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import p067e.p273q.p276c.p281f.XPopupUtils;

/* loaded from: classes.dex */
public class LoadingView extends View {

    /* renamed from: b */
    public Paint f4193b;

    /* renamed from: c */
    public float f4194c;

    /* renamed from: d */
    public float f4195d;

    /* renamed from: e */
    public float f4196e;

    /* renamed from: f */
    public ArgbEvaluator f4197f;

    /* renamed from: g */
    public int f4198g;

    /* renamed from: h */
    public int f4199h;

    /* renamed from: i */
    public int f4200i;

    /* renamed from: j */
    public float f4201j;

    /* renamed from: k */
    public int f4202k;

    /* renamed from: l */
    public float f4203l;

    /* renamed from: m */
    public float f4204m;

    /* renamed from: n */
    public Runnable f4205n;

    /* renamed from: com.lxj.xpopup.widget.LoadingView$a */
    /* loaded from: classes.dex */
    public class RunnableC1766a implements Runnable {
        public RunnableC1766a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LoadingView loadingView = LoadingView.this;
            loadingView.f4202k++;
            loadingView.invalidate();
        }
    }

    public LoadingView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f4205n);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        for (int i2 = this.f4200i - 1; i2 >= 0; i2--) {
            int abs = Math.abs(this.f4202k + i2);
            this.f4193b.setColor(((Integer) this.f4197f.evaluate((((abs % i) + 1) * 1.0f) / this.f4200i, Integer.valueOf(this.f4198g), Integer.valueOf(this.f4199h))).intValue());
            float f = this.f4203l + this.f4195d;
            float f2 = (this.f4194c / 3.0f) + f;
            float f3 = this.f4204m;
            canvas.drawLine(f, f3, f2, f3, this.f4193b);
            canvas.drawCircle(f, this.f4204m, this.f4196e / 2.0f, this.f4193b);
            canvas.drawCircle(f2, this.f4204m, this.f4196e / 2.0f, this.f4193b);
            canvas.rotate(this.f4201j, this.f4203l, this.f4204m);
        }
        postDelayed(this.f4205n, 80L);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f4194c = getMeasuredWidth() / 2;
        this.f4195d = this.f4194c / 2.5f;
        this.f4203l = getMeasuredWidth() / 2;
        this.f4204m = getMeasuredHeight() / 2;
        this.f4196e *= (getMeasuredWidth() * 1.0f) / XPopupUtils.m4772a(getContext(), 30.0f);
        this.f4193b.setStrokeWidth(this.f4196e);
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4196e = 2.0f;
        this.f4197f = new ArgbEvaluator();
        this.f4198g = Color.parseColor("#CCCCCC");
        this.f4199h = Color.parseColor("#333333");
        this.f4200i = 12;
        this.f4201j = 360.0f / this.f4200i;
        this.f4202k = 0;
        this.f4205n = new RunnableC1766a();
        this.f4193b = new Paint(1);
        this.f4196e = XPopupUtils.m4772a(context, this.f4196e);
        this.f4193b.setStrokeWidth(this.f4196e);
    }
}
