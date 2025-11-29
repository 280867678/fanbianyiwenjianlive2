package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.C0464b;
import com.yalantis.ucrop.C7178a;
import com.yalantis.ucrop.C7179b;

/* loaded from: classes2.dex */
public class HorizontalProgressWheelView extends View {

    /* renamed from: a */
    private final Rect f29388a;

    /* renamed from: b */
    private AbstractC7224a f29389b;

    /* renamed from: c */
    private float f29390c;

    /* renamed from: d */
    private Paint f29391d;

    /* renamed from: e */
    private int f29392e;

    /* renamed from: f */
    private int f29393f;

    /* renamed from: g */
    private int f29394g;

    /* renamed from: h */
    private boolean f29395h;

    /* renamed from: i */
    private float f29396i;

    /* renamed from: j */
    private int f29397j;

    /* renamed from: com.yalantis.ucrop.view.widget.HorizontalProgressWheelView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7224a {
        /* renamed from: a */
        void mo2705a();

        /* renamed from: b */
        void mo2704b();

        /* renamed from: c */
        void mo2703c(float f, float f2);
    }

    public HorizontalProgressWheelView(Context context) {
        this(context, null);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29388a = new Rect();
        m2707a();
    }

    /* renamed from: a */
    private void m2707a() {
        this.f29397j = C0464b.m25682b(getContext(), C7178a.f29122f);
        this.f29392e = getContext().getResources().getDimensionPixelSize(C7179b.f29136i);
        this.f29393f = getContext().getResources().getDimensionPixelSize(C7179b.f29133f);
        this.f29394g = getContext().getResources().getDimensionPixelSize(C7179b.f29134g);
        Paint paint = new Paint(1);
        this.f29391d = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f29391d.setStrokeWidth(this.f29392e);
    }

    /* renamed from: b */
    private void m2706b(MotionEvent motionEvent, float f) {
        this.f29396i -= f;
        postInvalidate();
        this.f29390c = motionEvent.getX();
        AbstractC7224a abstractC7224a = this.f29389b;
        if (abstractC7224a != null) {
            abstractC7224a.mo2703c(-f, this.f29396i);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        int i2;
        Paint paint;
        float f;
        super.onDraw(canvas);
        canvas.getClipBounds(this.f29388a);
        int width = this.f29388a.width() / (this.f29392e + this.f29394g);
        float f2 = this.f29396i % (i2 + i);
        this.f29391d.setColor(getResources().getColor(C7178a.f29122f));
        for (int i3 = 0; i3 < width; i3++) {
            int i4 = width / 4;
            if (i3 < i4) {
                paint = this.f29391d;
                f = i3;
            } else if (i3 > (width * 3) / 4) {
                paint = this.f29391d;
                f = width - i3;
            } else {
                this.f29391d.setAlpha(255);
                float f3 = -f2;
                Rect rect = this.f29388a;
                float f4 = rect.left + f3 + ((this.f29392e + this.f29394g) * i3);
                float centerY = rect.centerY() - (this.f29393f / 4.0f);
                Rect rect2 = this.f29388a;
                canvas.drawLine(f4, centerY, f3 + rect2.left + ((this.f29392e + this.f29394g) * i3), rect2.centerY() + (this.f29393f / 4.0f), this.f29391d);
            }
            paint.setAlpha((int) ((f / i4) * 255.0f));
            float f32 = -f2;
            Rect rect3 = this.f29388a;
            float f42 = rect3.left + f32 + ((this.f29392e + this.f29394g) * i3);
            float centerY2 = rect3.centerY() - (this.f29393f / 4.0f);
            Rect rect22 = this.f29388a;
            canvas.drawLine(f42, centerY2, f32 + rect22.left + ((this.f29392e + this.f29394g) * i3), rect22.centerY() + (this.f29393f / 4.0f), this.f29391d);
        }
        this.f29391d.setColor(this.f29397j);
        canvas.drawLine(this.f29388a.centerX(), this.f29388a.centerY() - (this.f29393f / 2.0f), this.f29388a.centerX(), (this.f29393f / 2.0f) + this.f29388a.centerY(), this.f29391d);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f29390c = motionEvent.getX();
        } else if (action == 1) {
            AbstractC7224a abstractC7224a = this.f29389b;
            if (abstractC7224a != null) {
                this.f29395h = false;
                abstractC7224a.mo2705a();
            }
        } else if (action == 2) {
            float x = motionEvent.getX() - this.f29390c;
            if (x != 0.0f) {
                if (!this.f29395h) {
                    this.f29395h = true;
                    AbstractC7224a abstractC7224a2 = this.f29389b;
                    if (abstractC7224a2 != null) {
                        abstractC7224a2.mo2704b();
                    }
                }
                m2706b(motionEvent, x);
            }
        }
        return true;
    }

    public void setMiddleLineColor(int i) {
        this.f29397j = i;
        invalidate();
    }

    public void setScrollingListener(AbstractC7224a abstractC7224a) {
        this.f29389b = abstractC7224a;
    }
}
