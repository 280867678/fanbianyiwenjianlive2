package com.niming.weipa.p274ui.lock.widget.gesture;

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
    private static final String f28051a = "GestureLockDisplayView";

    /* renamed from: b */
    private Paint f28052b;

    /* renamed from: c */
    private int f28053c;

    /* renamed from: d */
    private int f28054d;

    /* renamed from: e */
    private int f28055e;

    /* renamed from: f */
    private int f28056f;

    /* renamed from: g */
    private int f28057g;

    /* renamed from: h */
    private List<Dot> f28058h;

    /* renamed from: i */
    private List<Integer> f28059i;

    public GestureLockDisplayView(Context context) {
        this(context, null);
    }

    public GestureLockDisplayView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28053c = 3;
        this.f28056f = -16776961;
        this.f28057g = ViewCompat.f3799s;
        this.f28058h = new ArrayList(1);
        this.f28059i = new ArrayList(1);
        m7717a(context);
    }

    /* renamed from: a */
    private void m7717a(Context context) {
        this.f28052b = new Paint();
        this.f28052b.setAntiAlias(true);
        this.f28052b.setStyle(Paint.Style.FILL);
        this.f28052b.setColor(ViewCompat.f3799s);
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
        this.f28054d = (int) (getWidth() / ((this.f28053c * 2.5d) - 0.5d));
        this.f28055e = (int) (this.f28054d * 0.5d);
        int i5 = 0;
        while (true) {
            int i6 = this.f28053c;
            if (i5 < i6 * i6) {
                int i7 = this.f28054d;
                int i8 = this.f28055e;
                this.f28058h.add(new Dot(((i5 % i6) * 2 * i7) + i7 + ((i5 % i6) * i8), ((i5 / i6) * 2 * i7) + i7 + ((i5 / i6) * i8), i5));
                i5++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m7716b();
        for (int i = 0; i < this.f28058h.size(); i++) {
            Dot dot = this.f28058h.get(i);
            if (dot.isSelected()) {
                this.f28052b.setColor(this.f28056f);
                this.f28052b.setStyle(Paint.Style.FILL);
            } else {
                this.f28052b.setColor(this.f28057g);
                this.f28052b.setStyle(Paint.Style.STROKE);
            }
            canvas.drawCircle(dot.getX(), dot.getY(), this.f28054d, this.f28052b);
        }
    }

    /* renamed from: b */
    private void m7716b() {
        int i;
        Iterator<Dot> it = this.f28058h.iterator();
        while (true) {
            if (it.hasNext()) {
                it.next().setSelected(false);
            }
        }
        for (i = 0; i < this.f28059i.size(); i++) {
            this.f28058h.get(this.f28059i.get(i).intValue()).setSelected(true);
        }
    }

    /* renamed from: a */
    public void m7718a() {
        this.f28059i.clear();
        postInvalidate();
    }

    public void setAnswer(int... iArr) {
        for (int i : iArr) {
            this.f28059i.add(Integer.valueOf(i));
        }
        postInvalidate();
    }

    public void setAnswer(List<Integer> list) {
        this.f28059i = list;
        postInvalidate();
    }

    public void setDotSelectedColor(int i) {
        this.f28056f = i;
        postInvalidate();
    }

    public void setDotUnSelectedColor(int i) {
        this.f28057g = i;
        postInvalidate();
    }

    public void setDotCount(int i) {
        this.f28053c = i;
    }
}
