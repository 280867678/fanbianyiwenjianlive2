package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;

/* loaded from: classes2.dex */
public class CircleView extends View {

    /* renamed from: a */
    private int f25959a;

    /* renamed from: b */
    private int f25960b;

    /* renamed from: c */
    private Context f25961c;

    /* renamed from: d */
    private Paint f25962d;

    public CircleView(Context context) {
        super(context);
        this.f25959a = -1;
        this.f25960b = 0;
        this.f25962d = new Paint();
    }

    public CircleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25959a = -1;
        this.f25960b = 0;
        this.f25962d = new Paint();
    }

    public CircleView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25959a = -1;
        this.f25960b = 0;
        this.f25962d = new Paint();
    }

    public CircleView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f25959a = -1;
        this.f25960b = 0;
        this.f25962d = new Paint();
    }

    public CircleView(Context context, int i, int i2) {
        super(context);
        this.f25959a = -1;
        this.f25960b = 0;
        this.f25962d = new Paint();
        this.f25961c = context;
        this.f25959a = i2;
        this.f25960b = i;
        this.f25962d.setAntiAlias(true);
        this.f25962d.setColor(this.f25959a);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = this.f25960b;
        setMeasuredDimension(i3 * 2, i3 * 2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f25960b;
        canvas.drawCircle(i, i, i, this.f25962d);
    }
}
