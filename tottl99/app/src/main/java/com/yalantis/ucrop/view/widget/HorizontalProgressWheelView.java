package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.C0453b;
import com.yalantis.ucrop.C6809a;
import com.yalantis.ucrop.C6810b;

/* loaded from: classes2.dex */
public class HorizontalProgressWheelView extends View {

    /* renamed from: a */
    private final Rect f25781a;

    /* renamed from: b */
    private AbstractC6855a f25782b;

    /* renamed from: c */
    private float f25783c;

    /* renamed from: d */
    private Paint f25784d;

    /* renamed from: e */
    private int f25785e;

    /* renamed from: f */
    private int f25786f;

    /* renamed from: g */
    private int f25787g;

    /* renamed from: h */
    private boolean f25788h;

    /* renamed from: i */
    private float f25789i;

    /* renamed from: j */
    private int f25790j;

    /* renamed from: com.yalantis.ucrop.view.widget.HorizontalProgressWheelView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6855a {
        /* renamed from: a */
        void mo24332a();

        /* renamed from: b */
        void mo24333b();

        /* renamed from: c */
        void mo24334c(float f, float f2);
    }

    public HorizontalProgressWheelView(Context context) {
        this(context, null);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25781a = new Rect();
        m29770a();
    }

    /* renamed from: a */
    private void m29770a() {
        this.f25790j = C0453b.m2466b(getContext(), C6809a.f25515f);
        this.f25785e = getContext().getResources().getDimensionPixelSize(C6810b.f25529i);
        this.f25786f = getContext().getResources().getDimensionPixelSize(C6810b.f25526f);
        this.f25787g = getContext().getResources().getDimensionPixelSize(C6810b.f25527g);
        Paint paint = new Paint(1);
        this.f25784d = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f25784d.setStrokeWidth(this.f25785e);
    }

    /* renamed from: b */
    private void m29771b(MotionEvent motionEvent, float f) {
        this.f25789i -= f;
        postInvalidate();
        this.f25783c = motionEvent.getX();
        AbstractC6855a abstractC6855a = this.f25782b;
        if (abstractC6855a != null) {
            abstractC6855a.mo24334c(-f, this.f25789i);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        int i2;
        Paint paint;
        float f;
        super.onDraw(canvas);
        canvas.getClipBounds(this.f25781a);
        int width = this.f25781a.width() / (this.f25785e + this.f25787g);
        float f2 = this.f25789i % (i2 + i);
        this.f25784d.setColor(getResources().getColor(C6809a.f25515f));
        for (int i3 = 0; i3 < width; i3++) {
            int i4 = width / 4;
            if (i3 < i4) {
                paint = this.f25784d;
                f = i3;
            } else if (i3 > (width * 3) / 4) {
                paint = this.f25784d;
                f = width - i3;
            } else {
                this.f25784d.setAlpha(255);
                float f3 = -f2;
                Rect rect = this.f25781a;
                float f4 = rect.left + f3 + ((this.f25785e + this.f25787g) * i3);
                float centerY = rect.centerY() - (this.f25786f / 4.0f);
                Rect rect2 = this.f25781a;
                canvas.drawLine(f4, centerY, f3 + rect2.left + ((this.f25785e + this.f25787g) * i3), rect2.centerY() + (this.f25786f / 4.0f), this.f25784d);
            }
            paint.setAlpha((int) ((f / i4) * 255.0f));
            float f32 = -f2;
            Rect rect3 = this.f25781a;
            float f42 = rect3.left + f32 + ((this.f25785e + this.f25787g) * i3);
            float centerY2 = rect3.centerY() - (this.f25786f / 4.0f);
            Rect rect22 = this.f25781a;
            canvas.drawLine(f42, centerY2, f32 + rect22.left + ((this.f25785e + this.f25787g) * i3), rect22.centerY() + (this.f25786f / 4.0f), this.f25784d);
        }
        this.f25784d.setColor(this.f25790j);
        canvas.drawLine(this.f25781a.centerX(), this.f25781a.centerY() - (this.f25786f / 2.0f), this.f25781a.centerX(), (this.f25786f / 2.0f) + this.f25781a.centerY(), this.f25784d);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f25783c = motionEvent.getX();
        } else if (action == 1) {
            AbstractC6855a abstractC6855a = this.f25782b;
            if (abstractC6855a != null) {
                this.f25788h = false;
                abstractC6855a.mo24332a();
            }
        } else if (action == 2) {
            float x = motionEvent.getX() - this.f25783c;
            if (x != 0.0f) {
                if (!this.f25788h) {
                    this.f25788h = true;
                    AbstractC6855a abstractC6855a2 = this.f25782b;
                    if (abstractC6855a2 != null) {
                        abstractC6855a2.mo24333b();
                    }
                }
                m29771b(motionEvent, x);
            }
        }
        return true;
    }

    public void setMiddleLineColor(int i) {
        this.f25790j = i;
        invalidate();
    }

    public void setScrollingListener(AbstractC6855a abstractC6855a) {
        this.f25782b = abstractC6855a;
    }
}
