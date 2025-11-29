package com.one.cucumber.utils;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.one.cucumber.constants.C8890b;

/* loaded from: classes4.dex */
public class DouyinLoadingBarView extends View {

    /* renamed from: a */
    private Paint f36012a;

    /* renamed from: b */
    private String f36013b;

    /* renamed from: c */
    private int f36014c;

    /* renamed from: d */
    private int f36015d;

    /* renamed from: e */
    private int f36016e;

    /* renamed from: f */
    private ValueAnimator f36017f;

    public void setColor(String str) {
        this.f36013b = str;
    }

    public DouyinLoadingBarView(Context context) {
        this(context, null, 0);
    }

    public DouyinLoadingBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DouyinLoadingBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f36013b = C8890b.f28921s;
        this.f36012a = new Paint();
        this.f36012a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f36012a.setStrokeWidth(4.0f);
    }

    /* renamed from: a */
    public void m36769a() {
        ValueAnimator valueAnimator = this.f36017f;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            m36766b();
        }
        this.f36017f = ValueAnimator.ofInt(0, this.f36015d);
        this.f36017f.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.utils.DouyinLoadingBarView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DouyinLoadingBarView.this.f36016e = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                DouyinLoadingBarView.this.invalidate();
            }
        });
        this.f36017f.setRepeatCount(-1);
        this.f36017f.setDuration(800L);
        this.f36017f.start();
    }

    /* renamed from: b */
    public void m36766b() {
        ValueAnimator valueAnimator = this.f36017f;
        if (valueAnimator != null) {
            valueAnimator.setRepeatCount(0);
            this.f36017f.cancel();
            this.f36017f = null;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f36015d = m36768a(200, i);
        this.f36014c = m36768a(200, i2);
        setMeasuredDimension(this.f36015d, this.f36014c);
        m36769a();
    }

    /* renamed from: a */
    public int m36768a(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || (mode != 0 && mode == 1073741824)) ? View.MeasureSpec.getSize(i2) : i;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = 225 - ((this.f36016e * 225) / this.f36015d);
        if (i > 225) {
            i = 225;
        }
        if (i < 30) {
            i = 30;
        }
        String hexString = Integer.toHexString(i);
        this.f36012a.setColor(Color.parseColor("#" + hexString + this.f36013b));
        int i2 = this.f36015d;
        int i3 = this.f36016e;
        canvas.drawLine((float) ((i2 / 2) - (i3 / 2)), 4.0f, (float) ((i2 / 2) + (i3 / 2)), 4.0f, this.f36012a);
    }
}
