package com.niming.weipa.ui.lock.widget.gesture;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class GestureLockDisplayView extends View {
    private static final String w0 = "GestureLockDisplayView";
    private Paint o0;
    private int p0;
    private int q0;
    private int r0;
    private int s0;
    private int t0;
    private List<Dot> u0;
    private List<Integer> v0;

    public GestureLockDisplayView(Context context) {
        this(context, null);
    }

    private void a(Context context) {
        this.o0 = new Paint();
        this.o0.setAntiAlias(true);
        this.o0.setStyle(Paint.Style.FILL);
        this.o0.setColor(ViewCompat.t);
    }

    private void b() {
        int i;
        Iterator<Dot> it = this.u0.iterator();
        while (true) {
            if (it.hasNext()) {
                it.next().setSelected(false);
            }
        }
        for (i = 0; i < this.v0.size(); i++) {
            this.u0.get(this.v0.get(i).intValue()).setSelected(true);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        b();
        for (int i = 0; i < this.u0.size(); i++) {
            Dot dot = this.u0.get(i);
            if (dot.isSelected()) {
                this.o0.setColor(this.s0);
                this.o0.setStyle(Paint.Style.FILL);
            } else {
                this.o0.setColor(this.t0);
                this.o0.setStyle(Paint.Style.STROKE);
            }
            canvas.drawCircle(dot.getX(), dot.getY(), this.q0, this.o0);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size > size2) {
            size = size2;
        }
        setMeasuredDimension(size, size);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.q0 = (int) (getWidth() / ((this.p0 * 2.5d) - 0.5d));
        this.r0 = (int) (this.q0 * 0.5d);
        int i5 = 0;
        while (true) {
            int i6 = this.p0;
            if (i5 < i6 * i6) {
                int i7 = this.q0;
                int i8 = this.r0;
                this.u0.add(new Dot(((i5 % i6) * 2 * i7) + i7 + ((i5 % i6) * i8), ((i5 / i6) * 2 * i7) + i7 + ((i5 / i6) * i8), i5));
                i5++;
            } else {
                return;
            }
        }
    }

    public void setAnswer(int... iArr) {
        for (int i : iArr) {
            this.v0.add(Integer.valueOf(i));
        }
        postInvalidate();
    }

    public void setDotCount(int i) {
        this.p0 = i;
    }

    public void setDotSelectedColor(int i) {
        this.s0 = i;
        postInvalidate();
    }

    public void setDotUnSelectedColor(int i) {
        this.t0 = i;
        postInvalidate();
    }

    public GestureLockDisplayView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p0 = 3;
        this.s0 = -16776961;
        this.t0 = ViewCompat.t;
        this.u0 = new ArrayList(1);
        this.v0 = new ArrayList(1);
        a(context);
    }

    public void setAnswer(List<Integer> list) {
        this.v0 = list;
        postInvalidate();
    }

    public void a() {
        this.v0.clear();
        postInvalidate();
    }
}
