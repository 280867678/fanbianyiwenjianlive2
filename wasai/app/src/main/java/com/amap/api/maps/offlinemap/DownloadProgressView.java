package com.amap.api.maps.offlinemap;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.amap.api.p213a.p214a.C1943a;

/* loaded from: classes.dex */
public class DownloadProgressView extends View {

    /* renamed from: a */
    private String f12261a;

    /* renamed from: b */
    private int f12262b = -65536;

    /* renamed from: c */
    private int f12263c = -65536;

    /* renamed from: d */
    private float f12264d = 0.0f;

    /* renamed from: e */
    private float f12265e = 0.6f;

    /* renamed from: f */
    private TextPaint f12266f;

    /* renamed from: g */
    private TextPaint f12267g;

    /* renamed from: h */
    private float f12268h;

    /* renamed from: i */
    private float f12269i;

    public DownloadProgressView(Context context) {
        super(context);
        m12698a(null, 0);
    }

    public DownloadProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m12698a(attributeSet, 0);
    }

    public DownloadProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m12698a(attributeSet, i);
    }

    /* renamed from: a */
    private void m12698a(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C1943a.C1944a.f8354a, i, 0);
        this.f12261a = obtainStyledAttributes.getString(0);
        this.f12262b = obtainStyledAttributes.getColor(3, this.f12262b);
        this.f12264d = obtainStyledAttributes.getDimension(1, this.f12264d);
        this.f12263c = obtainStyledAttributes.getColor(2, this.f12263c);
        obtainStyledAttributes.recycle();
        this.f12266f = new TextPaint();
        this.f12266f.setFlags(1);
        this.f12266f.setTextAlign(Paint.Align.RIGHT);
        this.f12267g = new TextPaint();
        this.f12267g.setStyle(Paint.Style.FILL);
        m12699a();
    }

    /* renamed from: a */
    private void m12699a() {
        this.f12266f.setTextSize(this.f12264d);
        this.f12266f.setColor(this.f12262b);
        this.f12267g.setColor(this.f12263c);
        this.f12268h = this.f12266f.measureText(this.f12261a);
        this.f12269i = this.f12266f.getFontMetrics().bottom;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        double d;
        float f;
        super.onDraw(canvas);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int height = (getHeight() - paddingTop) - getPaddingBottom();
        canvas.drawRect(new Rect(0, (int) (height * 0.8f), (int) (((getWidth() - paddingLeft) - paddingRight) * this.f12265e), height), this.f12267g);
        canvas.drawText(String.valueOf((int) (this.f12265e * 100.0f)) + "%", (int) (this.f12265e * f), (int) (d - 3.0d), this.f12266f);
    }

    public void setProgress(int i) {
        if (i <= 100 && i >= 0) {
            this.f12265e = i / 100.0f;
            invalidate();
        }
    }
}
