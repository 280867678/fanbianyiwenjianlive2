package com.cloudinject.customview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import rxc.internal.operators.CryptoBox;

/* loaded from: classes6.dex */
public class FeatureLinearLayout extends LinearLayout {
    private Context mContext;

    /* renamed from: ̖̖̙̙̖̗̖  reason: not valid java name and contains not printable characters */
    private Paint f69785;

    /* renamed from: ̖̖̙̙̖̗̗  reason: not valid java name and contains not printable characters */
    private String f69786;

    /* renamed from: ̖̖̙̙̗̙̙  reason: not valid java name and contains not printable characters */
    private float f69787;

    /* renamed from: ̖̙̖̖̗̖̙  reason: not valid java name and contains not printable characters */
    private float f69788;

    /* renamed from: ̙̖̖̖̗̙̙  reason: not valid java name and contains not printable characters */
    private Paint f69789;

    /* renamed from: ̙̖̖̖̙̗̙  reason: not valid java name and contains not printable characters */
    private float f69790;

    /* renamed from: ̙̖̖̙̖̖̖  reason: not valid java name and contains not printable characters */
    private Paint f69791;

    /* renamed from: ̙̖̖̙̙̗̙  reason: not valid java name and contains not printable characters */
    private float f69792;

    /* renamed from: ̙̖̙̙̙̖̖  reason: not valid java name and contains not printable characters */
    private PaintFlagsDrawFilter f69793;

    /* renamed from: ̙̙̖̖̗̖̖  reason: not valid java name and contains not printable characters */
    private float f69794;

    /* renamed from: ̙̙̙̙̙̙̗  reason: not valid java name and contains not printable characters */
    private float f69795;

    public FeatureLinearLayout(Context context) {
        this(context, null);
    }

    public FeatureLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69790 = 0.0f;
        this.f69794 = 0.0f;
        this.f69788 = 0.0f;
        this.f69795 = 0.03f;
        this.f69792 = 0.05f;
        this.f69787 = 0.02f;
        this.f69786 = CryptoBox.decrypt("222F2D470DC98B06");
        this.mContext = context;
        init();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), getMeasuredHeight());
    }

    public void init() {
        if (TextUtils.isEmpty(this.f69786) || CryptoBox.decrypt("0F31533B38A6C55D").equals(this.f69786)) {
            this.f69786 = CryptoBox.decrypt("222F2D470DC98B06");
        }
        this.f69791 = new Paint();
        this.f69791.setAntiAlias(true);
        this.f69791.setStyle(Paint.Style.FILL);
        Paint paint = this.f69791;
        paint.setColor(Color.parseColor(CryptoBox.decrypt("BB4AAA8C0B5287D3") + this.f69786));
        this.f69789 = new Paint();
        this.f69789.setAntiAlias(true);
        this.f69789.setStyle(Paint.Style.FILL);
        Paint paint2 = this.f69789;
        paint2.setColor(Color.parseColor(CryptoBox.decrypt("6DD195A867A43AD6") + this.f69786));
        this.f69785 = new Paint();
        this.f69785.setAntiAlias(true);
        this.f69785.setStyle(Paint.Style.FILL);
        Paint paint3 = this.f69785;
        paint3.setColor(Color.parseColor(CryptoBox.decrypt("BB30A7F271D68C11") + this.f69786));
        this.f69793 = new PaintFlagsDrawFilter(0, 3);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.setDrawFilter(this.f69793);
        for (int i = 0; i < getWidth(); i++) {
            double width = getWidth();
            Double.isNaN(width);
            double d = i;
            Double.isNaN(d);
            double d2 = this.f69790;
            Double.isNaN(d2);
            float f = i;
            canvas.drawLine(f, 0.0f, f, (float) ((Math.sin(((3.141592653589793d / width) * d) + d2) * 20.0d) + 80.0d), this.f69791);
            double width2 = getWidth();
            Double.isNaN(width2);
            Double.isNaN(d);
            double d3 = this.f69794;
            Double.isNaN(d3);
            canvas.drawLine(f, 0.0f, f, (float) ((Math.sin(((6.283185307179586d / width2) * d) + d3) * 30.0d) + 80.0d), this.f69789);
            double width3 = getWidth();
            Double.isNaN(width3);
            Double.isNaN(d);
            double d4 = this.f69788;
            Double.isNaN(d4);
            canvas.drawLine(f, 0.0f, f, (float) ((Math.sin(((6.283185307179586d / width3) * d) + d4) * 30.0d) + 80.0d), this.f69785);
        }
        if (this.f69790 > Float.MAX_VALUE) {
            this.f69790 = 0.0f;
        }
        this.f69790 += this.f69795;
        if (this.f69794 > Float.MAX_VALUE) {
            this.f69794 = 0.0f;
        }
        this.f69794 += this.f69792;
        if (this.f69788 > Float.MAX_VALUE) {
            this.f69788 = 0.0f;
        }
        this.f69788 += this.f69787;
        postInvalidate();
    }

    public String getColor() {
        return this.f69786;
    }

    public void setColor(String str) {
        if (!TextUtils.isEmpty(str)) {
            String replace = str.replace(CryptoBox.decrypt("54AE7E82911C0655"), "");
            if (replace.length() > 6) {
                replace = replace.substring(replace.length() - 6, replace.length());
            }
            this.f69786 = replace;
            init();
        }
    }
}
