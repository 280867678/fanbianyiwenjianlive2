package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.C0464b;
import com.yalantis.ucrop.C6836a;
import com.yalantis.ucrop.C6837b;

/* loaded from: classes2.dex */
public class HorizontalProgressWheelView extends View {

    /* renamed from: a */
    private final Rect f28630a;

    /* renamed from: b */
    private AbstractC6882a f28631b;

    /* renamed from: c */
    private float f28632c;

    /* renamed from: d */
    private Paint f28633d;

    /* renamed from: e */
    private int f28634e;

    /* renamed from: f */
    private int f28635f;

    /* renamed from: g */
    private int f28636g;

    /* renamed from: h */
    private boolean f28637h;

    /* renamed from: i */
    private float f28638i;

    /* renamed from: j */
    private int f28639j;

    /* renamed from: com.yalantis.ucrop.view.widget.HorizontalProgressWheelView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6882a {
        /* renamed from: a */
        void mo2576a();

        /* renamed from: b */
        void mo2575b();

        /* renamed from: c */
        void mo2574c(float f, float f2);
    }

    public HorizontalProgressWheelView(Context context) {
        this(context, null);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28630a = new Rect();
        m2578a();
    }

    /* renamed from: a */
    private void m2578a() {
        this.f28639j = C0464b.m24647b(getContext(), C6836a.f28364f);
        this.f28634e = getContext().getResources().getDimensionPixelSize(C6837b.f28378i);
        this.f28635f = getContext().getResources().getDimensionPixelSize(C6837b.f28375f);
        this.f28636g = getContext().getResources().getDimensionPixelSize(C6837b.f28376g);
        Paint paint = new Paint(1);
        this.f28633d = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f28633d.setStrokeWidth(this.f28634e);
    }

    /* renamed from: b */
    private void m2577b(MotionEvent motionEvent, float f) {
        this.f28638i -= f;
        postInvalidate();
        this.f28632c = motionEvent.getX();
        AbstractC6882a abstractC6882a = this.f28631b;
        if (abstractC6882a != null) {
            abstractC6882a.mo2574c(-f, this.f28638i);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        int i2;
        Paint paint;
        float f;
        super.onDraw(canvas);
        canvas.getClipBounds(this.f28630a);
        int width = this.f28630a.width() / (this.f28634e + this.f28636g);
        float f2 = this.f28638i % (i2 + i);
        this.f28633d.setColor(getResources().getColor(C6836a.f28364f));
        for (int i3 = 0; i3 < width; i3++) {
            int i4 = width / 4;
            if (i3 < i4) {
                paint = this.f28633d;
                f = i3;
            } else if (i3 > (width * 3) / 4) {
                paint = this.f28633d;
                f = width - i3;
            } else {
                this.f28633d.setAlpha(255);
                float f3 = -f2;
                Rect rect = this.f28630a;
                float f4 = rect.left + f3 + ((this.f28634e + this.f28636g) * i3);
                float centerY = rect.centerY() - (this.f28635f / 4.0f);
                Rect rect2 = this.f28630a;
                canvas.drawLine(f4, centerY, f3 + rect2.left + ((this.f28634e + this.f28636g) * i3), rect2.centerY() + (this.f28635f / 4.0f), this.f28633d);
            }
            paint.setAlpha((int) ((f / i4) * 255.0f));
            float f32 = -f2;
            Rect rect3 = this.f28630a;
            float f42 = rect3.left + f32 + ((this.f28634e + this.f28636g) * i3);
            float centerY2 = rect3.centerY() - (this.f28635f / 4.0f);
            Rect rect22 = this.f28630a;
            canvas.drawLine(f42, centerY2, f32 + rect22.left + ((this.f28634e + this.f28636g) * i3), rect22.centerY() + (this.f28635f / 4.0f), this.f28633d);
        }
        this.f28633d.setColor(this.f28639j);
        canvas.drawLine(this.f28630a.centerX(), this.f28630a.centerY() - (this.f28635f / 2.0f), this.f28630a.centerX(), (this.f28635f / 2.0f) + this.f28630a.centerY(), this.f28633d);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f28632c = motionEvent.getX();
        } else if (action == 1) {
            AbstractC6882a abstractC6882a = this.f28631b;
            if (abstractC6882a != null) {
                this.f28637h = false;
                abstractC6882a.mo2576a();
            }
        } else if (action == 2) {
            float x = motionEvent.getX() - this.f28632c;
            if (x != 0.0f) {
                if (!this.f28637h) {
                    this.f28637h = true;
                    AbstractC6882a abstractC6882a2 = this.f28631b;
                    if (abstractC6882a2 != null) {
                        abstractC6882a2.mo2575b();
                    }
                }
                m2577b(motionEvent, x);
            }
        }
        return true;
    }

    public void setMiddleLineColor(int i) {
        this.f28639j = i;
        invalidate();
    }

    public void setScrollingListener(AbstractC6882a abstractC6882a) {
        this.f28631b = abstractC6882a;
    }
}
