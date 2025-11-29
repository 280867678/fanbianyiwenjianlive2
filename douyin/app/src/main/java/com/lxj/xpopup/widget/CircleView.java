package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;

/* loaded from: classes2.dex */
public class CircleView extends View {
    private int o0;
    private int p0;
    private Context q0;
    private Paint r0;

    public CircleView(Context context) {
        super(context);
        this.o0 = -1;
        this.p0 = 0;
        this.r0 = new Paint();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.p0;
        canvas.drawCircle(i, i, i, this.r0);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = this.p0;
        setMeasuredDimension(i3 * 2, i3 * 2);
    }

    public CircleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0 = -1;
        this.p0 = 0;
        this.r0 = new Paint();
    }

    public CircleView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = -1;
        this.p0 = 0;
        this.r0 = new Paint();
    }

    public CircleView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.o0 = -1;
        this.p0 = 0;
        this.r0 = new Paint();
    }

    public CircleView(Context context, int i, int i2) {
        super(context);
        this.o0 = -1;
        this.p0 = 0;
        this.r0 = new Paint();
        this.q0 = context;
        this.o0 = i2;
        this.p0 = i;
        this.r0.setAntiAlias(true);
        this.r0.setColor(this.o0);
    }
}
