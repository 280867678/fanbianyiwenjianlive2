package com.lxj.xpopup.widget;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.lxj.xpopup.p277c.XPopupUtils;

/* loaded from: classes2.dex */
public class LoadingView extends View {

    /* renamed from: a */
    int f28158a;

    /* renamed from: b */
    float f28159b;

    /* renamed from: c */
    int f28160c;

    /* renamed from: d */
    float f28161d;

    /* renamed from: e */
    float f28162e;

    /* renamed from: f */
    private Paint f28163f;

    /* renamed from: g */
    private float f28164g;

    /* renamed from: h */
    private float f28165h;

    /* renamed from: i */
    private float f28166i;

    /* renamed from: j */
    private ArgbEvaluator f28167j;

    /* renamed from: k */
    private int f28168k;

    /* renamed from: l */
    private int f28169l;

    /* renamed from: m */
    private Runnable f28170m;

    public LoadingView(Context context) {
        this(context, null);
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28166i = 2.0f;
        this.f28167j = new ArgbEvaluator();
        this.f28168k = Color.parseColor("#CCCCCC");
        this.f28169l = Color.parseColor("#333333");
        this.f28158a = 12;
        this.f28159b = 360.0f / this.f28158a;
        this.f28160c = 0;
        this.f28170m = new Runnable() { // from class: com.lxj.xpopup.widget.LoadingView.1
            @Override // java.lang.Runnable
            public void run() {
                LoadingView.this.f28160c++;
                LoadingView.this.invalidate();
            }
        };
        this.f28163f = new Paint(1);
        this.f28166i = XPopupUtils.m13092a(context, this.f28166i);
        this.f28163f.setStrokeWidth(this.f28166i);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f28164g = getMeasuredWidth() / 2;
        this.f28165h = this.f28164g / 2.5f;
        this.f28161d = getMeasuredWidth() / 2;
        this.f28162e = getMeasuredHeight() / 2;
        this.f28166i *= (getMeasuredWidth() * 1.0f) / XPopupUtils.m13092a(getContext(), 30.0f);
        this.f28163f.setStrokeWidth(this.f28166i);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        for (int i2 = this.f28158a - 1; i2 >= 0; i2--) {
            int abs = Math.abs(this.f28160c + i2);
            this.f28163f.setColor(((Integer) this.f28167j.evaluate((((abs % i) + 1) * 1.0f) / this.f28158a, Integer.valueOf(this.f28168k), Integer.valueOf(this.f28169l))).intValue());
            float f = this.f28161d + this.f28165h;
            float f2 = (this.f28164g / 3.0f) + f;
            float f3 = this.f28162e;
            canvas.drawLine(f, f3, f2, f3, this.f28163f);
            canvas.drawCircle(f, this.f28162e, this.f28166i / 2.0f, this.f28163f);
            canvas.drawCircle(f2, this.f28162e, this.f28166i / 2.0f, this.f28163f);
            canvas.rotate(this.f28159b, this.f28161d, this.f28162e);
        }
        postDelayed(this.f28170m, 80L);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f28170m);
    }
}
