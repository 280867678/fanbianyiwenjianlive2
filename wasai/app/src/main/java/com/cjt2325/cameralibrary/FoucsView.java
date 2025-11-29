package com.cjt2325.cameralibrary;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.cjt2325.cameralibrary.p263c.ScreenUtils;

/* loaded from: classes.dex */
public class FoucsView extends View {

    /* renamed from: a */
    private int f14412a;

    /* renamed from: b */
    private int f14413b;

    /* renamed from: c */
    private int f14414c;

    /* renamed from: d */
    private int f14415d;

    /* renamed from: e */
    private Paint f14416e;

    public FoucsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FoucsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14412a = ScreenUtils.m10269b(context) / 3;
        this.f14416e = new Paint();
        this.f14416e.setAntiAlias(true);
        this.f14416e.setDither(true);
        this.f14416e.setColor(-300503530);
        this.f14416e.setStrokeWidth(4.0f);
        this.f14416e.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.f14412a;
        this.f14413b = (int) (i3 / 2.0d);
        this.f14414c = (int) (i3 / 2.0d);
        this.f14415d = ((int) (i3 / 2.0d)) - 2;
        setMeasuredDimension(i3, i3);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f14413b;
        int i2 = this.f14415d;
        int i3 = this.f14414c;
        canvas.drawRect(i - i2, i3 - i2, i + i2, i3 + i2, this.f14416e);
        canvas.drawLine(2.0f, getHeight() / 2, this.f14412a / 10, getHeight() / 2, this.f14416e);
        canvas.drawLine(getWidth() - 2, getHeight() / 2, getWidth() - (this.f14412a / 10), getHeight() / 2, this.f14416e);
        canvas.drawLine(getWidth() / 2, 2.0f, getWidth() / 2, this.f14412a / 10, this.f14416e);
        canvas.drawLine(getWidth() / 2, getHeight() - 2, getWidth() / 2, getHeight() - (this.f14412a / 10), this.f14416e);
    }
}
