package com.cjt2325.cameralibrary;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

/* renamed from: com.cjt2325.cameralibrary.d */
/* loaded from: classes.dex */
public class ReturnButton extends View {

    /* renamed from: a */
    Path f14551a;

    /* renamed from: b */
    private int f14552b;

    /* renamed from: c */
    private int f14553c;

    /* renamed from: d */
    private int f14554d;

    /* renamed from: e */
    private float f14555e;

    /* renamed from: f */
    private Paint f14556f;

    public ReturnButton(Context context, int i) {
        this(context);
        this.f14552b = i;
        int i2 = i / 2;
        this.f14553c = i2;
        this.f14554d = i2;
        this.f14555e = i / 15.0f;
        this.f14556f = new Paint();
        this.f14556f.setAntiAlias(true);
        this.f14556f.setColor(-1);
        this.f14556f.setStyle(Paint.Style.STROKE);
        this.f14556f.setStrokeWidth(this.f14555e);
        this.f14551a = new Path();
    }

    public ReturnButton(Context context) {
        super(context);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = this.f14552b;
        setMeasuredDimension(i3, i3 / 2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.f14551a;
        float f = this.f14555e;
        path.moveTo(f, f / 2.0f);
        this.f14551a.lineTo(this.f14553c, this.f14554d - (this.f14555e / 2.0f));
        Path path2 = this.f14551a;
        float f2 = this.f14555e;
        path2.lineTo(this.f14552b - f2, f2 / 2.0f);
        canvas.drawPath(this.f14551a, this.f14556f);
    }
}
