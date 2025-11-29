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
    private int f28143a;

    /* renamed from: b */
    private int f28144b;

    /* renamed from: c */
    private Context f28145c;

    /* renamed from: d */
    private Paint f28146d;

    public CircleView(Context context) {
        super(context);
        this.f28143a = -1;
        this.f28144b = 0;
        this.f28146d = new Paint();
    }

    public CircleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28143a = -1;
        this.f28144b = 0;
        this.f28146d = new Paint();
    }

    public CircleView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28143a = -1;
        this.f28144b = 0;
        this.f28146d = new Paint();
    }

    public CircleView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f28143a = -1;
        this.f28144b = 0;
        this.f28146d = new Paint();
    }

    public CircleView(Context context, int i, int i2) {
        super(context);
        this.f28143a = -1;
        this.f28144b = 0;
        this.f28146d = new Paint();
        this.f28145c = context;
        this.f28143a = i2;
        this.f28144b = i;
        this.f28146d.setAntiAlias(true);
        this.f28146d.setColor(this.f28143a);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = this.f28144b;
        setMeasuredDimension(i3 * 2, i3 * 2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f28144b;
        canvas.drawCircle(i, i, i, this.f28146d);
    }
}
