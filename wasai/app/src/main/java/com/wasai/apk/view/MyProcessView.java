package com.wasai.apk.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.wasai.apk.R;
import com.wasai.apk.p436j.DevicesUtil;

/* loaded from: classes2.dex */
public class MyProcessView extends View {

    /* renamed from: a */
    private Context f23280a;

    /* renamed from: b */
    private float f23281b;

    /* renamed from: c */
    private int f23282c;

    /* renamed from: d */
    private int f23283d;

    /* renamed from: e */
    private float f23284e;

    /* renamed from: f */
    private Paint f23285f;

    /* renamed from: g */
    private RectF f23286g;

    public int getColor() {
        return this.f23283d;
    }

    public void setColor(int i) {
        this.f23283d = i;
        this.f23285f.setColor(i);
        invalidate();
    }

    public float getProcess() {
        return this.f23281b;
    }

    public void setProcess(float f) {
        this.f23281b = f;
        if (f < 100.0f) {
            invalidate();
        }
    }

    public MyProcessView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyProcessView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23281b = 0.0f;
        this.f23282c = 5;
        this.f23284e = 0.0f;
        this.f23285f = new Paint(1);
        this.f23286g = new RectF();
        this.f23280a = context;
        m3645a(context);
    }

    /* renamed from: a */
    private void m3645a(Context context) {
        this.f23285f.setColor(context.getResources().getColor(R.color.pink_main));
        this.f23285f.setStrokeWidth(this.f23282c);
        this.f23285f.setAntiAlias(true);
        this.f23285f.setStrokeCap(Paint.Cap.ROUND);
        this.f23285f.setTextSize(DevicesUtil.m3873a(context, 14.0f));
        this.f23285f.setTextAlign(Paint.Align.CENTER);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            size = DevicesUtil.m3873a(this.f23280a, 200.0f);
        }
        if (mode2 != 1073741824) {
            size2 = DevicesUtil.m3873a(this.f23280a, 200.0f);
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f23285f.setStyle(Paint.Style.STROKE);
        RectF rectF = this.f23286g;
        int i = this.f23282c;
        rectF.set(i, i, getWidth() - this.f23282c, getHeight() - this.f23282c);
        canvas.drawArc(this.f23286g, this.f23284e, this.f23281b * 3.6f, false, this.f23285f);
        this.f23285f.setStyle(Paint.Style.FILL);
        canvas.drawText(((int) this.f23281b) + "%", getWidth() / 2, (getHeight() / 2) - ((this.f23285f.ascent() + this.f23285f.descent()) / 2.0f), this.f23285f);
    }
}
