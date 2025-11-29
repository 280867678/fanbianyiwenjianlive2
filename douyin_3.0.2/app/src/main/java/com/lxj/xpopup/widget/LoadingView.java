package com.lxj.xpopup.widget;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.lxj.xpopup.p253c.XPopupUtils;

/* loaded from: classes2.dex */
public class LoadingView extends View {

    /* renamed from: a */
    int f25974a;

    /* renamed from: b */
    float f25975b;

    /* renamed from: c */
    int f25976c;

    /* renamed from: d */
    float f25977d;

    /* renamed from: e */
    float f25978e;

    /* renamed from: f */
    private Paint f25979f;

    /* renamed from: g */
    private float f25980g;

    /* renamed from: h */
    private float f25981h;

    /* renamed from: i */
    private float f25982i;

    /* renamed from: j */
    private ArgbEvaluator f25983j;

    /* renamed from: k */
    private int f25984k;

    /* renamed from: l */
    private int f25985l;

    /* renamed from: m */
    private Runnable f25986m;

    public LoadingView(Context context) {
        this(context, null);
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25982i = 2.0f;
        this.f25983j = new ArgbEvaluator();
        this.f25984k = Color.parseColor("#CCCCCC");
        this.f25985l = Color.parseColor("#333333");
        this.f25974a = 12;
        this.f25975b = 360.0f / this.f25974a;
        this.f25976c = 0;
        this.f25986m = new Runnable() { // from class: com.lxj.xpopup.widget.LoadingView.1
            @Override // java.lang.Runnable
            public void run() {
                LoadingView.this.f25976c++;
                LoadingView.this.invalidate();
            }
        };
        this.f25979f = new Paint(1);
        this.f25982i = XPopupUtils.m10690a(context, this.f25982i);
        this.f25979f.setStrokeWidth(this.f25982i);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f25980g = getMeasuredWidth() / 2;
        this.f25981h = this.f25980g / 2.5f;
        this.f25977d = getMeasuredWidth() / 2;
        this.f25978e = getMeasuredHeight() / 2;
        this.f25982i *= (getMeasuredWidth() * 1.0f) / XPopupUtils.m10690a(getContext(), 30.0f);
        this.f25979f.setStrokeWidth(this.f25982i);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        for (int i2 = this.f25974a - 1; i2 >= 0; i2--) {
            int abs = Math.abs(this.f25976c + i2);
            this.f25979f.setColor(((Integer) this.f25983j.evaluate((((abs % i) + 1) * 1.0f) / this.f25974a, Integer.valueOf(this.f25984k), Integer.valueOf(this.f25985l))).intValue());
            float f = this.f25977d + this.f25981h;
            float f2 = (this.f25980g / 3.0f) + f;
            float f3 = this.f25978e;
            canvas.drawLine(f, f3, f2, f3, this.f25979f);
            canvas.drawCircle(f, this.f25978e, this.f25982i / 2.0f, this.f25979f);
            canvas.drawCircle(f2, this.f25978e, this.f25982i / 2.0f, this.f25979f);
            canvas.rotate(this.f25975b, this.f25977d, this.f25978e);
        }
        postDelayed(this.f25986m, 80L);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f25986m);
    }
}
