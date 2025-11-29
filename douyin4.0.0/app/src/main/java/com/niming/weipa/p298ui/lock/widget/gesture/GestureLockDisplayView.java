package com.niming.weipa.p298ui.lock.widget.gesture;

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

/* renamed from: com.niming.weipa.ui.lock.widget.gesture.GestureLockDisplayView */
/* loaded from: classes2.dex */
public class GestureLockDisplayView extends View {

    /* renamed from: a */
    private static final String f31062a = "GestureLockDisplayView";

    /* renamed from: b */
    private Paint f31063b;

    /* renamed from: c */
    private int f31064c;

    /* renamed from: d */
    private int f31065d;

    /* renamed from: e */
    private int f31066e;

    /* renamed from: f */
    private int f31067f;

    /* renamed from: g */
    private int f31068g;

    /* renamed from: h */
    private List<Dot> f31069h;

    /* renamed from: i */
    private List<Integer> f31070i;

    public GestureLockDisplayView(Context context) {
        this(context, null);
    }

    public GestureLockDisplayView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31064c = 3;
        this.f31067f = -16776961;
        this.f31068g = ViewCompat.f5179s;
        this.f31069h = new ArrayList(1);
        this.f31070i = new ArrayList(1);
        m8727a(context);
    }

    /* renamed from: a */
    private void m8727a(Context context) {
        this.f31063b = new Paint();
        this.f31063b.setAntiAlias(true);
        this.f31063b.setStyle(Paint.Style.FILL);
        this.f31063b.setColor(ViewCompat.f5179s);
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
        this.f31065d = (int) (getWidth() / ((this.f31064c * 2.5d) - 0.5d));
        this.f31066e = (int) (this.f31065d * 0.5d);
        int i5 = 0;
        while (true) {
            int i6 = this.f31064c;
            if (i5 < i6 * i6) {
                int i7 = this.f31065d;
                int i8 = this.f31066e;
                this.f31069h.add(new Dot(((i5 % i6) * 2 * i7) + i7 + ((i5 % i6) * i8), ((i5 / i6) * 2 * i7) + i7 + ((i5 / i6) * i8), i5));
                i5++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m8726b();
        for (int i = 0; i < this.f31069h.size(); i++) {
            Dot dot = this.f31069h.get(i);
            if (dot.isSelected()) {
                this.f31063b.setColor(this.f31067f);
                this.f31063b.setStyle(Paint.Style.FILL);
            } else {
                this.f31063b.setColor(this.f31068g);
                this.f31063b.setStyle(Paint.Style.STROKE);
            }
            canvas.drawCircle(dot.getX(), dot.getY(), this.f31065d, this.f31063b);
        }
    }

    /* renamed from: b */
    private void m8726b() {
        int i;
        Iterator<Dot> it = this.f31069h.iterator();
        while (true) {
            if (it.hasNext()) {
                it.next().setSelected(false);
            }
        }
        for (i = 0; i < this.f31070i.size(); i++) {
            this.f31069h.get(this.f31070i.get(i).intValue()).setSelected(true);
        }
    }

    /* renamed from: a */
    public void m8728a() {
        this.f31070i.clear();
        postInvalidate();
    }

    public void setAnswer(int... iArr) {
        for (int i : iArr) {
            this.f31070i.add(Integer.valueOf(i));
        }
        postInvalidate();
    }

    public void setAnswer(List<Integer> list) {
        this.f31070i = list;
        postInvalidate();
    }

    public void setDotSelectedColor(int i) {
        this.f31067f = i;
        postInvalidate();
    }

    public void setDotUnSelectedColor(int i) {
        this.f31068g = i;
        postInvalidate();
    }

    public void setDotCount(int i) {
        this.f31064c = i;
    }
}
